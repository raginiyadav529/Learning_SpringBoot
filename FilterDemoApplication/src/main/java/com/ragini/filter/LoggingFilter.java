package com.ragini.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.UUID;

//@Component
//@Order(2)
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest,
                         ServletResponse servletResponse,
                         FilterChain filterChain)
            throws IOException, ServletException {

        long startTime = System.currentTimeMillis() ;

        System.out.println("Request entered in logging filter !");

        HttpServletRequest request = (HttpServletRequest) servletRequest ;
        HttpServletResponse response = (HttpServletResponse) servletResponse ;

        String requestId = UUID.randomUUID().toString();
        response.setHeader("X-Request-ID", requestId);

        // Request log
        System.out.println("Incoming request : "+ request.getMethod()+" "+ request.getRequestURI());

        try{

            filterChain.doFilter(servletRequest , servletResponse);
        }
        finally {

            long duration = System.currentTimeMillis() - startTime ;

            // Response log
            System.out.println("Response status :"+ response.getStatus() +" ");
            System.out.println("API Response Time : " + duration);
        }
    }
}
