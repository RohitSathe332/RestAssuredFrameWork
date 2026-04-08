package api.endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*; // Import for given(), when(), etc.

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import api.payload.User;

// Created to perform Create, Read, Update, Delete requests for User API

public class UserEndPoints {
	public static String getURL(String key) {

	    Properties prop = new Properties();
	    String url = null;

	    try {
	        InputStream input = UserEndPoints.class
	                .getClassLoader()
	                .getResourceAsStream("files/config.properties");

	        if (input == null) {
	            throw new RuntimeException("config.properties file not found");
	        }

	        prop.load(input);
	        url = prop.getProperty(key);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return url;
	}

	public static Response createUser(User payload) {

	    String url = getURL("post_url");   // ✅ correct usage

	    Response response = given()
	            .contentType(ContentType.JSON)
	            .accept(ContentType.JSON)
	            .body(payload)
	            .when()
	            .post(url);

	    return response;
	}

	public static Response readUser(String userName) {

	    String url = getURL("get_url");   // ✅ from config.properties

	    Response response = given()
	            .pathParam("username", userName)
	            .when()
	            .get(url);

	    return response;
	}

	public static Response updateUser(String userName, User payload) {

	    String url = getURL("update_url");   // ✅ from config

	    Response response = given()
	            .contentType(ContentType.JSON)
	            .accept(ContentType.JSON)
	            .pathParam("username", userName)
	            .body(payload)
	            .when()
	            .put(url);

	    return response;
	}

	public static Response deleteUser(String userName) {

	    String url = getURL("delete_url");   // ✅ from config

	    Response response = given()
	            .pathParam("username", userName)
	            .when()
	            .delete(url);

	    return response;
	}
}
