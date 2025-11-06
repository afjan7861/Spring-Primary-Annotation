package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class EmailService {

    public DataSource dataSource;

    @Autowired
    public EmailService(DataSource dataSource){
        super();
        this.dataSource=dataSource;

    }
    public void sendMails()
    {
        String[] emails=dataSource.getEmails();

        for (String email:emails)
        {
            System.out.println(email);
        }
    }
}
