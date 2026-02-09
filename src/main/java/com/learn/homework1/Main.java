package com.learn.homework1;

import com.learn.homework1.config.ProjectConfig;
import com.learn.homework1.model.Comment;
import com.learn.homework1.service.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        var c = new AnnotationConfigApplicationContext(ProjectConfig.class);

        var service = c.getBean(CommentService.class);

        Comment comment = new Comment();
        comment.setText("Natasha");

        service.publishComment(comment);
    }
}
