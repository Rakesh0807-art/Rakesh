package login;
import org.testng.Assert;
import org.testng.annotations.Test;


public class t1 {
	@Test
	public void testValidLogin() {
		Assert.assertEquals(
				r2.login.validate("admin","admin123"),
				"login Successfull"
				);
	}
	@Test
	public void testWrongPassword() {
		Assert.assertEquals(
				r2.login.validate("admin","wrongpass"),
				"login failed"
				);
	}
	@Test
	public void testWrongUsername() {
		Assert.assertEquals(
				r2.login.validate("wronguser","admin123"),
				"login failed"
				);
	}

}
