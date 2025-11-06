package com.app.service;

import org.springframework.stereotype.Component;

@Component("oracle")
public class OracleDatasource implements DataSource {
    @Override
    public String[] getEmails() {
        return new String[] {"mysqlone@gmail.com","mysqltwo@gmail.com"};
    }
}
