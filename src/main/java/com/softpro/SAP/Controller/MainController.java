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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.softpro.SAP.Dto.AlumniDto;
import com.softpro.SAP.Dto.enquireDto;
import com.softpro.SAP.Model.AdminInfo;
import com.softpro.SAP.Model.Alumnies;
import com.softpro.SAP.Model.EventManage;
import com.softpro.SAP.Model.enquire;
import com.softpro.SAP.Model.notification;
import com.softpro.SAP.Repo.AdminInfoRepository;
import com.softpro.SAP.Repo.AlumniRepository;
import com.softpro.SAP.Repo.EventManageRepository;
import com.softpro.SAP.Repo.enquireRepository;
import com.softpro.SAP.Repo.notificationRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class MainController {
	
	
	@Autowired
	enquireRepository enqRepo;
	
	@Autowired
	AlumniRepository AlumniRepo;
	
	@Autowired
	AdminInfoRepository adminInfoRepo;
	
	@Autowired
	notificationRepository notifiRepo;
	
	@Autowired
	EventManageRepository eventRepo;
	
	@GetMapping({"/", "/home"})
	public String ShowIndex(Model model, RedirectAttributes attributes) {
		List<notification> notificlist = notifiRepo.findAll();
		model.addAttribute("notificlist", notificlist);
		
		List<EventManage> eventlist = eventRepo.findAll();
		model.addAttribute("eventlist", eventlist);
		
		
		
		return "index";
	}
	
	@GetMapping("/aboutus")
	public String ShowAboutUs() {
		
		return "aboutus";
	}
	
	
	@GetMapping("/services")
	public String showServices() {
		
		return "services";
	}
	
	
	@GetMapping("/registration")
	public String ShowRegistration(Model model) {
		AlumniDto dto = new AlumniDto();
		model.addAttribute("dto", dto);
		
		return "registration";
	}
	
	@PostMapping("/registration")
	public String RegisterAlumni( @ModelAttribute AlumniDto dto, RedirectAttributes attributes) {
		
		try {
			
		
			
			Alumnies alumniobj = new Alumnies();
			
			// user is already exists message  start (with suggetion create method in repo only)
		if(AlumniRepo.existsByUserid(dto.getUserid()))
		{
				attributes.addFlashAttribute("msg", "user "+dto.getUserid()+" is already exists!");
				return "redirect:/registration";
			}
		// useris already exists end
			
			// set data into model
			alumniobj.setUserid(dto.getUserid());
			alumniobj.setPassword(dto.getPassword());
			alumniobj.setName(dto.getName());
			alumniobj.setContactno(dto.getContactno());
			alumniobj.setEmail(dto.getEmail());
			alumniobj.setGender(dto.getGender());
			alumniobj.setDob(dto.getDob());
			alumniobj.setAddress(dto.getAddress());
			alumniobj.setCollegename(dto.getCollegename());
			alumniobj.setCourse(dto.getCourse());
			alumniobj.setBranch(dto.getBranch());
			alumniobj.setYear(dto.getYear());
			  
			// softpro detail
			
			alumniobj.setBatchyear(dto.getBatchyear());
			alumniobj.setCertificateno(dto.getCertificateno());
			alumniobj.setTechnology(dto.getTechnology());
			alumniobj.setCertificategrade(dto.getCertificategrade());
			alumniobj.setTrainingtype(dto.getTrainingtype());
			
			alumniobj.setStatus("pending!");
			Date dt = new Date();
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			String regdate = df.format(dt);
			alumniobj.setRegdate(regdate);
			
			// profile pic upload start
			MultipartFile file = dto.getProfilefic();
			String storageFelename = UUID.randomUUID().toString()+"_"+file.getOriginalFilename();
			String uploadDir = "public/profile/";
			
			Path UploadPath = Paths.get(uploadDir);
			if(!Files.exists(UploadPath))
			{
				Files.createDirectories(UploadPath);
			
			}
			
			try(InputStream inputStream = file.getInputStream()){
				Files.copy(inputStream, Paths.get(uploadDir+storageFelename), StandardCopyOption.REPLACE_EXISTING);
				
				
				
			}
			
		
			alumniobj.setProfilefic(storageFelename);
			// profile pic upload end
			
			
			AlumniRepo.save(alumniobj);
			
			
			attributes.addFlashAttribute("msg", "Registration successfull");
			
			
			
			return "redirect:/registration";
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			
			
			return "redirect:/registration";
		}
	}
	
	// student login start 
	@GetMapping("/alumnilogin")
	public String ShowAlumniLogin() {
		
		return "alumnilogin";
	}
	
	
	@PostMapping("/alumnilogin") 	 	
	public String studentLogin(HttpServletRequest request, RedirectAttributes attributes, HttpSession session) {
		
		try {
			String userid = request.getParameter("userid");
			String password = request.getParameter("password");
			
			Alumnies alumnInfo = AlumniRepo.findByUserid(userid);
			if (alumnInfo.getPassword().equals(password)) {
				
				
				if(alumnInfo.getStatus().equals("Verified")) {
					
					session.setAttribute("alumniid", alumnInfo.getUserid());
					return "redirect:/alumni/dashboard";
				}
				
				else if(alumnInfo.getStatus().equals("pending!")) {
					
					attributes.addFlashAttribute("msg", "wait for admin aprovel");
					return "redirect:/alumnilogin";
					
				}
				
				else {
					attributes.addFlashAttribute("msg", "user disabled");
					return "redirect:/alumnilogin";
				}
				
				
				
			}
			else {
				
				attributes.addFlashAttribute("msg", "invalid student");
				return "redirect:/alumnilogin";
			}
			
			
		} catch (Exception e) {
			attributes.addFlashAttribute("msg", "Error : "+e.getMessage());
			return "redirect:/alumnilogin";
		}
	}
	
	
	
	// student login end
	// admin login start  
	@GetMapping("/adminlogin")
	public String ShowAdminLogin() {
		
		return "adminlogin";
	}
	
	@PostMapping("/adminlogin")
    public String AdminLogin(HttpServletRequest request, RedirectAttributes attributes, HttpSession session) {
		
	   try {
		   // admin login direct data match to database start
		   String userid = request.getParameter("userid");
		   String password = request.getParameter("password");
		   
		   AdminInfo adinfo = adminInfoRepo.findByUserid(userid);
		   if(adinfo.getPassword().equals(password)) {
			   
			   attributes.addFlashAttribute("msg", "valid user");
			   session.setAttribute("adminid", adinfo.getUserid());      // session expire then login method its login and create object==========
			   return "redirect:/admin/dashboard";
		   }
		   else {
			   attributes.addFlashAttribute("msg", "invalid user");
			   return "redirect:/adminlogin";
		   }
		   
		   
		   
		
	} 
	   catch (Exception e) {
		System.err.println("Error : "+e.getMessage());
		attributes.addFlashAttribute("msg", "user does not Exists!");
		return "redirect:/adminlogin";
	}
		
	}
	// admin login data matching end
	
	
	@GetMapping("/contact")
	public String ShowContactUs(Model model) {
		
		enquireDto edto = new enquireDto();
		model.addAttribute("edto", edto);
		
		return "contact";
	}
	
	@PostMapping("/contact")
	public String contactEnquire(@ModelAttribute enquire edto, RedirectAttributes attributes) {
		
		
		
		try {
			
			enquire enq = new enquire();
			
			enq.setFirstname(edto.getFirstname());
			enq.setLastname(edto.getLastname());
			enq.setUserid(edto.getUserid());
			enq.setContactno(edto.getContactno());
			enq.setEmail(edto.getEmail());

			enq.setEnqmessage(edto.getEnqmessage());
			
			Date edt = new Date();
			SimpleDateFormat edf = new SimpleDateFormat("dd/MM/YYYY");
			String enqdate = edf.format(edt);
			enq.setEnquiredate(enqdate);
			
		
			
			enqRepo.save(enq);
			attributes.addFlashAttribute("cmsg", "form submitted successfully");
						
			return "redirect:/contact";
		} catch (Exception e) {
			attributes.addFlashAttribute("cmsg", "Error : "+e.getMessage());
			
			return "redirect:/contact";
		}
	}
	
	
	

}
