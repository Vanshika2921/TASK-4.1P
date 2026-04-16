package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 * @author Ahsan Habib
 */
public class LoginFormTest 
{

	@Test
	public void testStudentIdentity() {
		String studentId = "225159328";
		System.out.println("Testing Student ID: " + studentId);
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Vanshika Dhawan";
		System.out.println("Testing Student Name: " + studentName);
		Assert.assertNotNull("Student name is null", studentName);
	}
	
	@Test
    public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode()
    {
		LoginStatus status = LoginForm.login(null, null);
		System.out.println("Empty username & password: " + status);
		Assert.assertTrue( status.isLoginSuccess() == false );
    }
	
	/*
	 * Write more test functions below.
	 */

	@Test
	public void testEmptyUsernameWrongPassword() {
		LoginStatus status = LoginForm.login(null, "xyz");
		System.out.println("Empty username, wrong password: " + status);
		Assert.assertFalse(status.isLoginSuccess());
	}

	@Test
	public void testWrongUsernameWrongPassword() {
		LoginStatus status = LoginForm.login("abc", "xyz");
		System.out.println("Wrong username, wrong password: " + status);
		Assert.assertFalse(status.isLoginSuccess());
	}

	@Test
	public void testCorrectUsernameEmptyPassword() {
		LoginStatus status = LoginForm.login("ahsan", null);
		System.out.println("Correct username, empty password: " + status);
		Assert.assertFalse(status.isLoginSuccess());
	}

	@Test
	public void testCorrectUsernameWrongPassword() {
		LoginStatus status = LoginForm.login("ahsan", "xyz");
		System.out.println("Correct username, wrong password: " + status);
		Assert.assertFalse(status.isLoginSuccess());
	}

	@Test
	public void testEmptyUsernameCorrectPassword() {
		LoginStatus status = LoginForm.login(null, "ahsan_pass");
		System.out.println("Empty username, correct password: " + status);
		Assert.assertFalse(status.isLoginSuccess());
	}

	@Test
	public void testWrongUsernameCorrectPassword() {
		LoginStatus status = LoginForm.login("abc", "ahsan_pass");
		System.out.println("Wrong username, correct password: " + status);
		Assert.assertFalse(status.isLoginSuccess());
	}

	@Test
	public void testCorrectLogin() {
		LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
		System.out.println("Correct login: " + status);
		Assert.assertTrue(status.isLoginSuccess());
	}

	@Test
	public void testValidationCodeEmpty() {
		boolean result = LoginForm.validateCode(null);
		System.out.println("Validation code empty: " + result);
		Assert.assertFalse(result);
	}

	@Test
	public void testValidationCodeWrong() {
		boolean result = LoginForm.validateCode("abcd");
		System.out.println("Validation code wrong: " + result);
		Assert.assertFalse(result);
	}

	@Test
	public void testValidationCodeCorrect() {
		boolean result = LoginForm.validateCode("123456");
		System.out.println("Validation code correct: " + result);
		Assert.assertTrue(result);
	}

}