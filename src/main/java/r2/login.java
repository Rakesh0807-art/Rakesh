package r2;
import java.util.ResourceBundle;
public class login {
	public static String validate(String username,String password) {
		if("admin".equals(username)&&
				"admin123".equals(password)) {
			return "login Successful";
		}
		return "login failed";
	}

}
