package com.example.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class MainController {

    private final MainService mainService;

    public MainController(MainService mainService) {
        this.mainService = mainService;
    }

    @PostMapping("/send-email")
    public Mono<Void> sendMessage(@RequestBody SendEmailDTO sendEmail) {
        return mainService.sendEmail("Email to whom to send", "New Message from Portfolio", sendEmail.text);
    }


}

class SendEmailDTO {
    public String text;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

}