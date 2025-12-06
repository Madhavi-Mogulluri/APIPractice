package fakestoreAPI;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FakePoJo {
	//
	
	private int id;
	private String UserName;
	private String email;
	private String password;
	private  Name name;
	private  Address address;
	private int phone;
	private int __v;
	
	
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class Name{
		
		private String firstName;
		private String lastName;
		
		
	}
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public static class Address{
		
		private String city;
		private String street;
		private int number;
		private int zipcode;
		private Geolocation geolocation;
		
		@Data
		@NoArgsConstructor
		@AllArgsConstructor
		@Builder
		public static class Geolocation{
			private String lat;
			private String longitude;
		}
		
	}
	
	
	
	

}
