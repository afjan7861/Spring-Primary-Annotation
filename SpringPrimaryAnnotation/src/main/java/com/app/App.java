package com.app;

import com.app.config.AppConfiguration;
import com.app.service.EmailService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {

        ApplicationContext context=new AnnotationConfigApplicationContext(AppConfiguration.class);

        EmailService emailService=context.getBean(EmailService.class);

        emailService.sendMails();
    }
}
