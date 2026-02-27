package br.com.forumhub.domain.topicos;
import java.time.LocalDateTime;

public record DadosAtualizaTopicos(
        String titulo,
        String mensagem,
        Curso curso,
        Status status
) {
    public DadosAtualizaTopicos(Topicos topicos) {
        this(
                topicos.getTitulo(),
                topicos.getMensagem(),
                topicos.getCurso(),
                topicos.getStatus()

        );
    }
}
