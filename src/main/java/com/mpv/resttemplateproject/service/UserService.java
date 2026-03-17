package com.mpv.resttemplateproject.service;

import com.mpv.resttemplateproject.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private RestTemplate restTemplate;

    private final String baseURL = "http://94.198.50.185:7081/api/users";

    private String sessionId;

    public List<User> getAllUser (){
        ResponseEntity<List> response = restTemplate.exchange(baseURL, HttpMethod.GET, null, List.class);
        sessionId = response.getHeaders().getFirst("Set-Cookie");
        return response.getBody();
    }

    public String getSessionId() {
        return sessionId;
    }

    private HttpHeaders buildHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        if (sessionId != null) {
            headers.set("Cookie", sessionId);
        }
        return headers;
    }

    public ResponseEntity<String> addUser (User user){
        HttpEntity<User> requestEntity = new HttpEntity<>(user, buildHeaders());
        return restTemplate.exchange(baseURL, HttpMethod.POST, requestEntity, String.class);
    }

    public ResponseEntity<String> updateUser (Long userId, User user){
        HttpEntity<User> requestEntity = new HttpEntity<>(user, buildHeaders());
        return restTemplate.exchange(baseURL, HttpMethod.PUT, requestEntity, String.class);
    }

    public ResponseEntity <String> deleteUser (Long userId){
        String url = baseURL + "/" + userId;
        HttpEntity<User> requestEntity = new HttpEntity<>(buildHeaders());
        return restTemplate.exchange(url, HttpMethod.DELETE, requestEntity, String.class);
    }

    }


