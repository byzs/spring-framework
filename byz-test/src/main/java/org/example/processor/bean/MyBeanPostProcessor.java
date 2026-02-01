package org.example.processor.bean;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;
import org.springframework.util.SystemPropertyUtils;

/**
 * @Description Bean postProcessor
 * @Date 2025/12/23 19:47
 * @Auth byz
 */
@Component
public class MyBeanPostProcessor implements BeanPostProcessor {


	@Value("22323")
	private String dd;

	public MyBeanPostProcessor() {
		System.out.println("BeanPostProcessor");
	}

	@Override
	public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
		System.out.println("MyBeanPostProcessor ----- postProcessBeforeInitialization");
		return BeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
	}

	@Override
	public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
		System.out.println("MyBeanPostProcessor ----- postProcessAfterInitialization");
		return BeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
	}
}
