package com.interceptores_http.practica_ejemplo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/app")
public class AppController {

    @GetMapping("/foo")
    public Map<String, Object> foo() {
        return Collections.singletonMap("message", "handler de APP CONTROLLER");
    }

    @GetMapping("/bar")
    public Map<String, Object> bar() {
        return Collections.singletonMap("message", "handler de bar CONTROLLER");
    }

    @GetMapping("/baz")
    public Map<String, Object> baz() {
        return Collections.singletonMap("message", "handler de baz CONTROLLER");
    }

}
