package com.kunal.smartsearch;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;
@EnableAsync @EnableCaching @SpringBootApplication
public class SmartSearchApplication { public static void main(String[] args){ SpringApplication.run(SmartSearchApplication.class,args); } }
