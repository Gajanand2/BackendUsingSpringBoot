package com.Gaju.MongoDB.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Gaju.MongoDB.model.Post;
import com.Gaju.MongoDB.repository.PostRepository;
import com.Gaju.MongoDB.repository.SearchRepository;

@RestController
@CrossOrigin(origins="http://localhost:3000/") //UI port
public class PostController {

    @Autowired
    PostRepository repo;

    @Autowired
    SearchRepository sRepo;
    
    @GetMapping("/")
    public String home() {
        return "redirect:/swagger-ui/index.html";
    }


    @GetMapping("/allPosts")
    public List<Post> getAllPosts() {
        return repo.findAll();
    }
   
    @GetMapping("/posts/{text}")
    public List<Post> search(@PathVariable String text){
    	
    	return sRepo.findByText(text);
    	}
    
    
    @PostMapping("/post")
    public Post addPost(@RequestBody Post post)
    {
    	return repo.save(post);
    	
    }

}
