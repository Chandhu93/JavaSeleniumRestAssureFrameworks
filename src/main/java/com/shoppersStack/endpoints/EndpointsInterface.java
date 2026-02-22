package com.shoppersStack.endpoints;

import com.shoppersStack.baseClass.BaseAPIClass;

public interface EndpointsInterface  {
	
	public String  UsersLogin= "/users/login";
	public String AllProduts = "/products/alpha";
	public String ProdutsByZone = "/products";
	public String ShopperWishlist = "/shoppers/"+BaseAPIClass.shopperId+"/wishlist";
	public String ShopperCarts= "/shoppers/"+BaseAPIClass.shopperId+"/carts";
	public String ShopperAddress= "/shoppers/"+BaseAPIClass.shopperId+"/address";
	public String ShopperOrder = "/shoppers/"+BaseAPIClass.shopperId+"/orders";
	

}
