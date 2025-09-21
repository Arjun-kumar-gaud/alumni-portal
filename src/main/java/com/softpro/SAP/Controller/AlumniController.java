package com.softpro.SAP.Controller;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import javax.naming.directory.AttributeInUseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import com.softpro.SAP.Dto.AlumniDto;
import com.softpro.SAP.Dto.EventManageDto;

import com.softpro.SAP.Model.AdminInfo;
import com.softpro.SAP.Model.Alumnies;
import com.softpro.SAP.Model.EventManage;
import com.softpro.SAP.Model.JobData;
import com.softpro.SAP.Model.Responses;
import com.softpro.SAP.Model.notification;
import com.softpro.SAP.Repo.AlumniRepository;
import com.softpro.SAP.Repo.EventManageRepository;
import com.softpro.SAP.Repo.JobDataRepository;
import com.softpro.SAP.Repo.ResponseRepository;
import com.softpro.SAP.Repo.notificationRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/alumni")
public class AlumniController {

	@Autowired
	AlumniRepository alumniRepo;
	
	@Autowired
	EventManageRepository eventRepo;

	@Autowired
	notificationRepository notifiRepo;
	
	@Autowired
	JobDataRepository jobRepo;
	
	@Autowired
	ResponseRepository resRepo;


	@GetMapping("/dashboard")
	public String showDashboard(Model model, HttpSession session, RedirectAttributes attributes) {

		if (session.getAttribute("alumniid") != null) {

			// user information get to alumni login
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			model.addAttribute("alumni", alumni);
			
			List<JobData> joblist = jobRepo.findAll();
			model.addAttribute("joblist", joblist);	

			long ncount = notifiRepo.count();
			model.addAttribute("ncount", ncount);

			List<notification> notificlist = notifiRepo.findAll();
			model.addAttribute("notificlist", notificlist);

			return "alumni/dashboard";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expire");

			return "redirect:/alumnilogin";
		}

	}

	@GetMapping("/updatAlumniInfo")
	public String showupdatAlumniInfo(HttpServletRequest request, Model model, HttpSession session, RedirectAttributes attributes) {

		if (session.getAttribute("alumniid") != null) {

			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			model.addAttribute("alumni", alumni);
			
			
			long ncount = notifiRepo.count();
			model.addAttribute("ncount", ncount);

			long id = Long.parseLong(request.getParameter("id"));
			Alumnies dataDto = alumniRepo.getById(id);
			model.addAttribute("dataDto", dataDto);
			
			return "alumni/updatAlumniInfo";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expire");

			return "redirect:/alumnilogin";
		}

	}
	
	@PostMapping("/updatAlumniInfo")
	public String UpdateData(@RequestParam("id") long id, @ModelAttribute AlumniDto dto, RedirectAttributes attributes) {
		 
		try {
			
			Alumnies alumni = alumniRepo.findById(id).get();
		    alumni.setName(dto.getName());
		    alumni.setDob(dto.getDob());
		    alumni.setBranch(dto.getBranch());
		    alumni.setContactno(dto.getContactno());
		    alumni.setYear(dto.getYear());
		    alumni.setCollegename(dto.getCollegename());
		    alumni.setCourse(dto.getCourse());
		    
		    alumniRepo.save(alumni);
		    
		    attributes.addFlashAttribute("msg", "Data added successfully");
		    System.err.println("Data updation successfully");
		    return "redirect:/alumni/dashboard";
		} catch (Exception e) {
			System.err.println("Error : "+e.getMessage());
			
			return "redirect:/alumni/updatAlumniInfo?id="+id;
			
		}
		
		
	}

	@GetMapping("/viewprofile")
	public String showViewProfile(Model model, HttpSession session, RedirectAttributes attributes) {

		if (session.getAttribute("alumniid") != null) {

			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			model.addAttribute("alumni", alumni);
			long ncount = notifiRepo.count();
			model.addAttribute("ncount", ncount);

			return "alumni/viewprofile";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expire");

			return "redirect:/alumnilogin";
		}

	}

	@GetMapping("/logouts")
	public String Logout(HttpSession session, RedirectAttributes attributes) {

		if (session.getAttribute("alumniid") != null) {

			session.invalidate();
			attributes.addFlashAttribute("msg", "Successfully logout");
			return "redirect:/alumnilogin";

		} else {
			attributes.addFlashAttribute("msg", "Session Expired ");

			return "redirect:/alumnilogin";
		}
	}

	// Give Response method

	@GetMapping("/giveresponse")
	public String showResponse(HttpSession session, Model model, RedirectAttributes attributes) {
		if (session.getAttribute("alumniid") != null) {
			// user information get to alumni login
			
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			model.addAttribute("alumni", alumni);
			
			long ncount = notifiRepo.count();
			model.addAttribute("ncount", ncount);
			
		
			
			
			

			return "alumni/giveresponse";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expired ");

			return "redirect:/alumnilogin";
		}

	}
	
	@PostMapping("/giveresponse")
	public String giveResponse(HttpSession session, RedirectAttributes attributes, HttpServletRequest request) {
		
		
		try {
			
			// data requested form the html form
			String respnsetype = request.getParameter("responsetype");
			String message = request.getParameter("message");
			
			// 
			
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			
			Responses response = new Responses();
			response.setName(alumni.getName());
			response.setUserid(alumni.getUserid());
			response.setGender(alumni.getGender());
			response.setContactno(alumni.getContactno());
			response.setBatchyear(alumni.getBatchyear());
			response.setTechnology(alumni.getTechnology());
			response.setCollegename(alumni.getCollegename());
			response.setResponsetype(respnsetype);
			response.setMessage(message);
			
			Date date = new Date();
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			String resdate = df.format(date);
			response.setResdate(resdate);
			
			resRepo.save(response);
			
			attributes.addFlashAttribute("msg", "form successfully submitted");
			
			return "redirect:/alumni/giveresponse";
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			
			return "redirect:/alumni/giveresponse";
		}
	}
	

	

