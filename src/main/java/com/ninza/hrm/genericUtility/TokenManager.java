package com.ninza.hrm.genericUtility;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

import java.time.Instant;

public class TokenManager {

	private static String accessToken;
	private static long tokenCreatedTime;

	static long refreshTime = 14 * 60 * 1000;  // 14 mins

	public String getAccessToken() {
		// Check if token is null or expired
		if (accessToken == null || System.currentTimeMillis() - tokenCreatedTime >= refreshTime ) {
			refreshToken();
		}
		return accessToken;
	}


	public static void refreshToken() {
		Response resp;
		resp= given()
				.formParam("client_id", "ninza-client")
				.formParam("client_secret", "gPQBf1Yxew5OMccMhzos1GefIyiSnXzM")
				.formParam("grant_type", "client_credentials")
				.when()
				.post("https://api.example.com/oauth2/token"); // end-point oauth2/token

		accessToken = resp.jsonPath().getString("access_token");
		tokenCreatedTime = System.currentTimeMillis();
	}

}
