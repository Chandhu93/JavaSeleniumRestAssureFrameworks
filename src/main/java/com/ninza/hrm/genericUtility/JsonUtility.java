package com.ninza.hrm.genericUtility;
import java.util.ArrayList;
import java.util.List;

import com.jayway.jsonpath.JsonPath;
import io.restassured.response.Response;

public class JsonUtility {

	Response resp;

// The filtered json path expression and return the List<String> that are filtered fields
// Here we have taken List<String> compared to ArrayList<String>
// because hiding implementation and can convert to any other implementation class in calling class 
	public List<String> getJsonPathList(String jsonPath) {
		List<Object> lst = JsonPath.read(resp.asString(), jsonPath);
		List<String> result = new ArrayList<>();
		for (Object obj : lst) {
			result.add(obj.toString());
		}
		return result;
	}
//	// Fetch all POIds
//    List<String> poIds = jsonUtils.getJsonPathList("purchaseOrders[*].POId");
//    System.out.println("All PO IDs: " + poIds);
//
//    // Fetch all POIds with paymentTerm = 100% Advance using filtered JSONPath
//		syntax --> ("[? (@.) ]")
//    List<String> poIDAdvance = jsonUtils.getJsonPathList("purchaseOrders[?(@.paymentTerm=='100% Advance')].POId");
// List<String> poId = JsonUtiliy.getJsonPathList("purchaseOrder[?(@.paymentTerm=='100% Advance' && 
//	@.DateOfDelivery < 10/7/2026)]"); 
//	
//	jsonPath expression operators ----> ==, !=, <, <=, >, >= 
//	logical ---->> &&, ||
//	
////	System.out.println("PO IDs with 100% Advance: " + poIDAdvance);
//
	
	
	
	// This method is used to check if a particular value exists in a filtered JSON response
	public boolean verifyDataOnJsonPath(String jsonXpath, String expertedData) {
		List<Object> lst = JsonPath.read(resp.asString(), jsonXpath);
		for (Object obj: lst) {
			if (expertedData.equals(obj.toString())) {
				System.out.println(expertedData+" is availabe");
				return true;
			}
		}
		System.out.println(expertedData+" is not availabe");
		return false;
	}

}















