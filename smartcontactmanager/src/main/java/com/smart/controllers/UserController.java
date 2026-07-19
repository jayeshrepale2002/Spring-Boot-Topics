package com.smart.controllers;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.smart.dao.ContactRepository;
import com.smart.dao.UserRepository;
import com.smart.entities.Contact;
import com.smart.entities.User;
import com.smart.helper.Message;

import jakarta.persistence.CascadeType;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private ContactRepository contactRepository;

//	method for adding common data to response 
	@ModelAttribute
	public void addCommonData(Model model, Principal principal) {

		String userName = principal.getName();
		System.out.println("Username: " + userName);

//		get the user using username(Email)

		User user = userRepository.getUserByUserName(userName);

		System.out.println("User: " + user);

		model.addAttribute("user", user);

	}

//	dashboard home
	@RequestMapping("/index")
	public String dashboard(Model model, Principal principal) {

		model.addAttribute("title", "User Dashboard");

		return "normal/user_dashboard";
	}

//	open add form handler 
	@GetMapping("/add-contact")
	public String openAddContactForm(Model model) {

		model.addAttribute("title", "Add Contact");
		model.addAttribute("contact", new Contact());

		return "normal/add_contact_form";
	}

//	processing add contact form 
	@PostMapping("/process-contact")
	public String processContact(@ModelAttribute Contact contact, @RequestParam("profileImage") MultipartFile file,
			Principal principal, HttpSession session) {

		try {
			String name = principal.getName();
			User user = userRepository.getUserByUserName(name);

//			processing and uploading file..

			if (file.isEmpty()) {
//				if the file is empty then try our message 
				System.out.println("File is empty");
				contact.setImage("contact.png");

			} else {
//				save the file to folder and update the name to contact 
				contact.setImage(file.getOriginalFilename());

				File saveFile = new ClassPathResource("/static/images").getFile(); // It returns file object.

				Path path = Paths.get(saveFile.getAbsolutePath() + File.separator + file.getOriginalFilename());

				Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

				System.out.println("Image is uploaded...");
			}

			contact.setUser(user);

			user.getContacts().add(contact);

			userRepository.save(user);

			System.out.println("Contact:- " + contact);

			System.out.println("Added to database...");

//			message success....

			session.setAttribute("message", new Message("Your contact is added!! Add more..", "success"));

		} catch (Exception exception) {

			System.out.println("ERROR: " + exception.getMessage());

			exception.printStackTrace();

//			message error....

			session.setAttribute("message", new Message("Something went wrong!! try again..", "danger"));
		}

		return "normal/add_contact_form";
	}

//	show contacts handler 
//	per page = 5[n]
//	current page = 0 [page]
	@GetMapping("/show-contacts/{page}")
	public String showContacts(@PathVariable("page") Integer page, Model model, Principal principal) {

		model.addAttribute("title", "User Contacts");

//		1st way to get contacts 
//		String userName = principal.getName();
//
//		User user = userRepository.getUserByUserName(userName);
//
//		List<Contact> contacts = user.getContacts();

//		2nd way to get contacts 
		String userName = principal.getName();
		User user = userRepository.getUserByUserName(userName);

//		Pageable object will have 2 things i.e. currentPage and contacts per page - 5 

		Pageable pageable = PageRequest.of(page, 3);

		Page<Contact> contacts = contactRepository.findContactsByUser(user.getId(), pageable);

		model.addAttribute("contacts", contacts);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", contacts.getTotalPages());

		return "normal/show_contacts";
	}

//	showing particular contact details 

	@RequestMapping("/{cId}/contact")
	public String showContactDetail(@PathVariable("cId") Integer cId, Model model, Principal principal) {

		Optional<Contact> contactOptional = contactRepository.findById(cId);

		Contact contact = contactOptional.get();

		String userName = principal.getName();
		User user = userRepository.getUserByUserName(userName);

		if (user.getId() == contact.getUser().getId()) {
			model.addAttribute("contact", contact);
			model.addAttribute("title", contact.getName());
		}

		return "normal/contact_detail";
	}

