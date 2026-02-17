package com.client.ws.studyplus.controller;

import com.client.ws.studyplus.exceptions.NotFoundException;
import com.client.ws.studyplus.model.SubscriptionType;
import com.client.ws.studyplus.repository.SubscriptionTypeRepository;

import com.client.ws.studyplus.service.SubscriptionTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/subscription-type")
public class SubscriptionTypeController  {

    private final SubscriptionTypeService subscriptionTypeService;

    public SubscriptionTypeController(SubscriptionTypeService subscriptionTypeService){
        this.subscriptionTypeService = subscriptionTypeService;
    }

    @GetMapping()
    public ResponseEntity<List<SubscriptionType>> findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(subscriptionTypeService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<SubscriptionType> findById(@PathVariable Long id){
        try{
            return ResponseEntity.status(HttpStatus.OK).body(subscriptionTypeService.findById(id));
        }catch (NotFoundException n){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

    }
}
