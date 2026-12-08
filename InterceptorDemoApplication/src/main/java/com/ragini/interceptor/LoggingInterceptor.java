package com.ragini.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler){

        System.out.println(" ------------ Logging Interceptor --------- ");
        System.out.println(" ------------ Incoming Request --------- ");

        System.out.println("HTTP Method : "+ request.getMethod());
        System.out.println("Request URI : "+ request.getRequestURI());
        System.out.println("Request Parameters : "+ request.getQueryString());
        System.out.println("Client IP : "+ request.getRemoteAddr());
        System.out.println("Token Header : "+ request.getHeader("token"));

//     HandlerMethod method = (HandlerMethod) handler ;

        if(handler instanceof HandlerMethod method){

            String controllerName = method.getBeanType().getName() ;
            String methodName = method.getMethod().getName() ;

            System.out.println("PreHandle called ");
            System.out.println("Controller Name "+ controllerName);
            System.out.println("Method Name "+ methodName);
        }
        return true ;
    }

    @Override
    public void postHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            ModelAndView modelAndView){

        System.out.println("PostHandle called ");
    }
    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) throws Exception {

        System.out.println(" -------- AfterCompletion called ------- ");
        System.out.println("Response status : "+(response.getStatus()) );
    }

}
