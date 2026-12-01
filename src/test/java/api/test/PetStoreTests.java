package api.test;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.PetStoreEndpoints;
import api.payloads.PetCategory;
import api.payloads.PetStore;
import api.payloads.PetTags;
import io.restassured.response.Response;

public class PetStoreTests {
	
	
	Faker fake = new Faker();
	PetStoreEndpoints petEndpoints = new PetStoreEndpoints();
	PetStore petstore = new PetStore();
	PetTags pettags = new PetTags();
	PetCategory petcategory = new PetCategory();
	
	public PetStore setup() {
		
		String[] options = new String[] {"available", "pending", "sold"};

		int id = fake.number().numberBetween(0, 1000);
		int categoryId = fake.number().numberBetween(0, 1000);
		String categoryName = "Category_" + fake.name().firstName();
		String petName = "Pet " + fake.name().firstName();
		String status = fake.options().option(options);

		petstore.setId(id);
		
		petcategory.setId(categoryId);
		petcategory.setName(categoryName);
		petstore.setCategory(petcategory);

		petstore.setName(petName);
		
		List<String> photosUrls= new ArrayList<>();
		String url1 = "https://www.instagram.com/reel/DSe_OQUk3Ww/";
		String url2 = "https://www.dreamstime.com/photos-images/dog-white.html";
		photosUrls.add(url1);
		photosUrls.add(url2);
		petstore.setPhotoUrls(photosUrls);		

		List<PetTags> tags = new ArrayList<PetTags>();
		String[] tagname = {"friendly","cute","blueeys"}; 

		for(int i=1;i<=5;i++) {
			PetTags pet_tags = new PetTags();
			pet_tags.setId(i);
			String option = fake.options().option(tagname);
			pet_tags.setName(option);
			tags.add(pet_tags);
		}
		petstore.setTags(tags);
		
		petstore.setStatus(status);
		
		return petstore;
	}
	
	@Test(priority=1)
	public void createPet() {
		
		PetStore payloads = setup();
		
		Response res = PetStoreEndpoints.createPet(payloads);
		res.then().log().all();
		assertEquals(res.getStatusCode(), 200);
	}
	
	@Test(priority=2,dependsOnMethods = "createPet")
	public void getPetByID() {

		Response res = PetStoreEndpoints.getPetByID(this.petstore.getId());
		res.then().log().all();
		assertEquals(res.getStatusCode(), 200);
	}
	
	@Test(priority=3,dependsOnMethods = "createPet")
	public void uploadImage() {
		
		Response res = PetStoreEndpoints.uploadImage(this.petstore.getId());
		int code = res.getStatusCode();
		Assert.assertEquals(200, code);
	}
	
	@Test(priority=4,dependsOnMethods = "createPet")
	public void getPetByStatus() {
		Response res = PetStoreEndpoints.getPetByStatus(this.petstore.getStatus());
		res.then().log().all();
		assertEquals(res.getStatusCode(), 200);
	}
	
	@Test(priority=5,dependsOnMethods = "createPet")
	public void updatePetById() {
		String[] options = new String[] {"available", "pending", "sold"};

		String name = "Pet " + fake.name().firstName();
		String status = fake.options().option(options);
		
		Response res = PetStoreEndpoints.updatePetByID(this.petstore.getId(),name, status );
		Assert.assertEquals(200, res.getStatusCode()); 
	}
	
	@Test(priority=6,dependsOnMethods = "createPet")
	public void deletePetById() {

		Response res = PetStoreEndpoints.deletePet(this.petstore.getId());
		res.then().log().all();
		assertEquals(res.getStatusCode(), 200);
	}

}
