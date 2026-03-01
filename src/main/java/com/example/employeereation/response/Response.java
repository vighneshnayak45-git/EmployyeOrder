package com.example.employeereation.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Response<T> {

    int Status;
    String Message;
    private T data;
}
