package com.aababou.FoodApp.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/*
author otman
    */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Response<T> {

    private int statusCode; // e.g 200 , 501 , 400
    private String message; // additional information about the response
    private T data; // the actual data payload
    private Map<String, Serializable> meta;
}
