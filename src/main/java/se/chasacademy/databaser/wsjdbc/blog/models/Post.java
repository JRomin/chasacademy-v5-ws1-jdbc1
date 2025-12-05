package se.chasacademy.databaser.wsjdbc.blog.models;

import java.time.LocalDateTime;

public class Post {
    private int postId;
    private String title, posttext, author;
    private LocalDateTime publishDate, createDate;

    public int getPostId() {
        return postId;
    }

    public String getTitle() {
        return title;
    }

    public String getPosttext() {
        return posttext;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDateTime getPublishDate() {
        return publishDate;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPosttext(String posttext) {
        this.posttext = posttext;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublishDate(LocalDateTime publishDate) {
        this.publishDate = publishDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }
}
