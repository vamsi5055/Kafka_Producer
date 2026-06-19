package com.learningKafka.controller;

import com.learningKafka.model.Customer;
import com.learningKafka.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    @Autowired
    private KafkaService service;


    @PostMapping("/add-customer")
    public ResponseEntity<String> addCustomer(@RequestBody Customer customer ){

        String response = service.sendMessage(customer);



        return new ResponseEntity<String>(response,HttpStatus.OK);

    }
}
