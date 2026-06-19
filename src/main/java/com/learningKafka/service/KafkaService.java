package com.learningKafka.service;

import com.learningKafka.model.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {


    @Autowired
    private KafkaTemplate<String , Customer> kafkatemplate;

    public String sendMessage(Customer customer){

       kafkatemplate.send("customer","Customer1",customer);

        return "Customer details has sent to kafka";
    }


}
