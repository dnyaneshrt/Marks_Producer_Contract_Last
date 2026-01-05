package com.ds.soap.Marks_Producer_FL.service;


import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService(name = "MarksService", targetNamespace = "http://service.soap.ds.com/")
public interface MarksService {

    @WebMethod
    MarksResponse calculate(int s1, int s2, int s3, int s4, int s5, int s6);
}
