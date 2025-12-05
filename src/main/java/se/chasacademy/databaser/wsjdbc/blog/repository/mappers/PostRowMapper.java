package se.chasacademy.databaser.wsjdbc.blog.repository.mappers;

import org.springframework.jdbc.core.RowMapper;
import se.chasacademy.databaser.wsjdbc.blog.models.Post;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class PostRowMapper implements RowMapper<Post> {
    @Override
    public Post mapRow(ResultSet rs, int rowNum) throws SQLException {
        Post post = new Post();

        post.setPostId(rs.getInt("post_id"));
        post.setTitle(rs.getString("title"));
        post.setPublishDate(rs.getTimestamp("publish_date").toLocalDateTime());

        return post;
    }
}
