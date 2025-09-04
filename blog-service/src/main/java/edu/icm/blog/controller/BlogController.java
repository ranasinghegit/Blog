package edu.icm.blog.controller;

import edu.icm.blog.model.dto.Blog;
import edu.icm.blog.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BlogController {

    @Autowired
    BlogService blogService;

    @GetMapping
    public List<Blog> showAll(){
        return blogService.showAll();
    }

    @PostMapping
    public void post(@RequestBody Blog blog){
        blogService.post(blog);
    }




}
