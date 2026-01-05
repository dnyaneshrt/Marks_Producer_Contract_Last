package com.ds.soap.Marks_Producer_FL.service;

import org.springframework.stereotype.Service;
import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService(
        serviceName = "MarksService",
        targetNamespace = "http://service.soap.ds.com/"
)
@Service
public class MarksServiceImpl {

    @WebMethod
    public MarksResponse calculate(int s1, int s2, int s3, int s4, int s5, int s6) {

        int total = s1 + s2 + s3 + s4 + s5 + s6;
        float percentage = total / 6.0f;

        MarksResponse res = new MarksResponse();
        res.setSuccess("Mission Successful with Contract-Last approach!!");
        res.setTotal(total);
        res.setPercentage(percentage);

        return res;
    }
}
