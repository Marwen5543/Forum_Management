package tn.esprit.piDev.controllers;


import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tn.esprit.piDev.entities.Blog;
import tn.esprit.piDev.entities.User;
import tn.esprit.piDev.services.BlogService;
import tn.esprit.piDev.services.UserServiceImpl;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/blog")
@CrossOrigin(origins = "http://localhost:4200/**")
public class BlogController {
    @Autowired
    private BlogService serv;
    @Autowired
    private UserServiceImpl userService;
    @GetMapping("afficheB")
    public List<Blog> findAll()
    {
        return serv.findAll();
    }

    @DeleteMapping("DeleteB")
    public String deleteBloc(@RequestParam("id") Long id) {
        serv.deleteBlog(id);
        return "Deleted Successfully";
    }

    @PutMapping("updateB/{id}")
    public String updateBloc(@PathVariable("id") Long id, @RequestBody Blog blog){
        //blog.setUserBlog(id);
        serv.UpdateBlog(blog);
        return "Updated successfully";
    }

    @GetMapping("/afficheB/{id}")
    public ResponseEntity<Blog> findById(@PathVariable Long id) {
        List<Blog> bloc = serv.findById(id);
        if (bloc != null) {
            return ResponseEntity.ok((Blog) bloc);
        } else {
            return ResponseEntity.notFound().build();
        }
    }




    @PostMapping("addB")
    public Blog AddBloc(@RequestBody Blog blog) {
        return serv.AddBlog(blog);

    }


}
