package com.example.phonebook.controller;

import com.example.phonebook.dto.ApiResponse;
import com.example.phonebook.dto.PhoneBookEntryDto;
import com.example.phonebook.service.PhoneBookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/entity")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Tag(name = "PhoneBook API", description = "Phone Book Entry Management APIs")
public class PhoneBookController {
    
    private final PhoneBookService phoneBookService;
    
    @Operation(summary = "Add a new phone book entry", description = "Creates a new phone book entry with the provided details")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Entry created successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Duplicate entry (phone number or email already exists)")
    })
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<PhoneBookEntryDto>> addEntry(
            @Valid @RequestBody PhoneBookEntryDto dto) {
        PhoneBookEntryDto created = phoneBookService.addEntry(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success(created, "Entry created successfully"));
    }
    
    @Operation(summary = "Delete entry by name", description = "Deletes a phone book entry by the person's name")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Entry deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Entry not found")
    })
    @DeleteMapping("/delete/{name}")
    public ResponseEntity<ApiResponse<Void>> deleteByName(
            @Parameter(description = "Name of the person to delete") @PathVariable String name) {
        phoneBookService.deleteByName(name);
        return ResponseEntity.ok(ApiResponse.success(null, "Entry deleted successfully"));
    }
    
    @Operation(summary = "Delete entry by phone number", description = "Deletes a phone book entry by phone number")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Entry deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Entry not found")
    })
    @DeleteMapping("/delete/phone/{phoneNumber}")
    public ResponseEntity<ApiResponse<Void>> deleteByPhoneNumber(
            @Parameter(description = "Phone number of the entry to delete") @PathVariable String phoneNumber) {
        phoneBookService.deleteByPhoneNumber(phoneNumber);
        return ResponseEntity.ok(ApiResponse.success(null, "Entry deleted successfully"));
    }
    
    @Operation(summary = "Delete entry by ID", description = "Deletes a phone book entry by its ID")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Entry deleted successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Entry not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(
            @Parameter(description = "ID of the entry to delete") @PathVariable Long id) {
        phoneBookService.deleteById(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Entry deleted successfully"));
    }
    
    @Operation(summary = "Get all entries", description = "Retrieves all phone book entries")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Entries retrieved successfully")
    })
    @GetMapping("/list")
    public ResponseEntity<ApiResponse<List<PhoneBookEntryDto>>> getAllEntries() {
        List<PhoneBookEntryDto> entries = phoneBookService.getAllEntries();
        return ResponseEntity.ok(ApiResponse.success(entries, "Entries retrieved successfully"));
    }
    
    @Operation(summary = "Get entry by ID", description = "Retrieves a specific phone book entry by its ID")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Entry retrieved successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Entry not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PhoneBookEntryDto>> getById(
            @Parameter(description = "ID of the entry to retrieve") @PathVariable Long id) {
        PhoneBookEntryDto entry = phoneBookService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(entry, "Entry retrieved successfully"));
    }
    
    @Operation(summary = "Search entries by name", description = "Searches for phone book entries containing the given name")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed successfully")
    })
    @GetMapping("/search/{name}")
    public ResponseEntity<ApiResponse<List<PhoneBookEntryDto>>> searchByName(
            @Parameter(description = "Name to search for") @PathVariable String name) {
        List<PhoneBookEntryDto> results = phoneBookService.searchByName(name);
        return ResponseEntity.ok(ApiResponse.success(results, "Search completed successfully"));
    }
    
    @Operation(summary = "Search entries by name or phone", description = "Searches for phone book entries by name, surname, or phone number")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Search completed successfully")
    })
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<PhoneBookEntryDto>>> searchByNameOrPhone(
            @Parameter(description = "Search query (name, surname, or phone number)") @RequestParam String query) {
        List<PhoneBookEntryDto> results = phoneBookService.searchByNameOrPhone(query);
        return ResponseEntity.ok(ApiResponse.success(results, "Search completed successfully"));
    }
    
    @Operation(summary = "Update entry", description = "Updates an existing phone book entry")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Entry updated successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Entry not found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PhoneBookEntryDto>> updateEntry(
            @Parameter(description = "ID of the entry to update") @PathVariable Long id,
            @Valid @RequestBody PhoneBookEntryDto dto) {
        PhoneBookEntryDto updated = phoneBookService.updateEntry(id, dto);
        return ResponseEntity.ok(ApiResponse.success(updated, "Entry updated successfully"));
    }
}
