package com.demo.bloodbankmanagement.BBController;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.bloodbankmanagement.RegisterAdmins.RegisterAdmin;
import com.demo.bloodbankmanagement.RegisterGenUsers.RegisterGenUser;
import com.demo.bloodbankmanagement.SecureLogin.CustomUserPrincipal;
import com.demo.bloodbankmanagement.BBService.BloodBankService;
import com.demo.bloodbankmanagement.DTO.UsersDTO;
import com.demo.bloodbankmanagement.Users.Users;

import jakarta.transaction.Transactional;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/bloodbank")
public class BloodBankController {

	@Autowired
	private BloodBankService bloodbankservice;
	
	@Autowired
    private PasswordEncoder passwordEncoder;
	
	 
	//Users RETRIEVE ALL admin control
			@GetMapping("/usersdata")
			public List<Users> listUsers(){
				return bloodbankservice.usersListAll();
			}
			
	//Users RETRIEVE BY ID admin con
			@GetMapping("/usersdata/{id}")
			public ResponseEntity<Users> getUsers(@PathVariable("id") Integer id){
				try {
					Users users = bloodbankservice.getUsers(id);
					return new ResponseEntity<Users>(users, HttpStatus.OK);
				    }
				catch(NoSuchElementException e){
					return new ResponseEntity<Users>(HttpStatus.NOT_FOUND);
			                                   }
			}
			
			//Users RETRIEVE BY ID profile
			@GetMapping("/usersprofile")
			public ResponseEntity<UsersDTO> getGenUsersProfile(@AuthenticationPrincipal CustomUserPrincipal currentUser){
				try {
					Integer loginuser=currentUser.getCUserId();
					UsersDTO profile = bloodbankservice.getGenusersProfile(loginuser);
					return ResponseEntity.ok(profile);
				    }
				catch(NoSuchElementException e){
					return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			                                   }
			}
			
	// Users CREATE noo
			@PostMapping("/usersregister")
			public void addUsers(@RequestBody Users users) {
				String encodedPassword = passwordEncoder.encode(users.getPassword());
		        users.setPassword(encodedPassword);

				bloodbankservice.saveUsers(users);
			}
			
			
	// Users UPDATE
			@PutMapping("/usersupdate")
			public ResponseEntity<?> updateUsers(@AuthenticationPrincipal CustomUserPrincipal currentUser,@RequestBody Users users){
				
				try{
					Integer loggedInUserId=currentUser.getCUserId();
					Users existuser = bloodbankservice.getUsers(loggedInUserId);
					users.setUserid(loggedInUserId);
					String encodedPassword = passwordEncoder.encode(users.getPassword());
			        users.setPassword(encodedPassword);
					
					bloodbankservice.saveUsers(users);
					
					return new ResponseEntity<>(HttpStatus.OK);
				}
				catch (NoSuchElementException e){
					return new ResponseEntity<>(HttpStatus.NOT_FOUND);
				}
			}
	//Users Delete admin req
			@DeleteMapping("/usersdelete/{id}")
			public void deleteUsers(@PathVariable("id") Integer id) {
				bloodbankservice.deleteUsers(id);
			}
			
			
			//Admin RETRIEVE ALL admin
			@GetMapping("/admindata")
			public List<RegisterAdmin> listAdmin(){
				return bloodbankservice.adminListAll();
			}
			
	        //Admin RETRIEVE BY ID profile
			@GetMapping("/admindata/{id}")
			public ResponseEntity<RegisterAdmin> getAdmin(@PathVariable("id") Integer id){
				try {
					RegisterAdmin registeradmin = bloodbankservice.getAdmin(id);
					return new ResponseEntity<RegisterAdmin>(registeradmin, HttpStatus.OK);
				    }
				catch(NoSuchElementException e){
					return new ResponseEntity<RegisterAdmin>(HttpStatus.NOT_FOUND);
			                                   }
			}
			
			//admin post make a req
			@PostMapping("/adminregister")
			public void addAdmin(@RequestBody RegisterAdmin registeradmin) {
		        String encodedPassword = passwordEncoder.encode(registeradmin.getPassword());
		        registeradmin.setPassword(encodedPassword);

				bloodbankservice.saveAdmin(registeradmin);
			}
			
