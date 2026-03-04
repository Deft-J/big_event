package com.jhx.big_event.service;

import com.jhx.big_event.pojo.Article;
import com.jhx.big_event.pojo.PageBean;

public interface ArticleService {
    //添加文章
    void add(Article article);
    //文章条件分页
    PageBean<Article> list(Integer pageNum,Integer pageSize, Integer categoryId, String state);
}
