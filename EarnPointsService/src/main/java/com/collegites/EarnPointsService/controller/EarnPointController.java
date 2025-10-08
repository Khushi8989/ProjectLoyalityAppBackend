package com.collegites.EarnPointsService.controller;

import com.collegites.EarnPointsService.dto.Request;
import com.collegites.EarnPointsService.dto.Response;
import com.collegites.EarnPointsService.service.EarnPointsService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/earnPoints")
public class EarnPointController {

    private final EarnPointsService earnPointsService;

    public EarnPointController(EarnPointsService earnPointsService) {
        this.earnPointsService = earnPointsService;
    }

    @PostMapping("/process")
    public ResponseEntity<Response> processPoints(@Valid  @RequestBody Request request) {
        Response response = earnPointsService.processPoints(request);
        return ResponseEntity.ok(response);
    }
}
