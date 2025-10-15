package com.shineway.iam_service.Cotroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestIam {
    @GetMapping("/testIma") public String home() { return "Heloo";}
}
