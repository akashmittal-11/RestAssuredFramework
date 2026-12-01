package api.payloads;

import java.util.List;

public class PetStore {
	
	int id;
	String name;

	private List<String> photoUrls;
	String status;

	private PetCategory category;
	
	private java.util.List<PetTags> tags;
	
	public PetCategory getCategory() {
		return category;
	}
	public void setCategory(PetCategory category) {
		this.category = category;
	}
	public java.util.List<PetTags> getTags() {
		return tags;
	}
	public void setTags(java.util.List<PetTags> tags) {
		this.tags = tags;
	}

	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
    public List<String> getPhotoUrls() {
		return photoUrls;
	}
	public void setPhotoUrls(List<String> photoUrls) {
		this.photoUrls = photoUrls;
	}

	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}



}
