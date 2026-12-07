package com.project1.controller;
import com.project1.entity.Complaint;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.project1.service.ComplaintService;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {
		
		private final ComplaintService service;
		
		public ComplaintController(ComplaintService service) {
		    this.service = service;
		}
		
		//Add complaint
		@PostMapping
		public Complaint addComplaint(@RequestBody Complaint complaint)
		{
			return service.addComplaint(complaint);
		}
		//View all complaints
		@GetMapping
		public List<Complaint> getAllComplaints() 
		{
	        return service.getAllComplaints();
	    }
		//View complaint by ID
		@GetMapping("/{id}")
		public Complaint getComplaintbyId(@PathVariable Integer id)
		{
			return service.getComplaintById(id);
		}
		//update complaint
		@PutMapping("/{id}")
		public Complaint updateComplaint(@PathVariable Integer id, @RequestBody Complaint complaint)
		{
			return service.updateComplaint(id, complaint);
		}
		// Update status
		@PatchMapping("/{id}/status")
		public Complaint updateStatus(@PathVariable Integer id, @RequestParam String status)
		{
			return service.updateStatus(id, status);
		}
		 // Delete complaint
	    @DeleteMapping("/{id}")
	    public String deleteComplaint(@PathVariable Integer id) {
	        service.deleteComplaint(id);
	        return "Complaint deleted successfully";
	    }
	}
