package br.com.forumhub.controller;

import br.com.forumhub.domain.topicos.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.autoconfigure.web.DataWebProperties;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("topicos")
public class TopicosController {

    @Autowired
    private TopicosRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoTopicos> cadastrarTopico(@RequestBody @Valid DadosCadastroTopicos dados, UriComponentsBuilder uriBuilder) {
        if (repository.existsByTituloAndMensagem(dados.titulo(), dados.mensagem())){
            throw new IllegalArgumentException("Já existe um tópico igual cadastrado");
        }
        var topico = new Topicos(dados);
        repository.save(topico);
        var uri = uriBuilder.path("/topicos/{id}")
                .buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoTopicos(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemTopicos>> listar(
            @RequestParam(required = false) Curso curso,
            @PageableDefault(size = 10, sort = {"dataCriacao"}, direction = Sort.Direction.ASC) DataWebProperties.Pageable paginacao) {
        Page<Topicos> page;
        if (curso != null) {
            page = repository.findByCurso(curso, paginacao);
        } else {
            page = repository.findAllByAtivoTrue(paginacao);
        }
        return ResponseEntity.ok(page.map(DadosListagemTopicos::new));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DadosDetalhamentoTopicos> atualizar(@PathVariable Long id, @RequestBody @Valid DadosAtualizaTopicos dados) {
        var topico = repository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        if(repository.existsByTituloAndMensagemAndIdNot(dados.titulo(), dados.mensagem(), id)){
            throw new IllegalArgumentException("á existe um tópico igual cadastrado");
        }
        topico.atualizarInformacoes(dados);
        return ResponseEntity.ok(new DadosDetalhamentoTopicos(topico));

    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoTopicos> detalhar(@PathVariable Long id) {
        var topico = repository.findById(id).orElseThrow(EntityNotFoundException::new);
        return ResponseEntity.ok(new DadosDetalhamentoTopicos(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        var topico = repository.findById(id).orElseThrow(EntityNotFoundException::new);
        topico.excluir();
        return ResponseEntity.noContent().build();
    }


}