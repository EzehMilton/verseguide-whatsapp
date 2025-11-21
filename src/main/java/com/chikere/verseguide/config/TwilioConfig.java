package com.chikere.verseguide.config;

import com.twilio.Twilio;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TwilioConfig {

    private final TwilioProperties props;

    public TwilioConfig(TwilioProperties props) {
        this.props = props;
        Twilio.init(props.getAccountSid(), props.getAuthToken());
    }
}
