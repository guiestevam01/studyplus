package com.client.ws.studyplus.service.impl;

import com.client.ws.studyplus.exceptions.NotFoundException;
import com.client.ws.studyplus.model.SubscriptionType;
import com.client.ws.studyplus.repository.SubscriptionTypeRepository;
import com.client.ws.studyplus.service.SubscriptionTypeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubscriptionTypeServiceImp implements SubscriptionTypeService {
    private final SubscriptionTypeRepository subscriptionTypeRepository;
    SubscriptionTypeServiceImp(SubscriptionTypeRepository subscriptionTypeRepository){
        this.subscriptionTypeRepository = subscriptionTypeRepository;
    }
    @Override
    public List<SubscriptionType> findAll() {
        return subscriptionTypeRepository.findAll();
    }

    @Override
    public SubscriptionType findById(Long id) {
        Optional<SubscriptionType> optionalSubscriptionType = subscriptionTypeRepository.findById(id);
        if(optionalSubscriptionType.isEmpty()){
            throw new NotFoundException("SubscriptionType nao encontrado");
        }
        return optionalSubscriptionType.get();
    }

    @Override
    public SubscriptionType create(SubscriptionType subscriptionType) {
        return null;
    }

    @Override
    public SubscriptionType update(SubscriptionType subscriptionType) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
