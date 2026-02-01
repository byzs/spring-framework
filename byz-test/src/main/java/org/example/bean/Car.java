package org.example.bean;

import lombok.Data;

/**
 * @Date 2025/12/16 8:22
 * @Auth byz
 */
public class Car {

	private String brand;

	private String color;

	public Car() {
		System.out.printf("-------------------Car");
	}

	public Car(String brand, String color) {
		this.brand = brand;
		this.color = color;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
}