	@GetMapping("/jobboard")
	public String showJobBoard(HttpSession session, Model model, RedirectAttributes attributes) {

		if (session.getAttribute("alumniid") != null) {
			// user information get to alumni login 
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			model.addAttribute("alumni", alumni);
			
			List<JobData> joblist = jobRepo.findAll();
			model.addAttribute("joblist", joblist);	
			
			long ncount = notifiRepo.count();
			model.addAttribute("ncount", ncount);

			return "alumni/jobboard";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expired ");

			return "redirect:/alumnilogin";
		}
	}

	// method of events status 
	
	@GetMapping("/eventstatus")
	public String eventStatus(@RequestParam("eventstatus") String eventstatus, RedirectAttributes attributes) {
		
		try {
			
			EventManage events = eventRepo.findByEventstatus(eventstatus);
			
			if(events.getEventstatus().equals("active")) {
				events.setEventstatus("Over");
				eventRepo.save(events);
				
				
				
				
			}
			return "redirect:/alumni/events";
			
			
		
			
			
		} catch (Exception e) {
			System.err.println("Error : "+e.getMessage());
			
			return "redirect:/alumnilogin";
		}
		
		
		
	}
	
	
	@GetMapping("/events")
	public String showEvent(HttpSession session, Model model, RedirectAttributes attributes) {

		if (session.getAttribute("alumniid") != null) {

			// user information get to alumni login 
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			model.addAttribute("alumni", alumni);
			
			long ncount = notifiRepo.count();
			model.addAttribute("ncount", ncount);
			
			/*
			 * 
			 * List<Responses> reslist = resRepo.findAllByResponsetype("Complaints");
				model.addAttribute("reslist", reslist);
				
			 */

			List<EventManage> eventlist = eventRepo.findAllByEventstatus("Active");
			model.addAttribute("eventlist", eventlist);

			return "alumni/events";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expired ");

			return "redirect:/alumnilogin";
		}
	}
	
	@GetMapping("/updatepass")
	public String showUpdatepass(HttpSession session, RedirectAttributes attributes, Model model) {
		
		if (session.getAttribute("alumniid") != null) {

			// user information get to alumni login 
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			model.addAttribute("alumni", alumni);
			
			long ncount = notifiRepo.count();
			model.addAttribute("ncount", ncount);

			
			

			return "alumni/updatepass";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expired ");

			return "redirect:/alumnilogin";
		}
		
		
		
	}
	
	@PostMapping("/updatepass")
	public String updatePassword(HttpSession session, RedirectAttributes attributes, HttpServletRequest request) {
		
		try {
			
			String oldpass = request.getParameter("oldpass");
			String newpass =  request.getParameter("newpass");
			String confirmpass = request.getParameter("confirmpass");
			
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			
			if(newpass.equals(confirmpass))
			{
				if(alumni.getPassword().equals(oldpass)) {
					
					alumni.setPassword(confirmpass);
					alumniRepo.save(alumni);
					session.invalidate();
					
					attributes.addFlashAttribute("msg", "password change successfully");
					
					return "redirect:/alumnilogin";
					
					}
				else {
					
					attributes.addFlashAttribute("msg", "invalid old password");
					
					return "redirect:/alumni/updatepass";
				}
			}
			else {
				attributes.addFlashAttribute("msg", "new password and confirm password does not match");
				return "redirect:/alumni/updatepass";
				
			}
			
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			
			return "redirect:/alumni/updatepass";
			 
		}
		
		
	}
	
	
	// update profile alumni =================
	
	@GetMapping("/myprofile")
	public String showUpdateMyProfile(HttpSession session, RedirectAttributes attributes, Model model) {
		
		
		if(session.getAttribute("alumniid")!=null) {
			
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			model.addAttribute("alumni", alumni);
			
			long ncount = notifiRepo.count();
			model.addAttribute("ncount", ncount);
			
			return "alumni/myprofile";
		}
		else {
			
			attributes.addFlashAttribute("msg", "session expired !");
			
			return "redirect:/alumnilogin";
		}
		
		
	}
	
	@PostMapping("/updateprofile")
	public String updateMyProfile(@RequestParam("file") MultipartFile file, RedirectAttributes attributes, HttpSession session) {
		
		try {
			
			Alumnies alumni = alumniRepo.findByUserid(session.getAttribute("alumniid").toString());
			
			String storagefilename = UUID.randomUUID()+"_"+file.getOriginalFilename();
			String uploadDir = "public/profile/";
			/* Path uploadPath = Paths.get(uploadDir); */
			
			String oldFileName = alumni.getProfilefic();
			if(oldFileName != null  &&  oldFileName.isEmpty()) {
				
				Path oldFilepath = Paths.get(uploadDir+oldFileName);
				
				if(Files.exists(oldFilepath)) {
					
					Files.delete(oldFilepath);
				}
			}
			
		       try(InputStream inputStreem = file.getInputStream()){
		    	   
		    	   Files.copy(inputStreem, Paths.get(uploadDir+storagefilename), StandardCopyOption.REPLACE_EXISTING);
		    	   
		       }
		       
		       alumni.setProfilefic(storagefilename);
		       alumniRepo.save(alumni);
		       
		       return "redirect:/alumni/myprofile";
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			
			return "redirect:/alumni/myprofile";
		}
		
		
	}
	
	
	
	
	
	

}




















