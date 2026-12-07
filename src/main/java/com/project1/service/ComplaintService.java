package com.project1.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.project1.entity.Complaint;
import com.project1.repository.ComplaintRepository;

@Service
public class ComplaintService {
	
		
		private final ComplaintRepository cr;
		public ComplaintService(ComplaintRepository cr) {
		    this.cr = cr;
		}
		// Add complaint
		public Complaint addComplaint(Complaint complaint)
		{
		complaint.setId(null); 
		return cr.save(complaint);
	  }
		// Get all complaints
		public List<Complaint> getAllComplaints()
		{
			return cr.findAll();
		}
		// Get complaint by ID
		public Complaint getComplaintById(Integer id) {
		    return cr.findById(id)
		             .orElseThrow(() -> new RuntimeException("Complaint not found with id: " + id));
		}
		// Update complaint
		public Complaint updateComplaint(Integer id, Complaint newComplaint)
		{
			Complaint oldComplaint= getComplaintById(id);
			oldComplaint.setName(newComplaint.getName());
			oldComplaint.setEmail(newComplaint.getEmail());
			oldComplaint.setSubject(newComplaint.getSubject());
			return cr.save(oldComplaint);
		}
		 // Update complaint status
		public Complaint updateStatus(Integer id, String status)
		{
			Complaint complaint=getComplaintById(id);
			complaint.setStatus(status);
			return cr.save(complaint);
		}
		 // Delete complaint
		public void deleteComplaint(Integer id)
		{
			Complaint c=getComplaintById(id);
			cr.delete(c);
//			Optional <Complaint> complaint=cr.findById(id);
//			if(complaint.isPresent())
//			{
//				cr.delete(complaint.get());
//			}
//			else
//			{
//				throw new RuntimeException("Complaint not found");
//			}
		}	
	}