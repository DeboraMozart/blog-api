package blog_api.blog;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Post {
    private String titulo, autor, conteudo;
    private UUID id;
}
