package com.client.ws.studyplus.repository;

import com.client.ws.studyplus.model.SubscriptionType;
import com.client.ws.studyplus.model.UserType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserTypeRepository extends JpaRepository<UserType, Long> {
}
