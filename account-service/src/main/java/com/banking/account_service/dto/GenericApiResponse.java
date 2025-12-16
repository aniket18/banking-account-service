package com.banking.account_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GenericApiResponse<T> {

    private Boolean success;
    private String message;
    private T data;
    private LocalDateTime timeStamp;

    public static<T> GenericApiResponse<T> success(String message, T data){
        return GenericApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timeStamp(LocalDateTime.now())
                .build();
    }

    public static<T> GenericApiResponse<T> error(String message){
        return GenericApiResponse.<T>builder()
                .success(false)
                .message(message)
                .timeStamp(LocalDateTime.now())
                .build();
    }
}
