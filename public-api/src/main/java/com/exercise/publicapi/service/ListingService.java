package com.exercise.publicapi.service;

import com.exercise.publicapi.dto.CreateListingRequestDto;
import com.exercise.publicapi.dto.CreateListingResponseDto;
import com.exercise.publicapi.dto.GetListingsResponseDto;

public interface ListingService {

    CreateListingResponseDto createListing(CreateListingRequestDto requestDto);

    GetListingsResponseDto getListings(Integer pageNum, Integer pageSize);
    
}