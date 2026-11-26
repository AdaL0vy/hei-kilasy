package hei.school;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class LogSmsSender implements SmsSender {

    private static final Logger log = LoggerFactory.getLogger(LogSmsSender.class);

    @Value("${kilasy.sms.simulate-failure:false}")
    private boolean simulateFailure;

    @Override
    public void send(String phoneNumber, String message) {
        if (simulateFailure) {
            throw new IllegalStateException("Fournisseur SMS indisponible (panne simulée)");
        }
        log.info("[SMS] {} : {}", phoneNumber, message);
    }
}