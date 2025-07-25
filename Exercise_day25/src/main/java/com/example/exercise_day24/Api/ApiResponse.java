package com.example.exercise_day24.Api;

import lombok.Data;


@Data
public class ApiResponse {

    private String response;

    public ApiResponse(String response){
        this.response = response;
    }
}
