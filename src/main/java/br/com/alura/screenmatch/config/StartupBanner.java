package br.com.alura.screenmatch.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class StartupBanner {

    private static final Logger logger =
            LoggerFactory.getLogger(StartupBanner.class);

    @EventListener(ApplicationReadyEvent.class)
    public void showBanner() {
        logger.info("""
                
                
                
                =================================
                        Application started!
                =================================
                
                """);
    }
}

