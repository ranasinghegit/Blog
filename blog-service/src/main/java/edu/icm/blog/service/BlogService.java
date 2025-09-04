package edu.icm.blog.service;

import edu.icm.blog.model.dto.Blog;
import edu.icm.blog.model.entity.BlogEntity;
import edu.icm.blog.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class BlogService {

    @Autowired
    BlogRepository blogRepository;

    public List <Blog> showAll(){

        List<BlogEntity>blogEntities=blogRepository.findAll();
        List<Blog> blogs=new ArrayList<>();

        for (BlogEntity blogEntity:blogEntities){
            Blog blog=new Blog();

            blog.setName(blogEntity.getName());
            blog.setTitle(blogEntity.getTitle());
            blog.setContent(blogEntity.getContent());
            blog.setDate(blogEntity.getDate());
            blog.setImage(blogEntity.getImage());

            blogs.add(blog);
        }
        return blogs;
    }

    public void post(@RequestBody Blog blog){
        BlogEntity blogEntity=new BlogEntity();

        blogEntity.setName(blog.getName());
        blogEntity.setTitle(blog.getTitle());
        blogEntity.setContent(blog.getContent());
        blogEntity.setDate(blog.getDate());
        blogEntity.setImage(blog.getImage());

        blogRepository.save(blogEntity);
    }



}
