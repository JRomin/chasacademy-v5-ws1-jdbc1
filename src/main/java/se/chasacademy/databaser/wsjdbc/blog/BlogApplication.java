package se.chasacademy.databaser.wsjdbc.blog;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.chasacademy.databaser.wsjdbc.blog.models.Post;
import se.chasacademy.databaser.wsjdbc.blog.repository.PostRepository;

import java.time.LocalDateTime;

@SpringBootApplication
public class BlogApplication implements CommandLineRunner {
	private PostRepository postRepository;

	public BlogApplication(PostRepository postRepository) {
		this.postRepository = postRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(BlogApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		for (Post current : postRepository.getPostsByPublishDate()) {
			System.out.println(""+current.getTitle()+ " published "+current.getPublishDate());
		}

		Post first = postRepository.getPostById(1);
		System.out.println(""+first.getTitle()+" published "+first.getPublishDate());
	}
}
