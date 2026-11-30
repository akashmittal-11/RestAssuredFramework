package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payloads.PetStore;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class PetStoreEndpoints {
	
	public static ResourceBundle getURL() {
		ResourceBundle prop = ResourceBundle.getBundle("propertiesFile");
		return prop;	
	}
	
	public static Response createPet(PetStore payloads) {
		
		String post_url = getURL().getString("post_url");
		
		Response res = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payloads)
		.when()
			.post(post_url);
		
		return res;
		
	}
	
	public Response getPetByStatus(String status) {
		
		String getByStatus = getURL().getString("pet_getByStatus_url");
		Response res = given()
			.queryParam("status", status)
		.when()
			.get(getByStatus);
		
		return res;
		
	}
	
	public static Response getPetByID(int id) {
		
		String getByStatus = getURL().getString("pet_getByID_url");
		Response res = given()
			.pathParam("id", id)
		.when()
			.get(getByStatus);
		
		return res;
		
	}

	public static Response deletePet(int id) {
	
	String deletePet = getURL().getString("pet_delete_url");
	Response res = given()
		.pathParam("id", id)
	.when()
		.delete(deletePet);
	
	return res;
}
	
	public static Response uploadImage(int id) {
		
		String uploadImage = getURL().getString("pet_upload_image");
		Response res = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
			.pathParam("id", id)
		.when()
			.post(uploadImage);
		
		return res;
	}
	



	
	
	
	

}
