package api.endpoints;

/*
Create User - https://petstore.swagger.io/v2/user/createWithList
Get User  - https://petstore.swagger.io/v2/user/{username}
Put User - https://petstore.swagger.io/v2/user/{username}
Delete User - https://petstore.swagger.io/v2/user/{username}
*/


public class Routes {
	
	
	// User Module
	
	public static String base_url =   "https://petstore.swagger.io/v2";
	
	public static String post_url =   base_url + "/user";
	
	public static String list_post_url = base_url + "/user/createWithList";
	
	public static String array_post_url = base_url + "/user/createWithArray";
	
	public static String get_url =    base_url + "/user/{username}";
	
	public static String put_url =    base_url + "/user/{username}";

	public static String delete_url = base_url + "/user/{username}";
	
	public static String get_login_url = base_url + "/user/login";
	
	// Pet Module
	// Store Module
	
	

}
