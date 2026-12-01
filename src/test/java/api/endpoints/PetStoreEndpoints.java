package api.endpoints;

import static io.restassured.RestAssured.given;

import java.io.File;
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
		
		String post_url = getURL().getString("pet_post_url");
		
		Response res = given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payloads)
		.when()
			.post(post_url);
		
		return res;
		
	}
	
	public static Response getPetByStatus(String status) {
		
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
		
		String path = System.getProperty("user.dir") + "/testData/images/dog.jpg";
		File file = new File(path);
		
		String uploadImage = getURL().getString("pet_upload_image");
		
		Response res = given()
				.multiPart("file",file)
				.contentType("multipart/form-data")
			.pathParam("id", id)
		.when()
			.post(uploadImage);
		
		return res;
	}
	
	public static Response updatePetByID(int id, String name, String status) {
		
		String post_url = getURL().getString("pet_postByID_url");
		Response res = given()
			.formParam("name",name)
			.formParam("status",status)
			.contentType("application/x-www-form-urlencoded")
		    .accept("application/json")
		    .pathParam("id", id)
			
		.when()
			.post(post_url);
		return res;
	}


	
	
	

}
