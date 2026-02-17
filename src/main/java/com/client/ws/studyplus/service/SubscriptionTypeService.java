package com.client.ws.studyplus.service;

import com.client.ws.studyplus.model.SubscriptionType;

import java.util.List;

public interface SubscriptionTypeService {
    List<SubscriptionType> findAll();
    SubscriptionType findById(Long id);
    SubscriptionType create(SubscriptionType subscriptionType);
    SubscriptionType update(SubscriptionType subscriptionType);
    void delete(Long id);
}
