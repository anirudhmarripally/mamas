package com.MAMA.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.MAMA.Models.ContactUs;
import com.MAMA.Repo.ContactUsRepo;
import com.MAMA.Service.ContactUsService;

@Service
public class ContactUsServiceImpl implements ContactUsService {

	@Autowired
	ContactUsRepo contactUsRepo;

	@Autowired
	JavaMailSender javaMailSender;

	private final String ADMIN_EMAIL = "maamaashouses@gmail.com";

	@Override
	public ContactUs addDetails(ContactUs contactUs) {
		ContactUs savedContact = contactUsRepo.save(contactUs);
		sendConfirmationEmail(savedContact);
		// Send details email to admin
		sendAdminNotificationEmail(savedContact);

		return savedContact;
	}

	private void sendConfirmationEmail(ContactUs contact) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(contact.getEmailId()); // Assuming you have an email field in ContactUs
		mailMessage.setSubject("Thank you for contacting us");
		mailMessage.setText("Dear " + contact.getName()
				+ ",\n\nThank you for contacting us. We have received your message and will get back to you shortly.\n\nBest regards,\n From MaaMaa");

		javaMailSender.send(mailMessage);
	}

	private void sendAdminNotificationEmail(ContactUs enquiry) {
		try {
			SimpleMailMessage mailMessage = new SimpleMailMessage();
			mailMessage.setTo(ADMIN_EMAIL);
			mailMessage.setSubject("New Enquiry Received - IIA");
			mailMessage.setText("New enquiry received:\n\n" + "Name: " + enquiry.getName() + "\n" + "Email: "
					+ enquiry.getEmailId() + "\n" + "Mobile: " + enquiry.getMobileNumber() + "\n" + "Message: "
					+ enquiry.getMessage());

			javaMailSender.send(mailMessage);
		} catch (MailException e) {
			System.err.println("Failed to send email to admin: " + e.getMessage());
		}
	}

}
