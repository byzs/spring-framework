package org.example.processor.bean;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.DestructionAwareBeanPostProcessor;
import org.springframework.stereotype.Component;

/**
 * @Description TODO
 * @Date 2025/12/23 19:49
 * @Auth byz
 */
@Component
public class MyDestructionAwareBeanPostProcessor implements DestructionAwareBeanPostProcessor {

	public MyDestructionAwareBeanPostProcessor() {
		System.out.println("DestructionAwareBeanPostProcessor");
	}

	@Override
	public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
		System.out.println("MyDestructionAwareBeanPostProcessor ------ postProcessBeforeInitialization");
		return DestructionAwareBeanPostProcessor.super.postProcessBeforeInitialization(bean, beanName);
	}

	@Override
	public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
		System.out.println("MyDestructionAwareBeanPostProcessor ----- postProcessAfterInitialization");
		return DestructionAwareBeanPostProcessor.super.postProcessAfterInitialization(bean, beanName);
	}

	@Override
	public void postProcessBeforeDestruction(Object bean, String beanName) throws BeansException {
		System.out.println("MyDestructionAwareBeanPostProcessor ----- postProcessBeforeDestruction");
	}

	@Override
	public boolean requiresDestruction(Object bean) {
		System.out.println("MyDestructionAwareBeanPostProcessor ----- requiresDestruction");
		return DestructionAwareBeanPostProcessor.super.requiresDestruction(bean);
	}
}
