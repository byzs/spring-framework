package org.example.config;

import org.example.bean.Cup;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * @Date 2025/12/16 20:13
 * @Auth byz
 */
@Configuration
@ComponentScan("org.example")
public class TestConfig {
	@Bean("cup")
	public Cup getCup(){
		Cup cup = new Cup();
		cup.setBrand("XXXX");
		cup.setColor("white");
		return cup;
	}

}
