package com.example.demo.binding;


public class Product {
	
	private String id;
	private String name;
	private Data data;
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", data=" + data + "]";
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Data getData() {
		return data;
	}
	public void setData(Data data) {
		this.data = data;
	}

}
