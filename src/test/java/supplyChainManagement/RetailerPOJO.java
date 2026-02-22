package supplyChainManagement;

public class RetailerPOJO {

	private String retailerName;
	private String phone;
	private String mailId;
	private String address;
	private String zipcode;
	
	public RetailerPOJO() { } //For deserialization  obj.readValue() search for empty constructor
	
	public RetailerPOJO(String retailerName, String phone,String mailId, String address, String zipcode) {
		this.retailerName=retailerName;
		this.phone= phone;
		this.mailId = mailId;
		this.address= address;
		this.zipcode= zipcode;
	}
	
	public String getRetailerName() 				{return retailerName;	}
	public void setRetailerName(String retailerName){ this.retailerName=retailerName;}
	
	public String getPhone() 				{return phone;}
	public void setPhone(String phone)		{ this.phone= phone; }
	
	public String getMailId() 				{return mailId;}
	public void setMailId(String mailId)	{ this.mailId= mailId; }
	
	public String getAddress() 				{return address;}
	public void setAddress(String address)	{ this.address= address; }
	
	public String getZipcode() 				{return zipcode;}
	public void setZipcode(String zipcode)	{ this.zipcode= zipcode; }
 }
