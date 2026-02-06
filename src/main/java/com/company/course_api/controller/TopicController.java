package com.company.course_api.controller;


import com.company.course_api.Service.TopicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class TopicController {
    @Autowired
    private TopicService topicService; //creating object of TopicService
    //Dependency Injection

    @RequestMapping("/spring")
    public String Spring(){
        return "Welcome springboot";
    }

    @RequestMapping("/hello")
    public String sayHello(){
        return "hello"; //Return text/html as return value of function is Sting so data is shared as SOAP
    }
    @RequestMapping("/topics")
    public List<Topic> getTopics() {
        return topicService.getTopics();
    }


    @RequestMapping("/topics/{id}")
    public Topic getTopicByid(@PathVariable String id){
        return topicService.getTopicByid(id);

    }
    @RequestMapping(value = "/topics" , method = RequestMethod.POST )
    public void sava(@RequestBody Topic topic){
        topicService.save(topic);
    }
}