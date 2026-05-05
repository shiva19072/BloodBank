package com.demo.bloodbankmanagement.BBService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.bloodbankmanagement.RegisterAdmins.RegisterAdmin;
import com.demo.bloodbankmanagement.DTO.UsersDTO;
import com.demo.bloodbankmanagement.RegisterAdmins.RegisterAdminRepository;
import com.demo.bloodbankmanagement.RegisterGenUsers.RegisterGenUser;
import com.demo.bloodbankmanagement.RegisterGenUsers.RegisterGenUserRepository;
import com.demo.bloodbankmanagement.Users.Users;
import com.demo.bloodbankmanagement.Users.UsersRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BloodBankService {
	@Autowired
	private RegisterAdminRepository registeradminrepository;
	
	@Autowired
	private UsersRepository usersrepository;
	
	@Autowired
	private RegisterGenUserRepository registergenuserrepository;
	@Autowired
    private PasswordEncoder passwordEncoder;
	//USERS SERVICES
	
	
	public UsersDTO getGenusersProfile(Integer userid) {
		Users user = usersrepository.findById(userid)
	            .orElseThrow(() -> new NoSuchElementException("User not found"));
		Optional<RegisterGenUser> reggenopt=registergenuserrepository.findById(userid);
		
		UsersDTO dto=new UsersDTO();
		
		dto.setName(user.getName());
		dto.setUsername(user.getUsername());
		dto.setMail(user.getMail());
		dto.setPhonenumber(user.getPhonenumber());
		
		  reggenopt.ifPresent(reggenuser->{
		dto.setDateofbirth(reggenuser.getDateofbirth());
		dto.setGender(reggenuser.getGender());
		dto.setBloodgroup(reggenuser.getBloodgroup());
		dto.setGovernmentid(reggenuser.getGovernmentid());
		});
		
		
		return dto;
	}
	
	//admin con
	public List<Users> usersListAll() {
		return usersrepository.findAll();
	}
    //profile
	public Users getUsers(Integer userid) {
		return usersrepository.findById(userid).get();
	}
   //for main admin and genusers
	public Users saveUsers(Users users) {
		return usersrepository.save(users);
	}
    //admin con
	public void deleteUsers(Integer id) {
		usersrepository.deleteById(id);
	}
	
	
	//REGISTERGENUSER SERVICES
	
	//admin con
	public List<RegisterGenUser> genusersListAll() {
		// TODO Auto-generated method stub
		return registergenuserrepository.findAll();
	}
	//profile
	public RegisterGenUser getgenUsers(Integer userid) {
		// TODO Auto-generated method stub
		return registergenuserrepository.findById(userid).get();
	}
   
	//genusers post and update
	public void savegenUsers(RegisterGenUser genusers) {
		// TODO Auto-generated method stub
		 registergenuserrepository.save(genusers);
	}
	
    //admin con
	public void deletegenUsers(Integer id) {
		// TODO Auto-generated method stub
		registergenuserrepository.deleteById(id);
	}
	
	
	//ADMINREGISTER services crud
	public List<RegisterAdmin> adminListAll() {
		// TODO Auto-generated method stub
		return registeradminrepository.findAll();
	}

	public RegisterAdmin getAdmin(Integer userid) {
		// TODO Auto-generated method stub
		return registeradminrepository.findById(userid).get();
	}

	public void saveAdmin(RegisterAdmin adminregister) {
		// TODO Auto-generated method stub
		registeradminrepository.save(adminregister);
	}

	public void deleteAdmin(Integer id) {
		// TODO Auto-generated method stub
		registeradminrepository.deleteById(id);
	}
	
	
	
	 @Transactional
	    public String approveRequest(Integer requestId) {
	        // 1. Fetch the request
		    RegisterAdmin request = registeradminrepository.findById(requestId)
		    		                                       .orElseThrow(() -> new RuntimeException("Request not found"));
		    
		    if ("APPROVED".equals(request.getRequeststatus())) {
	            return "Request already approved";
	        }

	        // 2. Create the User (Parent) from the request info
	        Users newuser = new Users();
	        newuser.setName(request.getName());
	        newuser.setUsername(request.getUsername());
	        newuser.setPassword(request.getPassword());
	        newuser.setMail(request.getMail());
	        newuser.setPhonenumber(request.getPhonenumber());
	        newuser.setUsertype(request.getUsertype());
	        Users savedUser = usersrepository.save(newuser);

	        // 3. Update the Request (Child) with the new User ID
	        request.setRequeststatus("APPROVED");
	        request.setUser(savedUser);
	       
	        registeradminrepository.save(request);
			return "Admin approved and user created successfully!";
	    }
	 
	 
//	@Transactional
//	public void updateAdminAndSyncUser(Integer id, RegisterAdmin adminregister) {
//		// TODO Auto-generated method stub
//		RegisterAdmin existingRequest = adminregisterrepository.findById(id)
//				                        .orElseThrow(() -> new NoSuchElementException("Request not found"));
//
//        // 1. Encode the incoming raw password
//        String encodedPassword = passwordEncoder.encode(adminregister.getPassword());
//
//        // 2. Update the Request (Child)
//        existingRequest.setUsername(adminregister.getUsername());
//        existingRequest.setPassword(encodedPassword); // Store hashed version
//        existingRequest.setEmail(adminregister.getEmail());
//        existingRequest.setPhonenumber(adminregister.getPhonenumber());
//        existingRequest.setUsertype(adminregister.getUsertype());
//        
//        adminregisterrepository.save(existingRequest);
//
//        // 3. Sync with User (Parent)
//        if (existingRequest.getUser() != null) {
//            User linkedUser = existingRequest.getUser();
//            linkedUser.setUsername(updatedData.getUsername());
//            linkedUser.setPassword(encodedPassword); // Store hashed version
//            linkedUser.setEmail(updatedData.getEmail());
//            userRepository.save(linkedUser);
//	}
//	}
//	
	
	//saves admin reg form
//	@Transactional
//	public void saveAdmin(AdminDTO admindto) {
//		Users user=new Users();
//		
//		user.setUsername(admindto.getUsername());
//		user.setPassword(admindto.getPassword());
//		user.setMail(admindto.getMail());
//		user.setPhonenumber(admindto.getPhonenumber());
//		Users saveduser=usersrepository.save(user);
//		
//		AdminRegister admin = new AdminRegister();
//	    admin.setOrganisationid(admindto.getOrganisationid());
//	    admin.setOrganisationname(admindto.getOrganizationname());
//	    admin.setUser(saveduser); 
//	    adminregisterrepository.save(admin);
//	}
	
	
}
