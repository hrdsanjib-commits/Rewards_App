package com.rewards.controller;

import com.rewards.RewardsApplication;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;

import java.util.Map;

/**
 * Simple integration test for the REST endpoints.
 */
@SpringBootTest(classes = RewardsApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RewardsControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void getAllRewards_endpointReturns200() {
        String url = "http://localhost:" + port + "/api/rewards";
        ResponseEntity<Map> resp = restTemplate.getForEntity(url, Map.class);
        Assertions.assertEquals(200, resp.getStatusCodeValue());
    }
}
