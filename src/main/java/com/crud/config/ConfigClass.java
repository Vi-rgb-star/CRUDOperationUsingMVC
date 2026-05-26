package com.crud.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages= {
		"com.crud.controller",
		"com.crud.dao",
		"com.crud.service"
})
public class ConfigClass {

}
