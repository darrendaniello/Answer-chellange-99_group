package com.exercise.publicapi.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.exercise.publicapi.dto.CreateListingRequestDto;
import com.exercise.publicapi.dto.CreateListingResponseDto;
import com.exercise.publicapi.dto.GetListingsResponseDto;
import com.exercise.publicapi.dto.ListingDto;
import com.exercise.publicapi.dto.UserDto;
import com.exercise.publicapi.service.ListingService;

@Service
public class ListingServiceImpl implements ListingService {
        private final RestTemplate restTemplate;

        @Value("${services.listing.base-url}")
        private String listingServiceUrl;

        @Value("${services.user.base-url}")
        private String userServiceUrl;

        public ListingServiceImpl(RestTemplate restTemplate) {
                this.restTemplate = restTemplate;
        }

        @Override
        public CreateListingResponseDto createListing(
                CreateListingRequestDto requestDto
        ) {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(
                        MediaType.APPLICATION_FORM_URLENCODED
                );

                MultiValueMap<String, String> body =
                        new LinkedMultiValueMap<>();

                body.add("userId", requestDto.getUserId().toString());
                body.add("listingType", requestDto.getListingType());
                body.add("price", requestDto.getPrice().toString());

                HttpEntity<MultiValueMap<String, String>> request =
                        new HttpEntity<>(body, headers);

                return restTemplate.postForObject(
                        listingServiceUrl + "/listings",
                        request,
                        CreateListingResponseDto.class
                );
        }

        @Override
        public GetListingsResponseDto getListings(Integer pageNum, Integer pageSize) {
                GetListingsResponseDto response = restTemplate.getForObject(
                        listingServiceUrl + "/listings?pageNum={pageNum}&pageSize={pageSize}",
                        GetListingsResponseDto.class,
                        pageNum,
                        pageSize
                );

                if (response != null && response.getListings() != null) {
                        for (ListingDto listing : response.getListings()) {

                        UserDto user = restTemplate.getForObject(
                                userServiceUrl + "/users/{id}",
                                UserDto.class,
                                listing.getUserId()
                        );

                        listing.setUser(user);
                        }
                }

                return response;
        }
}
