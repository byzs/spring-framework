package org.example.processor;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

/**
 * @Description TODO
 * @Date 2025/12/23 19:59
 * @Auth byz
 */
@Component
public class MyInitializingBean implements InitializingBean {
	@Override
	public void afterPropertiesSet() throws Exception {
		System.out.println("MyInitializingBean ----- afterPropertiesSet");
	}
}
