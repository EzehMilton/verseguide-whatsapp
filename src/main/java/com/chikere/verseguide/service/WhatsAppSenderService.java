package com.chikere.verseguide.service;

import com.chikere.verseguide.config.TwilioProperties;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WhatsAppSenderService {

    private final TwilioProperties props;

    public void send(String to, String message) {
        try {
            Message.creator(
                    new PhoneNumber(to),
                    new PhoneNumber(props.getFromNumber()),
                    message
            ).create();

            log.info("Sent WhatsApp message to {}: {}", to, message);

        } catch (Exception e) {
            log.error("Failed to send WhatsApp message to {}: {}", to, e.getMessage(), e);
        }
    }
}
