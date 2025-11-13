package blog_api.blog;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/posts")
public class PostController {

    private PostService postService;
    public PostController(PostService postService){
        this.postService = postService;
    }

    @GetMapping
    public List <Post> pegarTodos(){
        return postService.pegarTodosPosts();
    }

    @GetMapping("/{id}")
    public Post pegarPorId(@PathVariable UUID id){
        return postService.pegarPostPorId(id);
    }

    @PostMapping("/")
    public Post criarPost(@RequestBody Post post){
        return postService.criarPost(post);
    }

    @PutMapping("/{id}")
    public Post editarPost(@PathVariable UUID id, Post novoPost){
        postService.editarPost(id, novoPost);
        return novoPost;
    }

    @DeleteMapping("/{id}")
    public void deletarPost(@PathVariable UUID id){
        postService.deletePost(id);

    }
}
