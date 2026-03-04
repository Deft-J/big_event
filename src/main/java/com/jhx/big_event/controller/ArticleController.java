package com.jhx.big_event.controller;


import com.jhx.big_event.pojo.Article;
import com.jhx.big_event.pojo.PageBean;
import com.jhx.big_event.pojo.Result;
import com.jhx.big_event.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class ArticleController {
    @Autowired
    private ArticleService articleService;

    @PostMapping
    public Result add(@RequestBody Article article) {
        articleService.add(article);
        return Result.success();
    }

    @GetMapping
    public Result<PageBean<Article>> list(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) String sate
    ){
        PageBean<Article> pb=articleService.list(pageNum,pageSize,categoryId,sate);
        return Result.success(pb);
    }


}
