package com.exercise.publicapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exercise.publicapi.dto.CreateListingRequestDto;
import com.exercise.publicapi.dto.CreateListingResponseDto;
import com.exercise.publicapi.dto.GetListingsResponseDto;
import com.exercise.publicapi.service.ListingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/public-api/listings")
public class ListingController {
    
    private final ListingService listingService;

    public ListingController(ListingService listingService) {
        this.listingService = listingService;
    }

    @PostMapping
    public CreateListingResponseDto createListing(
        @Valid @RequestBody CreateListingRequestDto requestDto
    ) {
        return listingService.createListing(requestDto);
    }

    @GetMapping
    public GetListingsResponseDto getListings(
        @RequestParam(defaultValue = "1") Integer pageNum,
        @RequestParam(defaultValue = "10") Integer pageSize
    ) {
        return listingService.getListings(pageNum, pageSize);
    }
}
