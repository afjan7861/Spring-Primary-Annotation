package com.app.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("mysql")
@Primary
public class MySQLDatasource implements DataSource {
    @Override
    public String[] getEmails() {
        return new String[] {"mysqlone@gmail.com","mysqltwo@gmail.com"};
    }
}
