package com.untuk.eksepsion.repository;

import com.untuk.eksepsion.entity.Contact;
import com.untuk.eksepsion.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ContactRepository extends JpaRepository<Contact, String>, JpaSpecificationExecutor<Contact> {
    Optional<Contact> findByUserAndId(User user, String id);

    Optional<Contact> findFirstByUserAndId(User user, String id);
}
