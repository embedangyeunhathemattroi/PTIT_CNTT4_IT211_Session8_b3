package com.example.javaservice_ss8_b3.model.dto.response;
import lombok.*;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ApiDataResponse<T> {

    private Boolean success;

    private String message;

    private T data;

    private HttpStatus httpStatus;
}