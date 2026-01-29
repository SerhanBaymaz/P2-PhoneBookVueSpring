package com.example.phonebook.repository;

import com.example.phonebook.model.PhoneBookEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PhoneBookRepository extends JpaRepository<PhoneBookEntry, Long> {
    
    Optional<PhoneBookEntry> findByName(String name);
    
    Optional<PhoneBookEntry> findByPhoneNumber(String phoneNumber);
    
    List<PhoneBookEntry> findByNameContainingIgnoreCase(String name);
    
    @Query("SELECT p FROM PhoneBookEntry p WHERE " +
           "LOWER(p.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(p.surname) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "p.phoneNumber LIKE CONCAT('%', :query, '%')")
    List<PhoneBookEntry> searchByNameOrPhone(@Param("query") String query);
    
    boolean existsByPhoneNumber(String phoneNumber);
    
    boolean existsByEmail(String email);
}
