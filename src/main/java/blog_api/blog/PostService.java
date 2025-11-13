package blog_api.blog;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {

    private List<Post> posts = new ArrayList<>();

    public List <Post> pegarTodosPosts(){
        return posts;
    }

    public Post pegarPostPorId(UUID id){
        return posts.stream()
                .filter(posts -> posts.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Post não encontrado"));
    }

    public Post criarPost(Post post){
        post.setId(UUID.randomUUID());
        this.posts.add(post);
        return post;
    }

    public Post editarPost(UUID id, Post novoPost){
        Post post = this.pegarPostPorId(id);
        this.posts.set(this.posts.indexOf(post), novoPost);
        return novoPost;
    }

    public void deletePost(UUID id){
        this.posts.removeIf(post -> post.getId().equals(id));
    }

}


