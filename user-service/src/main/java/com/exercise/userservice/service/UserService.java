package com.exercise.userservice.service;

import com.exercise.userservice.dto.CreateUserRequestDto;
import com.exercise.userservice.dto.CreateUserResponseDto;
import com.exercise.userservice.dto.GetUsersRequestDto;
import com.exercise.userservice.dto.GetUsersResponseDto;
import com.exercise.userservice.dto.GetUserRespoonseDto;

public interface UserService {
    
    GetUsersResponseDto getUsers(GetUsersRequestDto requestDto);

    GetUserRespoonseDto getUser(Integer id);

    CreateUserResponseDto createUser(CreateUserRequestDto requestDto);
}
