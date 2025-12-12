package com.example.w2.listener;

import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpSessionAttributeListener;
import jakarta.servlet.http.HttpSessionBindingEvent;
import lombok.extern.java.Log;
import lombok.extern.log4j.Log4j2;

@WebServlet
@Log4j2
public class LoginListener implements HttpSessionAttributeListener {
    @Override
    public void attributeAdded(HttpSessionBindingEvent event) {
        String name = event.getName();
        Object obj = event.getValue();
        if(name.equals("loginfo")){
            log.info("A user logined");
            log.info(obj);
        }
    }
}
