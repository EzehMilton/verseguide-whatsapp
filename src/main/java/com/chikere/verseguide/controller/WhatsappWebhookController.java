package com.chikere.verseguide.controller;

import com.chikere.verseguide.service.WhatsAppMessageService;
import com.chikere.verseguide.service.WhatsAppSenderService;
import com.chikere.verseguide.util.MessageSanitizer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Slf4j
@RequestMapping("/whatsapp")
public class WhatsappWebhookController {

    private final WhatsAppMessageService messageService;
    private final WhatsAppSenderService senderService;

    public WhatsappWebhookController(WhatsAppMessageService messageService,
                                     WhatsAppSenderService senderService) {
        this.messageService = messageService;
        this.senderService = senderService;
    }

    @PostMapping(value = "/webhook", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<String> handleWebhook(@RequestParam Map<String, String> params) {

        String from = params.getOrDefault("From", "").trim();
        String body = params.getOrDefault("Body", "").trim();

        if (from.isBlank()) {
            return ResponseEntity.badRequest().body("Missing sender number");
        }

        log.info("Incoming WhatsApp message from {}: {}", from, body);

        String cleaned = MessageSanitizer.clean(body);

        String reply;
        if ("status".equalsIgnoreCase(cleaned)) {
            reply = messageService.handleStatus(from);
        } else {
            reply = messageService.handleIncomingMessage(from, cleaned);
        }

        senderService.send(from, reply);

        return ResponseEntity.ok("OK");
    }

}
