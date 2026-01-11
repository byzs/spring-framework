package org.example.bean;

import lombok.Data;
import org.springframework.beans.factory.InitializingBean;

/**
 * @Description TODO
 * @Date 2025/12/16 20:22
 * @Auth byz
 */
public class Cup {

	private String color;

	private String brand;


	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}
}