			//admin update
			@PutMapping("/adminupdate/{id}")
			public ResponseEntity<?> updateAdmin(@RequestBody RegisterAdmin registeradmin,@PathVariable("id") Integer id){
				
				try{
					RegisterAdmin existuser = bloodbankservice.getAdmin(id);
//			        adminregister.setRequestid(id);
//					bloodbankservice.saveAdmin(adminregister);
//					bloodbankservice.updateAdminAndSyncUser(id, registeradmin);
					
					return new ResponseEntity<>(HttpStatus.OK);
				}
				catch (NoSuchElementException e){
					return new ResponseEntity<>(HttpStatus.NOT_FOUND);
				}
			}
			//admin Delete admin
			@DeleteMapping("/admindelete/{id}")
			public void deleteAdmin(@PathVariable("id") Integer id) {
				bloodbankservice.deleteAdmin(id);
			}
			
			
			//Main Admin approves a request
		    @PostMapping("/mainadmin/approveAdmin/{id}")
		    public ResponseEntity<String> approveAdmin(@PathVariable Integer id) {
		    	String message = bloodbankservice.approveRequest(id);
				return ResponseEntity.ok(message);
		    }
		    
		    
		  
			
//GenUsers 
		    //RETRIEVE ALL admin
			@GetMapping("/genusersdata")
			public List<RegisterGenUser> listGenUsers(){
				return bloodbankservice.genusersListAll();
			}
			
			//RETRIEVE BY ID profile
			@GetMapping("/genusersdata/{id}")
			public ResponseEntity<RegisterGenUser> getGenUsers(@PathVariable("id") Integer id){
				try {
					RegisterGenUser genusers = bloodbankservice.getgenUsers(id);
					return new ResponseEntity<RegisterGenUser>(genusers, HttpStatus.OK);
				    }
				catch(NoSuchElementException e){
					return new ResponseEntity<RegisterGenUser>(HttpStatus.NOT_FOUND);
			                                   }
			}
			
			// CREATE - UsersDTO adding data to Users and RegisterGenUser entities  
			@Transactional
			@PostMapping("/genusersregister")
			public ResponseEntity<UsersDTO> addGenUsers(@RequestBody UsersDTO usersdto) {
				String encodedPassword = passwordEncoder.encode(usersdto.getPassword());
		        usersdto.setPassword(encodedPassword);
		        
		        Users newuser = new Users();
		        newuser.setName(usersdto.getName());
		        newuser.setUsername(usersdto.getUsername());
		        newuser.setPassword(usersdto.getPassword());
		        newuser.setMail(usersdto.getMail());
		        newuser.setPhonenumber(usersdto.getPhonenumber());
		        newuser.setUsertype("general");
		        Users saveduser=bloodbankservice.saveUsers(newuser);
		        
		        RegisterGenUser genuser=new RegisterGenUser();
		        genuser.setDateofbirth(usersdto.getDateofbirth());
		        genuser.setGender(usersdto.getGender());
		        genuser.setBloodgroup(usersdto.getBloodgroup());
		        genuser.setGovernmentid(usersdto.getGovernmentid());
		        genuser.setUser(saveduser);
		        bloodbankservice.savegenUsers(genuser);
				return ResponseEntity.ok(usersdto);
		        
			}
			
			
			//UPDATE
			@PutMapping("/genusersupdate/{id}")
			public ResponseEntity<?> updateGenUsers(@RequestBody RegisterGenUser genusers,@PathVariable("id") Integer id){
				
				try{
					Users existuser = bloodbankservice.getUsers(id);
					genusers.setUserregisterid(id);
					
					bloodbankservice.savegenUsers(genusers);
					
					return new ResponseEntity<>(HttpStatus.OK);
				}
				catch (NoSuchElementException e){
					return new ResponseEntity<>(HttpStatus.NOT_FOUND);
				}
			}
			// Delete no
			@DeleteMapping("/genusersdelete/{id}")
			public void deleteGenUsers(@PathVariable("id") Integer id) {
				bloodbankservice.deletegenUsers(id);
			}
			
			
			
}
