package com.company.course_api.Service;

import com.company.course_api.controller.Topic;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class TopicService {

    List<Topic> topics = new ArrayList<>(//Collection of topic
            Arrays.asList(
                    new Topic("101", "Anunay" ,"enginner"),
                    new Topic("102", "Arun" ,"enginner"),
                    new Topic("103", "Shyam" ,"Developer")

            )
    );


    public String Spring(){
        return "Welcome springboot";
    }


    public String sayHello(){
        return "hello"; //Return text/html as return value of function is Sting so data is shared as SOAP
    }

    public List<Topic> getTopics() {
        return topics;
    }


    public Topic getTopicByid(String id){
        return topics.stream().filter(t -> t.getId().equals(id)).findFirst().get();
    }

    public void save(Topic topic){
        topics.add(topic);
    }
}
