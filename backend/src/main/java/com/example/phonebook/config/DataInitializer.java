package com.example.phonebook.config;

import com.example.phonebook.model.PhoneBookEntry;
import com.example.phonebook.repository.PhoneBookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final PhoneBookRepository phoneBookRepository;

    @Override
    public void run(String... args) {
        if (phoneBookRepository.count() == 0) {
            log.info("Database is empty. Initializing sample data...");
            
            List<PhoneBookEntry> sampleEntries = List.of(
                PhoneBookEntry.builder()
                    .name("Ahmet")
                    .surname("Yılmaz")
                    .age(35)
                    .email("ahmet.yilmaz@email.com")
                    .phoneNumber("+905551234567")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Mehmet")
                    .surname("Demir")
                    .age(28)
                    .email("mehmet.demir@email.com")
                    .phoneNumber("+905559876543")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Ayşe")
                    .surname("Kaya")
                    .age(42)
                    .email("ayse.kaya@email.com")
                    .phoneNumber("+905553456789")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Fatma")
                    .surname("Çelik")
                    .age(31)
                    .email("fatma.celik@email.com")
                    .phoneNumber("+905557891234")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Ali")
                    .surname("Öztürk")
                    .age(25)
                    .email("ali.ozturk@email.com")
                    .phoneNumber("+905552345678")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Zeynep")
                    .surname("Arslan")
                    .age(38)
                    .email("zeynep.arslan@email.com")
                    .phoneNumber("+905558765432")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Mustafa")
                    .surname("Şahin")
                    .age(45)
                    .email("mustafa.sahin@email.com")
                    .phoneNumber("+905554567890")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Elif")
                    .surname("Koç")
                    .age(29)
                    .email("elif.koc@email.com")
                    .phoneNumber("+905556789012")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Hasan")
                    .surname("Aydın")
                    .age(33)
                    .email("hasan.aydin@email.com")
                    .phoneNumber("+905550123456")
                    .build(),
                PhoneBookEntry.builder()
                    .name("Meryem")
                    .surname("Yıldız")
                    .age(27)
                    .email("meryem.yildiz@email.com")
                    .phoneNumber("+905559012345")
                    .build()
            );
            
            phoneBookRepository.saveAll(sampleEntries);
            log.info("Successfully initialized {} sample phone book entries.", sampleEntries.size());
        } else {
            log.info("Database already contains {} entries. Skipping initialization.", phoneBookRepository.count());
        }
    }
}
