package com.lambdadelete;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AWSLambdaDeleteFunWithJava implements RequestHandler<Map<String, Object>, String> {
    @Override
    public String handleRequest(Map<String, Object> event, Context context) {
    	
    	List<String> keys = new ArrayList<>(event.keySet());
        String firstKey = keys.get(0);
    	String message="File Object is Successfully Deleted!! First Key Value: "+firstKey;
		System.out.println(message); 
        return "Event keys: " + event.keySet();
    }
}
