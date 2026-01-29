package com.example.phonebook.service;

import com.example.phonebook.dto.PhoneBookEntryDto;
import com.example.phonebook.exception.DuplicateEntryException;
import com.example.phonebook.exception.ResourceNotFoundException;
import com.example.phonebook.model.PhoneBookEntry;
import com.example.phonebook.repository.PhoneBookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PhoneBookServiceImpl implements PhoneBookService {
    
    private final PhoneBookRepository repository;
    
    @Override
    public PhoneBookEntryDto addEntry(PhoneBookEntryDto dto) {
        // Check for duplicate phone number
        if (repository.existsByPhoneNumber(dto.getPhoneNumber())) {
            throw new DuplicateEntryException("Phone number already exists: " + dto.getPhoneNumber());
        }
        
        // Check for duplicate email if provided
        if (dto.getEmail() != null && !dto.getEmail().isEmpty() && repository.existsByEmail(dto.getEmail())) {
            throw new DuplicateEntryException("Email already exists: " + dto.getEmail());
        }
        
        PhoneBookEntry entry = PhoneBookEntry.builder()
                .name(dto.getName())
                .surname(dto.getSurname())
                .age(dto.getAge())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .build();
        
        PhoneBookEntry saved = repository.save(entry);
        return mapToDto(saved);
    }
    
    @Override
    public void deleteByName(String name) {
        PhoneBookEntry entry = repository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Entry not found with name: " + name));
        repository.delete(entry);
    }
    
    @Override
    public void deleteByPhoneNumber(String phoneNumber) {
        PhoneBookEntry entry = repository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Entry not found with phone number: " + phoneNumber));
        repository.delete(entry);
    }
    
    @Override
    public void deleteById(Long id) {
        PhoneBookEntry entry = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entry not found with id: " + id));
        repository.delete(entry);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PhoneBookEntryDto> getAllEntries() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public PhoneBookEntryDto getById(Long id) {
        PhoneBookEntry entry = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entry not found with id: " + id));
        return mapToDto(entry);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PhoneBookEntryDto> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PhoneBookEntryDto> searchByNameOrPhone(String query) {
        return repository.searchByNameOrPhone(query).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    
    @Override
    public PhoneBookEntryDto updateEntry(Long id, PhoneBookEntryDto dto) {
        PhoneBookEntry entry = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Entry not found with id: " + id));
        
        entry.setName(dto.getName());
        entry.setSurname(dto.getSurname());
        entry.setAge(dto.getAge());
        entry.setEmail(dto.getEmail());
        entry.setPhoneNumber(dto.getPhoneNumber());
        
        PhoneBookEntry updated = repository.save(entry);
        return mapToDto(updated);
    }
    
    private PhoneBookEntryDto mapToDto(PhoneBookEntry entry) {
        return PhoneBookEntryDto.builder()
                .id(entry.getId())
                .name(entry.getName())
                .surname(entry.getSurname())
                .age(entry.getAge())
                .email(entry.getEmail())
                .phoneNumber(entry.getPhoneNumber())
                .build();
    }
}
