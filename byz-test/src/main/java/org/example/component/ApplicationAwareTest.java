package org.example.component;

import org.example.bean.Cup;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * @Description TODO
 * @Date 2025/12/18 17:13
 * @Auth byz
 */
@Component
public class ApplicationAwareTest implements ApplicationContextAware {

	ApplicationContext applicationContext;


	Cup cup;

	@Autowired
	public void setCup(Cup cup){
		this.cup = cup;
	}

	public ApplicationAwareTest(){
		System.out.printf("-----------------------------ApplicationAwareTest()");
	}


	public Cup getCup(){
		return applicationContext.getBean(Cup.class);
	}


	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		// 利用 Aware接口回调特性来获取对应信息
		this.applicationContext = applicationContext;
	}
}
