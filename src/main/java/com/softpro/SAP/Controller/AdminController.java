package com.softpro.SAP.Controller;


import java.io.InputStream;
import java.lang.ProcessBuilder.Redirect;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
//import java.lang.classfile.Attributes;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import com.softpro.SAP.API.SendAutoEmail;
import com.softpro.SAP.Dto.AlumniDto;
import com.softpro.SAP.Dto.EventManageDto;
import com.softpro.SAP.Dto.JobDataDto;
import com.softpro.SAP.Dto.notificationDto;
import com.softpro.SAP.Model.AdminInfo;
import com.softpro.SAP.Model.Alumnies;
import com.softpro.SAP.Model.EventManage;
import com.softpro.SAP.Model.JobData;
import com.softpro.SAP.Model.Responses;
import com.softpro.SAP.Model.enquire;
import com.softpro.SAP.Model.notification;
import com.softpro.SAP.Repo.AdminInfoRepository;
import com.softpro.SAP.Repo.AlumniRepository;
import com.softpro.SAP.Repo.EventManageRepository;
import com.softpro.SAP.Repo.JobDataRepository;
import com.softpro.SAP.Repo.ResponseRepository;
import com.softpro.SAP.Repo.enquireRepository;
import com.softpro.SAP.Repo.notificationRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	AdminInfoRepository adRepo;
	
	@Autowired
	enquireRepository enqirRepo;
	
	@Autowired
	notificationRepository notiRepo;
	
	@Autowired
	AlumniRepository alumniRepo;
	
	@Autowired
	JobDataRepository jobRepo;
	
	@Autowired
	EventManageRepository EventRepo;
	
    @Autowired	
	ResponseRepository resRepo;
	
	

	@Autowired
	private SendAutoEmail autoEmail; // Email intigration 
	
	@GetMapping("/dashboard")
	public String AdminDashboard(Model model, HttpSession session, RedirectAttributes attributes) {
		
		//String userid = session.getAttribute("adminid").toString();
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			long ncount = notiRepo.count();
			long alumnicount = alumniRepo.count();
			long jobcount = jobRepo.count();
			long enquirycount = enqirRepo.count();
			long eventscount = EventRepo.count();
			model.addAttribute("alumnicount", alumnicount);
			model.addAttribute("jobcount", jobcount);
			model.addAttribute("enquirycount", enquirycount);
			model.addAttribute("ccount", 0);
			model.addAttribute("fcount", 0);
			model.addAttribute("ncount", ncount);
			model.addAttribute("eventscount", eventscount);
			
			return "admin/dashboard";
		
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
	}
	
	
	//Enquiry method
	
	@GetMapping("/enquiry")
	public String showEnquiry(Model model, HttpSession session, RedirectAttributes attributes) {
		
		//String userid = session.getAttribute("adminid").toString();
		
		 List<enquire> enqlist = enqirRepo.findAll();
		 model.addAttribute("enqlist", enqlist);
		 
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			return "admin/enquiry";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
		
		
	}
	
	// delete enquity method
	
	@GetMapping("/delete")
	public String DeleteData(@RequestParam("id") long id) {
		try {
			
			enquire data = enqirRepo.findById(id).get();
			enqirRepo.delete(data);
			System.err.println("Delete Operation Successful !!");
			
			return "redirect:/admin/enquiry";
			
		} catch (Exception e) {
			System.err.println("Error : "+e.getMessage());
			return "redirect:/admin/enquiry";
		}
	}
	
	// delete newuser method
	
	
	
	@GetMapping("/deletnewuser")
	public String deleteUser(@RequestParam("id") long id, RedirectAttributes attributes) {
	    try {
	        // Fetch the Alumnies record by ID
	        Alumnies userToDelete = alumniRepo.findById(id).orElse(null);

	        if (userToDelete != null) {
	            // Delete the user if found
	            alumniRepo.delete(userToDelete);
	            System.out.println("User with ID " + id + " deleted successfully.");
	            attributes.addFlashAttribute("msg", "User deleted successfully!");
	        } else {
	            // If the user is not found
	            attributes.addFlashAttribute("msg", "User not found!");
	        }
	        
	        // Redirect back to the new users list page
	        return "redirect:/admin/newusers";

	    } catch (Exception e) {
	        // Handle any errors
	        System.err.println("Error: " + e.getMessage());
	        attributes.addFlashAttribute("msg", "Error deleting user!");
	        return "redirect:/admin/newusers";
	    }
	}

	    
	    // delete verified alumni method===============================================
	    
	@GetMapping("/deletverifiewuser")
	public String deleteVerified(@RequestParam("id") long id, RedirectAttributes attributes) {
	    try {
	        // Fetch the Alumnies record by ID
	        Alumnies userToDelete = alumniRepo.findById(id).orElse(null);

	        if (userToDelete != null) {
	            // Delete the user if found
	            alumniRepo.delete(userToDelete);
	            System.out.println("User with ID " + id + " deleted successfully.");
	            attributes.addFlashAttribute("msg", "User deleted successfully!");
	        } else {
	            // If the user is not found
	            attributes.addFlashAttribute("msg", "User not found!");
	        }
	        
	        // Redirect back to the new users list page
	        return "redirect:/admin/verifiedalumni";

	    } catch (Exception e) {
	        // Handle any errors
	        System.err.println("Error: " + e.getMessage());
	        attributes.addFlashAttribute("msg", "Error deleting user!");
	        return "redirect:/admin/verifiedalumni";
	    }
	}
	
	
	// delete Desabled  alumni method===============================================
    
		@GetMapping("/deletdisabled")
		public String deleteDisabled(@RequestParam("id") long id, RedirectAttributes attributes) {
		    try {
		        // Fetch the Alumnies record by ID
		        Alumnies userToDelete = alumniRepo.findById(id).orElse(null);

		        if (userToDelete != null) {
		            // Delete the user if found
		            alumniRepo.delete(userToDelete);
		            System.out.println("User with ID " + id + " deleted successfully.");
		            attributes.addFlashAttribute("msg", "User deleted successfully!");
		        } else {
		            // If the user is not found
		            attributes.addFlashAttribute("msg", "User not found!");
		        }
		        
		        // Redirect back to the new users list page
		        return "redirect:/admin/disablealumni";

		    } catch (Exception e) {
		        // Handle any errors
		        System.err.println("Error: " + e.getMessage());
		        attributes.addFlashAttribute("msg", "Error deleting user!");
		        return "redirect:/admin/disablealumni";
		    }
		}
	
	
	@GetMapping("/logout")
	public String Logout(HttpSession session, RedirectAttributes attributes) {
		
		
		if (session.getAttribute("adminid")!=null) {
			
			session.invalidate();
			attributes.addFlashAttribute("msg", "Successfully logout");
			return "redirect:/adminlogin";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
	}
	
	// notifications mehtod 
	
	@GetMapping("/notifications")
	public String showNotification(Model model, HttpSession session, RedirectAttributes attributes) {
		
       
		
		notificationDto ndto = new notificationDto();
		model.addAttribute("ndto", ndto);
		
		List<notification> nlist = notiRepo.findAll();
		 model.addAttribute("nlist", nlist);
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			return "admin/notifications";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
		
		
	}
	
	@PostMapping("/notifications")
	public String getNotification(@ModelAttribute notificationDto ndto, RedirectAttributes attributes) {
		
		try {
			 notification notifi = new notification();
			 
			  notifi.setNotificationmsg(ndto.getNotificationmsg());
			  notiRepo.save(notifi);
			  
			  attributes.addFlashAttribute("msg", "notification added");
			  return "redirect:/admin/notifications";
			  
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			return "redirect:/admin/notifications";
		}
		
		
	}
	
	// Delete Notification method
	
	@GetMapping("/deleten")
	public String DeleteNotification(@RequestParam("id") int id) {
		try {
			
			 notification ndata = notiRepo.findById(id).get();
			notiRepo.delete(ndata);
			System.err.println("Delete Operation Successful !!");
			
			return "redirect:/admin/notifications";
			
		} catch (Exception e) {
			System.err.println("Error : "+e.getMessage());
			return "redirect:/admin/notifications";
		}
	}
	
	
	
	// new user 
	
	@GetMapping("/newusers")
	public String showNewuser(Model model, HttpSession session, RedirectAttributes attributes) {
		
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			List<Alumnies> alumnieList = alumniRepo.findAllByStatus("pending!");
			model.addAttribute("alumnieList", alumnieList);
			return "admin/newuser";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
	}
	
	
	// verifiedalumni page method
	
	
	@GetMapping("/verifiedalumni")
	public String showVerifiedalumni(Model model, HttpSession session, RedirectAttributes attributes) {
		
		//String userid = session.getAttribute("adminid").toString();
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			List<Alumnies> alumnieList = alumniRepo.findAllByStatus("Verified");
			model.addAttribute("alumnieList", alumnieList);
			
			return "admin/verifiedalumni";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
	}
	
	
	// disabled page method
	
	@GetMapping("/disablealumni")
	public String showDesibled(Model model, HttpSession session, RedirectAttributes attributes) {
		
		//String userid = session.getAttribute("adminid").toString();
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			List<Alumnies> alumnieList = alumniRepo.findAllByStatus("Disabled");
			model.addAttribute("alumnieList", alumnieList);
			
			return "admin/disablealumni";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
	}
	
	
	// alumni status
	
	@GetMapping("/alumnistatus")
	public String UpdateAlumniStatus(@RequestParam("userid") String userid, RedirectAttributes attributes) {
		
		try {
			
			Alumnies alumni = alumniRepo.findByUserid(userid);
			if(alumni.getStatus().equals("pending!")) {
				alumni.setStatus("Verified");
				alumniRepo.save(alumni);
				
				autoEmail.SendConfirmationEmail(alumni.getEmail(), alumni.getPassword(), alumni.getUserid(), alumni.getName()); //  email integration 
				
				return "redirect:/admin/newusers";
			}
			
			else if(alumni.getStatus().equals("Verified")) {
				
				alumni.setStatus("Disabled");
				alumniRepo.save(alumni);
				
				return "redirect:/admin/verifiedalumni";
				
			}
			
			else {
				
				alumni.setStatus("Verified");
				alumniRepo.save(alumni);
				return "redirect:/admin/disablealumni";
			}
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			
			return "redirect:/adminlogin";
			
		}
		
	}
	
	// method for add job
	
	@GetMapping("/addjob")
	public String showAddjob(Model model, HttpSession session, RedirectAttributes attributes) {
		
		
		//String userid = session.getAttribute("adminid").toString();
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			JobDataDto dto = new JobDataDto();
			model.addAttribute("dto", dto);
			
			return "admin/addjob";
		
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
	}
	
	@PostMapping("/addjob")
	public String AddJob(@ModelAttribute JobDataDto dto, RedirectAttributes attributes) {
		
		
		try {
			
			
			// file uploading
			MultipartFile filebanner = dto.getJobbanner();
			String storagefilename =UUID.randomUUID()+"_"+filebanner.getOriginalFilename();
			String uploadDir = "public/JobBanner/";
			Path uploadpath = Paths.get(uploadDir);
			
			if(!Files.exists(uploadpath)) {
				Files.createDirectories(uploadpath);
			}
			
			try(InputStream inputstream = filebanner.getInputStream()) {
				Files.copy(inputstream, Paths.get(uploadDir+storagefilename), StandardCopyOption.REPLACE_EXISTING);
				
			}
			
			// other data uploading from form
			JobData jobData = new JobData();
			
			jobData.setTitle(dto.getTitle());
			jobData.setCompanyname(dto.getCompanyname());
			jobData.setCompanyemail(dto.getCompanyemail());
			jobData.setLocation(dto.getLocation());
			
			jobData.setApplylink(dto.getApplylink());
			
			 Date dt = new Date();
			 SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			 String posteddate = df.format(dt);
			 jobData.setPosteddate(posteddate);
			 jobData.setLastdate(dto.getLastdate());
			 
			 jobData.setDescription(dto.getDescription());
			 jobData.setJobbanner(storagefilename);
			 
			 jobData.setStatus("Active");
			 
			 jobRepo.save(jobData);
			 attributes.addFlashAttribute("msg", "Data added successfully");
			
			return "redirect:/admin/addjob";
			
		} catch (Exception e) {
			
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			
			return "redirect:/admin/addjob";
		}
		
	}
	
	
	// method for  view and manage job................................

	
	@GetMapping("/managejob")
	public String showManagejob(Model model, HttpSession session, RedirectAttributes attributes) {
		
		//String userid = session.getAttribute("adminid").toString();
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			List<JobData> joblist = jobRepo.findAll();
			
			List<JobData> sortedJoblist = joblist.stream().sorted(Comparator.comparing(job -> job.getStatus().equals("Active") ? 0 : 1)).collect(Collectors.toList());
			model.addAttribute("joblist", sortedJoblist);
			
			
			return "admin/managejob";
		
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
	}
	
	// update job -----------------------------------------
	@GetMapping("/updatejob")
	public String ShowEditjob(HttpServletRequest request, Model model, HttpSession session, RedirectAttributes attributes)
	{
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			
			
			long id = Long.parseLong(request.getParameter("id"));
			JobData dataDto = jobRepo.getById(id);
			model.addAttribute("dataDto", dataDto);
			
			return "admin/updatejob";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expire");

			return "redirect:/adminlogin";
		}

	}
	
	@PostMapping("/updatejob")
	public String UpdateJobData(@RequestParam("id") long id, @ModelAttribute JobDataDto dto, RedirectAttributes attributes) {
		 
		try {
			
			JobData jobs = jobRepo.findById(id).get();
			jobs.setTitle(dto.getTitle());
			jobs.setCompanyemail(dto.getCompanyemail());
			jobs.setLocation(dto.getLocation());
			jobs.setApplylink(dto.getApplylink());
			jobs.setCompanyemail(dto.getCompanyemail());
			jobs.setPosteddate(dto.getPosteddate());
			jobs.setLastdate(dto.getLastdate());
			jobs.setDescription(dto.getDescription());
		
		    
		    
		    jobRepo.save(jobs);
		    
		    attributes.addFlashAttribute("msg", "Data added successfully");
		    System.err.println("Data updation successfully");
		    return "redirect:/admin/updatejob";
		}
		catch (Exception e) 
		{
			System.err.println("Error : "+e.getMessage());
			return "redirect:/admin/updatejob?id"+id;
		
		
	}
		
	}

	// update job end------------------------
	@GetMapping("/jobstatus")
	public String updateJobStatus(@RequestParam("jobid") long jobid, RedirectAttributes attributes) {
		
		try {
			
			JobData jobdata = jobRepo.findById(jobid).get();
			if(jobdata.getStatus().equals("Active")) {
				
				jobdata.setStatus("Over");
				jobRepo.save(jobdata);
				
			}
			return "redirect:/admin/managejob";
			
		} catch (Exception e) {
			System.err.println("Error : "+e.getMessage());
			
			return "redirect:/admin/managejob";
		}
		
	}
	
	// delete method of manage job===============================
	@GetMapping("/deletejob")
	public String DeletejobData(@RequestParam("id") long id) {
		try {
			
			JobData data = jobRepo.findById(id).get();
			jobRepo.delete(data);
			System.err.println("Delete Operation Successful !!");
			
			return "redirect:/admin/managejob";
			
		} catch (Exception e) {
			System.err.println("Error : "+e.getMessage());
			return "redirect:/admin/managejob";
		}
	}
	
	// edit job method ====================
	
	@GetMapping("/editdata")
	public String ShowEditDate(HttpServletRequest request, Model model, HttpSession session, RedirectAttributes attributes)
	{
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			long id = Long.parseLong(request.getParameter("id"));
			Alumnies dataDto = alumniRepo.getById(id);
			model.addAttribute("dataDto", dataDto);
			
			return "admin/editdata";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
	}
	
	@PostMapping("/editdata")
	public String UpdateData(@RequestParam("id") long id, @ModelAttribute AlumniDto dto, RedirectAttributes attributes)
	{
		
		
		try {
			
			Alumnies alumni = alumniRepo.findById(id).get();
			alumni.setName(dto.getName());
			alumni.setUserid(dto.getUserid());
			alumni.setPassword(dto.getPassword());
			//alumni.setGender(dto.getGender());
			alumni.setDob(dto.getDob());
			alumni.setContactno(dto.getContactno());
			alumni.setEmail(dto.getEmail());
			alumni.setAddress(dto.getAddress());
			alumni.setCollegename(dto.getCollegename());
			alumni.setCourse(dto.getCourse());
			alumni.setBranch(dto.getBranch());
			
			 alumni.setYear(dto.getYear()); alumni.setBatchyear(dto.getBatchyear());
			 alumni.setTechnology(dto.getTechnology());
			  alumni.setCertificateno(dto.getCertificateno());
			  alumni.setCertificategrade(dto.getCertificategrade());
			  alumni.setTrainingtype(dto.getTrainingtype());
			 
			alumniRepo.save(alumni);
			attributes.addFlashAttribute("msg", "Data updated successfully");
			System.err.println("data update successfully");
			return "redirect:/admin/dashboard";
			
		}
		catch (Exception e) 
		{
			System.err.println("Error : "+e.getMessage());
			return "redirect:/admin/editdata?id"+id;
		
		
	}
		
		
		
	}
		
	
	// event Managemant ==================================================
	
	@GetMapping("/createevent")
	public String createEvent(Model model, HttpSession session, RedirectAttributes attributes) {
		
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
          try {
				
				EventManageDto dto = new EventManageDto();
				model.addAttribute("dto", dto);
				
				attributes.addFlashAttribute("msg", "Data Added Successfully");
				
				return "admin/createevent";
			} catch (Exception e) {
				 attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
				 
				 return "admin/createevent";
			}
			
			
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
		
		
	}
	
	@PostMapping("/createevent")
	public String showEvent(@ModelAttribute EventManageDto dto, RedirectAttributes attributes) {
		
		try {
			
			MultipartFile filebanners = dto.getEventbanner();
			String storagefilename =UUID.randomUUID()+"_"+filebanners.getOriginalFilename();
			String uploadDir = "public/Ebanner/";
			Path uploadpath = Paths.get(uploadDir);
			
			if(!Files.exists(uploadpath)) {
				
				Files.createDirectories(uploadpath);
				
			}
			
			try(InputStream inputstream = filebanners.getInputStream()) {
				Files.copy(inputstream, Paths.get(uploadDir+storagefilename), StandardCopyOption.REPLACE_EXISTING);
				
			}
			
			EventManage emanage = new EventManage();
			
			emanage.setEventname(dto.getEventname());
			emanage.setEventdescription(dto.getEventdescription());
			emanage.setEventtype(dto.getEventtype());
			emanage.setEventhost(dto.getEventhost());
			emanage.setLocation(dto.getLocation());
			emanage.setEventbanner(storagefilename);
			emanage.setDatetime(dto.getDatetime());
			emanage.setEventstatus("Active");
			
			EventRepo.save(emanage);
			attributes.addFlashAttribute("msg", "data submition successfully");
			
		
			return "redirect:/admin/createevent";
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			return "redirect:/admin/createevent";
		}
		
		
	}
	
	
	@GetMapping("/manageevent")
	public String manageEvent(Model model, HttpSession session, RedirectAttributes attributes) {
		
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			List<EventManage> elist = EventRepo.findAll();
			List<EventManage> sortedJoblist = elist.stream().sorted(Comparator.comparing(job -> job.getEventstatus().equals("Active") ? 0 : 1)).collect(Collectors.toList());
			
			model.addAttribute("elist", sortedJoblist);
			
			
			
			return "admin/manageevent";
			
			
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
		
		
	}
	
	// event status method ===========================
	
	@GetMapping("/eventstatus")
	public String updateEventStatus(@RequestParam("eventid") long eventid, RedirectAttributes attributes) {
		
		try {
			
			EventManage eventdata = EventRepo.findById(eventid).get();
			if(eventdata.getEventstatus().equals("Active")) {
				
				eventdata.setEventstatus("Over");
				EventRepo.save(eventdata);
				
			}
			return "redirect:/admin/manageevent";
			
		} catch (Exception e) {
			System.err.println("Error : "+e.getMessage());
			
			return "redirect:/admin/manageevent";
		}
		
	}
	
	// delete events ========
	@GetMapping("/deletevent") 
	public String deleteEvent(@RequestParam("id") long id, RedirectAttributes attributes) {
	    try {
	        // Fetch the Alumnies record by ID
	        EventManage userToDelete = EventRepo.findById(id).orElse(null);

	        if (userToDelete != null) {
	            // Delete the user if found
	            EventRepo.delete(userToDelete);
	            System.out.println("User with ID " + id + " deleted successfully.");
	            attributes.addFlashAttribute("msg", "User deleted successfully!");
	        } else {
	            // If the user is not found
	            attributes.addFlashAttribute("msg", "User not found!");
	        }
	        
	        // Redirect back to the new users list page
	        return "redirect:/admin/manageevent";

	    } catch (Exception e) {
	        // Handle any errors
	        System.err.println("Error: " + e.getMessage());
	        attributes.addFlashAttribute("msg", "Error deleting user!");
	        return "redirect:/admin/manageevent";
	    }
	}
	
	
	// ================================
	
	@GetMapping("/updatedata")
	public String showUpdateData() {
		
		
		return "admin/updatedata";
	}
	
	
	
	@GetMapping("/feedback")
	public String showFeedbacek(Model model, HttpSession session, RedirectAttributes attributes) {
		
       
		
		notificationDto ndto = new notificationDto();
		model.addAttribute("ndto", ndto);
		
		List<notification> nlist = notiRepo.findAll();
		 model.addAttribute("nlist", nlist);
		
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			
			List<Responses> reslist = resRepo.findAllByResponsetype("feedback");
			model.addAttribute("reslist", reslist);
			
			
			return "admin/feedback";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired! ");
			
			return "redirect:/adminlogin";
		}
		
		
	}
	
	// complaints page getmaping
	
	@GetMapping("/complaint")
	public String showComplaint(Model model, HttpSession session, RedirectAttributes attributes) {
		
		//String userid = session.getAttribute("adminid").toString();
		
		
		 
		if (session.getAttribute("adminid")!=null) {
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			 
			
			
				
				List<Responses> reslist = resRepo.findAllByResponsetype("Complaints");
				model.addAttribute("reslist", reslist);
				
			
			
			return "admin/complaint";
			
		}
		else {
			attributes.addFlashAttribute("msg", "Session Expired ");
			
			return "redirect:/adminlogin";
		}
		
		
	}
	
	@GetMapping("/responstype")
	public String updateResponsetype(@RequestParam("responsetype") String responsetype, RedirectAttributes attributes) {
		
		try {
			
			Responses respons = resRepo.findByResponsetype(responsetype);
			
			if(respons.getResponsetype().equals("feedback")) {
				respons.setResponsetype("complaints");
				resRepo.save(respons);
				
				
				return "redirect:/admin/complaint";
				
			}
			
			else {
				respons.setResponsetype("feedback");
				
				return "redirect:/admin/feedback";
			}
			
		
			
			
		} catch (Exception e) {
			System.err.println("Error : "+e.getMessage());
			
			return "redirect:/adminlogin";
		}
		
		
		
	}
	
	// delete mehtod of feedback in admin 
	
	@GetMapping("/deletefeedback") 
	public String deleteFeedback(@RequestParam("id") long id, RedirectAttributes attributes) {
	    try {
	        // Fetch the Alumnies record by ID
	        Responses userToDelete = resRepo.findById(id).orElse(null);

	        if (userToDelete != null) {
	            // Delete the user if found
	            resRepo.delete(userToDelete);
	            System.out.println("User with ID " + id + " deleted successfully.");
	            attributes.addFlashAttribute("msg", "User deleted successfully!");
	        } else {
	            // If the user is not found
	            attributes.addFlashAttribute("msg", "User not found!");
	        }
	        
	        // Redirect back to the new users list page
	        return "redirect:/admin/feedback";

	    } catch (Exception e) {
	        // Handle any errors
	        System.err.println("Error: " + e.getMessage());
	        attributes.addFlashAttribute("msg", "Error deleting user!");
	        return "redirect:/admin/feedback";
	    }
	}
	
	
	
	@GetMapping("/deletecomplaints")
	  public String deleteComplaints(@RequestParam("id") long id, RedirectAttributes attributes) {
	    try {
	        // Fetch the Alumnies record by ID
	        Responses userToDelete = resRepo.findById(id).orElse(null);

	        if (userToDelete != null) {
	            // Delete the user if found
	            resRepo.delete(userToDelete);
	            System.out.println("User with ID " + id + " deleted successfully.");
	            attributes.addFlashAttribute("msg", "User deleted successfully!");
	        } else {
	            // If the user is not found
	            attributes.addFlashAttribute("msg", "User not found!");
	        }
	        
	        // Redirect back to the new users list page
	        return "redirect:/admin/complaint";

	    } catch (Exception e) {
	        // Handle any errors
	        System.err.println("Error: " + e.getMessage());
	        attributes.addFlashAttribute("msg", "Error deleting user!");
	        return "redirect:/admin/complaint";
	    }
	}
	
	
	// Update Admin Password
	@GetMapping("/changepassword")
	public String showUpdatepass(HttpSession session, RedirectAttributes attributes, Model model) {
		
		if (session.getAttribute("adminid") != null) {

			// user information get to alumni login 
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			long ncount = notiRepo.count();
			model.addAttribute("ncount", ncount);

			
			

			return "admin/changepassword";
		}

		else {

			attributes.addFlashAttribute("msg", "Session Expired ");

			return "redirect:/adminlogin";
		}
		
		
		
	}
	
	@PostMapping("/changepassword")
	public String updatePassword(HttpSession session, RedirectAttributes attributes, HttpServletRequest request) {
		
		try {
			
			String oldpass = request.getParameter("oldpass");
			String newpass =  request.getParameter("newpass");
			String confirmpass = request.getParameter("confirmpass");
			
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			
			if(newpass.equals(confirmpass))
			{
				if(admininfo.getPassword().equals(oldpass)) {
					
					admininfo.setPassword(confirmpass);
					adRepo.save(admininfo);
					session.invalidate();
					
					attributes.addFlashAttribute("msg", "password change successfully");
					
					return "redirect:/adminlogin";
					
					}
				else {
					
					attributes.addFlashAttribute("msg", "invalid old password");
					
					return "redirect:/admin/changepassord";
				}
			}
			else {
				attributes.addFlashAttribute("msg", "new password and confirm password does not match");
				return "redirect:/admin/changepassword";
				
			}
			
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			
			return "redirect:/admin/changepassword";
			 
		}
		
		
	}
	
	
	// update Admin password end
	
	
	// update profile ======================================</>=====
	
	@GetMapping("/profile")
	public String showUpdateProfile(HttpSession session, RedirectAttributes attributes, Model model) {
		
		
		if(session.getAttribute("adminid")!=null) {
			
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			model.addAttribute("admininfo", admininfo);
			
			return "admin/profile";
		}
		else {
			
			attributes.addFlashAttribute("msg", "session expired !");
			
			return "redirect:/adminlogin";
		}
		
		
	}
	
	@PostMapping("/updateprofile")
	public String updateProfile(@RequestParam("file") MultipartFile file, RedirectAttributes attributes, HttpSession session) {
		
		try {
			
			AdminInfo admininfo = adRepo.findByUserid(session.getAttribute("adminid").toString());
			
			String storagefilename = UUID.randomUUID()+"_"+file.getOriginalFilename();
			String uploadDir = "public/profile/";
			/* Path uploadPath = Paths.get(uploadDir); */
			
			String oldFileName = admininfo.getProfilepic();
			if(oldFileName != null  &&  oldFileName.isEmpty()) {
				
				Path oldFilepath = Paths.get(uploadDir+oldFileName);
				
				if(Files.exists(oldFilepath)) {
					
					Files.delete(oldFilepath);
				}
			}
			
		       try(InputStream inputStreem = file.getInputStream()){
		    	   
		    	   Files.copy(inputStreem, Paths.get(uploadDir+storagefilename), StandardCopyOption.REPLACE_EXISTING);
		    	   
		       }
		       
		       admininfo.setProfilepic(storagefilename);
		       adRepo.save(admininfo);
		       
		       return "redirect:/admin/profile";
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			
			return "redirect:/admin/profile";
		}
		
		
	}
	
	
}




