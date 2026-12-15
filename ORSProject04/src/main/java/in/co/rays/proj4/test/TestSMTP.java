package in.co.rays.proj4.test;

import java.util.HashMap;

import in.co.rays.proj4.exception.ApplicationException;
import in.co.rays.proj4.util.EmailBuilder;
import in.co.rays.proj4.util.EmailMessage;
import in.co.rays.proj4.util.EmailUtility;

public class TestSMTP {

	public static void main(String[] args) {

//		testUserRegistrationMail();
//		testForgetPasswordMail();
		testChangePasswordMail();

	}

	private static void testUserRegistrationMail() {

		HashMap<String, String> map = new HashMap<String, String>();

		map.put("login", "porwallakhan369@gmail.com");
		map.put("password", "pass123");

		String registermsg = EmailBuilder.getUserRegistrationMessage(map);

		EmailMessage msg = new EmailMessage();

		msg.setTo(map.get("login"));
		msg.setSubject("user registration successfully");
		msg.setMessageType(EmailMessage.HTML_MSG);
		msg.setMessage(registermsg);

		System.out.println(msg);

		EmailUtility.sendMail(msg);

		System.out.println("mail send successfully");

	}

	private static void testForgetPasswordMail() throws ApplicationException {

		HashMap<String, String> map = new HashMap<String, String>();

		map.put("firstName", "Lakhan");
		map.put("lastName", "Porwal");
		map.put("login", "porwallakhan369@gmail.com");
		map.put("password", "pass@123");

		String forgetPasswordMsg = EmailBuilder.getForgetPasswordMessage(map);

		EmailMessage msg = new EmailMessage();

		msg.setTo(map.get("login"));
		msg.setSubject("Forget Password");
		msg.setMessageType(EmailMessage.HTML_MSG);
		msg.setMessage(forgetPasswordMsg);

		System.out.println(msg);

		EmailUtility.sendMail(msg);

		System.out.println("Forget Password Mail Sent Successfully");

	}

	private static void testChangePasswordMail() throws ApplicationException {

		HashMap<String, String> map = new HashMap<String, String>();

		map.put("firstName", "Lakhan");
		map.put("lastName", "Porwal");
		map.put("login", "porwallakhan369@gmail.com");
		map.put("password", "pass@123");

		String changePasswordMsg = EmailBuilder.getChangePasswordMessage(map);

		EmailMessage msg = new EmailMessage();

		msg.setTo(map.get("login"));
		msg.setSubject("Change Password Successfully");
		msg.setMessageType(EmailMessage.HTML_MSG);
		msg.setMessage(changePasswordMsg);

		System.out.println(msg);

		EmailUtility.sendMail(msg);

		System.out.println("Change Password Mail Sent Successfully");

	}

}
