package PetstroeApiwithLombok;

import java.util.Arrays;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PetPojo {
	
	private int id;
	private String name;
	private String status;
	private List<String> photoUrls;
	private Category category;
	private List<Tag> tags;
	
//since category-object, photourl=array,tags-arrayof objects, if it object need to create inner class
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Builder
	public static class Category{
		private int id;
		private String name;
		
	}
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Builder
	public static class Tag{
		private int id;
		private String name;
		
	}
	
	
	
	
	
	
	
	
	
	

}
