package scenario;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

class AppleMacPOJO {
	
	private String name;
	private String data;
	private Object dataObj;

	public AppleMacPOJO() {

	}
	public AppleMacPOJO(String name, String data, Object dataObj) {
		this.name= name;
		this .data= data;
		this.dataObj = dataObj;
	}
	
	public Object getDataObj() {
		return dataObj;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name= name;
	}

	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data= data;
	}

}

class dataObj { 
	
	private int year;
	private double price;
	private String cpuModel;
	private String hardDiskSize;
	
	public dataObj () {
		
	}
	public dataObj (int year, double price, String cpuModel, String hardDiskSize) {
		this.year=year;
		this.price = price;
		this.cpuModel = cpuModel;
		this.hardDiskSize = hardDiskSize;
	}

	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price= price;
	}

	public String getCPUModel() {
		return cpuModel;
	}
	public void setCPUModel(String cpuModel) {
		this.cpuModel= cpuModel;
	}
	
	public String getHardDiskSize() {
		return hardDiskSize;
	}
	public void setHardDiskSize(String hardDiskSize) {
		this.hardDiskSize= hardDiskSize;
	}
}

class SerializationApple {
	@Test
	public void serial() throws IOException {
		
		dataObj dObj = new dataObj(2020, 1899.88, "Intel i99", "18 TB");
		AppleMacPOJO aObj = new AppleMacPOJO("Apple 16", "data", dObj) ;
		ObjectMapper out = new ObjectMapper();
		out.writeValue(new File("./src/test/resources/appleMac.json"), aObj);
	}
	

}















