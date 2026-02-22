package com.shopperStack.shopperPOJOClassUtility;

public class ProductAndQuantityPOJO {
	
	private String productId;
	private String quantity;
	
	public ProductAndQuantityPOJO() {}
	public ProductAndQuantityPOJO(String productId, String quantity) {
		this.productId = productId;
		this.quantity  = quantity;
	}
	
	public String getProductId() { return productId; }
	public void setProductId(String productId) { this.productId = productId; }
	
	public String getQuantity() {return quantity; }
	public void setQuantity(String quantity) { this.quantity= quantity; }
}
