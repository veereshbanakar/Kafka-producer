package com.veeresh.producer.service;

import com.veeresh.producer.model.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    @Autowired
    KafkaTemplate<String, Course> kafkaTemplate;

    public String sendMessage(Course course){

        kafkaTemplate.send("veeresh","course",course);
         return "course msg send to kafka";
    }
}
