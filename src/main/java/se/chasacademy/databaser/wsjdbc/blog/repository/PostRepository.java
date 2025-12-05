package se.chasacademy.databaser.wsjdbc.blog.repository;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import se.chasacademy.databaser.wsjdbc.blog.models.Post;
import se.chasacademy.databaser.wsjdbc.blog.repository.mappers.PostRowMapper;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class PostRepository {
    private JdbcClient jdbcClient;
    public PostRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Post getPostById(int post_id) {
        return jdbcClient.sql("select * from posts where post_id = ?")
                .param(post_id)
                .query(new PostRowMapper())
                .single();
    }

    public List<Post> getPostsByPublishDate() {
        return jdbcClient.sql("select * from posts where publish_date < NOW()  order by publish_date")
                .query(new PostRowMapper())
                .list();
    }

    public void createPost(String title, String posttext) {
        int result = jdbcClient.sql("inset into posts (title, posttext) values(?, ?, ?)")
                .param(title)
                .param(posttext)
                .param(LocalDateTime.now())
                .update();
    }
}
