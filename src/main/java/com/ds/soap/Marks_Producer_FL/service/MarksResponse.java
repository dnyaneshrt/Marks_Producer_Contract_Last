package com.ds.soap.Marks_Producer_FL.service;

import lombok.Data;

@Data
public class MarksResponse {
    private int total;
    private float percentage;
    private String success;

    // getters & setters
}
