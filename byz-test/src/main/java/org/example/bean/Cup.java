package org.example.bean;

import lombok.Data;
import org.springframework.beans.factory.InitializingBean;

public class Cup {

	private String color;

	private String brand;

	public Cup() {
		System.out.printf("-----------------Cup()");
	}

	public Cup(String brand, String color) {
		this.brand = brand;
		this.color = color;
	}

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