//	delete contact handler 
	@GetMapping("/delete/{cId}")
	public String deleteContact(@PathVariable("cId") Integer cId, Model model, Principal principal,
			HttpSession session) {

		Optional<Contact> contactOptional = contactRepository.findById(cId);

		Contact contact = contactOptional.get();

//		Check 

		String userName = principal.getName();
		User user = userRepository.getUserByUserName(userName);

		if (user.getId() == contact.getUser().getId()) {

//			Here we are unlinking contact with user because in mapping we have given CASCADETYPE.ALL otherwise contact will not be deleted from the database.
//			contact.setUser(null);
//
//			contactRepository.delete(contact);

			user.getContacts().remove(contact);

			userRepository.save(user);
		}

		session.setAttribute("message", new Message("Contact deleted successfully", "success"));

		return "redirect:/user/show-contacts/0";
	}

//	open update form handler 
	@PostMapping("/update-contact/{cId}")
	public String updateForm(@PathVariable("cId") Integer cId, Model model) {

		model.addAttribute("title", "Update Contact");

		Contact contact = contactRepository.findById(cId).get();

		model.addAttribute("contact", contact);

		return "normal/update_form";
	}

//	update contact handler 
	@RequestMapping(value = "/process-update", method = RequestMethod.POST)
	public String updateHandler(@ModelAttribute Contact contact, @RequestParam("profileImage") MultipartFile file,
			Model model, HttpSession session, Principal principal) {

		try {

//			old contact details 
			Contact oldContactDetails = contactRepository.findById(contact.getcId()).get();

//			image...
			if (!file.isEmpty()) {
//					file work 
//					rewrite 

//				delete old photo

				File deleteFile = new ClassPathResource("/static/images").getFile();

				File file1 = new File(deleteFile, oldContactDetails.getImage());

				file1.delete();

//				Path path = Paths.get(saveFile.getAbsolutePath() + File.separator + file.getOriginalFilename());

//				update new photo 

				File saveFile = new ClassPathResource("/static/images").getFile();

				Path path = Paths.get(saveFile.getAbsolutePath() + File.separator + file.getOriginalFilename());

				Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);

				contact.setImage(file.getOriginalFilename());

			} else {

				contact.setImage(oldContactDetails.getImage());
			}

			User user = userRepository.getUserByUserName(principal.getName());

			contact.setUser(user);

			contactRepository.save(contact);

			session.setAttribute("message", new Message("Your contact is updated...", "success"));

		} catch (Exception exception) {
			exception.printStackTrace();
		}

		System.out.println(contact.getName());
		return "redirect:/user/" + contact.getcId() + "/contact";
	}

//	your profile handler 
	@GetMapping("/profile")
	public String yourProfile(Model model) {

		model.addAttribute("title", "Profile Page");

		return "normal/profile";
	}

//	open settings handler 
	@GetMapping("/settings")
	public String openSettings() {
		return "normal/settings";
	}

//	change password handler 
	@PostMapping("/change-password")
	public String changePassword(@RequestParam("oldPassword") String oldPassword,
			@RequestParam("newPassword") String newPassword, Principal principal, HttpSession session) {

		System.out.println("OLD PASSWORD " + oldPassword);
		System.out.println("NEW PASSWORD " + newPassword);
		
		String userName = principal.getName();
		
		User currentUser = userRepository.getUserByUserName(userName);
		
		if(bCryptPasswordEncoder.matches(oldPassword, currentUser.getPassword())) {
//			change the password 
			
			currentUser.setPassword(bCryptPasswordEncoder.encode(newPassword));
			userRepository.save(currentUser);
			session.setAttribute("message", new Message("Your password is successfully changed.", "success"));
		}
		else {
//			error 
			session.setAttribute("message", new Message("Please enter correct old password.", "danger"));
			return "redirect:/user/settings";
		}
		
		return "redirect:/user/index";
	}
}
