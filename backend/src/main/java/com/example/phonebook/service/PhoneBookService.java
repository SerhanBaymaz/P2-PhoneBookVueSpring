package com.example.phonebook.service;

import com.example.phonebook.dto.PhoneBookEntryDto;
import java.util.List;

public interface PhoneBookService {
    PhoneBookEntryDto addEntry(PhoneBookEntryDto dto);
    void deleteByName(String name);
    void deleteByPhoneNumber(String phoneNumber);
    void deleteById(Long id);
    List<PhoneBookEntryDto> getAllEntries();
    PhoneBookEntryDto getById(Long id);
    List<PhoneBookEntryDto> searchByName(String name);
    List<PhoneBookEntryDto> searchByNameOrPhone(String query);
    PhoneBookEntryDto updateEntry(Long id, PhoneBookEntryDto dto);
}
