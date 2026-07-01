package com.sachintha.api.service;

import com.sachintha.api.dtos.response.HelloResponse;

public interface SayHelloService {

    HelloResponse sayHello(String name);

}
