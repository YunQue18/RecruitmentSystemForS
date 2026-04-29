package com.cn.start.controller;

import com.cn.start.common.APIResponse;
import com.cn.start.common.ResponeCode;
import com.cn.start.entity.Post;
import com.cn.start.permission.Access;
import com.cn.start.permission.AccessLevel;
import com.cn.start.service.PostService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {

    private final static Logger logger = LoggerFactory.getLogger(PostController.class);

    @Autowired
    PostService service;


    @RequestMapping(value = "/list", method = RequestMethod.GET)
    public APIResponse list(){
        List<Post> list =  service.getPostList();

        return new APIResponse(ResponeCode.SUCCESS, "查询成功", list);
    }

    @Access(level = AccessLevel.ADMIN)
    @RequestMapping(value = "/create", method = RequestMethod.POST)
    @Transactional
    public APIResponse create(Post post) throws IOException {

        service.createPost(post);
        return new APIResponse(ResponeCode.SUCCESS, "创建成功");
    }

    @Access(level = AccessLevel.ADMIN)
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public APIResponse delete(String ids){
        System.out.println("ids===" + ids);
        // 批量删除
        String[] arr = ids.split(",");
        for (String id : arr) {
            service.deletePost(id);
        }
        return new APIResponse(ResponeCode.SUCCESS, "删除成功");
    }

    @Access(level = AccessLevel.ADMIN)
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    @Transactional
    public APIResponse update(Post post) throws IOException {
        service.updatePost(post);
        return new APIResponse(ResponeCode.SUCCESS, "更新成功");
    }

    @RequestMapping(value = "/listUserPostApi", method = RequestMethod.GET)
    public APIResponse listUserPostApi(String userId){
        List<Post> list =  service.getUserPost(userId);

        return new APIResponse(ResponeCode.SUCCESS, "查询成功", list);
    }

    @RequestMapping(value = "/listCompanyPostApi", method = RequestMethod.GET)
    public APIResponse listCompanyPostApi(String companyId){
        List<Post> list =  service.getCompanyPost(companyId);

        return new APIResponse(ResponeCode.SUCCESS, "查询成功", list);
    }


}
