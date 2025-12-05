package se.chasacademy.databaser.wsjdbc.blog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;
import se.chasacademy.databaser.wsjdbc.blog.models.Post;
import se.chasacademy.databaser.wsjdbc.blog.repository.PostRepository;

import java.util.List;

@SpringBootTest
class BlogApplicationTests {
	@Autowired
	private PostRepository postRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testGetAllPosts() {
		List<Post> posts = postRepository.getPostsByPublishDate();
		Assert.notEmpty(posts, "Det ska finnas flera poster i databasen");
	}

}
