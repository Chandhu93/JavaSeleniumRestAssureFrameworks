package com.shopperStack.shopperPOJOClassUtility;

public class ShopperOrdersPOJO {
	
	private ShopperAddressPOJO address;
	private String paymentMode;
	
	public ShopperOrdersPOJO() {}
	
	public ShopperOrdersPOJO(ShopperAddressPOJO address, String paymentMode) {
		this.address= address;
		this.paymentMode = paymentMode;
	}
	
	public ShopperAddressPOJO getAddress() { return address; }
	public void setAddress (ShopperAddressPOJO address) { this.address=address;}
	
	public String getPaymentMode() { return paymentMode;}
	public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
	
}
