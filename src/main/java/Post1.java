import lombok.*;

import java.util.UUID;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Post1 {
    private String titulo, autor, conteudo;
    private UUID id;
}
