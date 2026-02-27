package com.rtf.ServiceImpl;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.rtf.Entity.FilesEntity;
import com.rtf.Entity.UserRegister;
import com.rtf.Modal.UserRequest;
import com.rtf.Modal.UserRequestDto;
import com.rtf.Repositary.FileRepo;
import com.rtf.Repositary.UserRegisterRepo;
import com.rtf.Service.UserRegisterService;

@Service
public class UserRegisterImpl implements UserRegisterService {

	@Autowired  UserRegisterRepo userRegisterRepo;

@Autowired FileRepo fileRepo;
	@Override
	public UserRegister insertUserRegister(UserRequestDto userRequestDto) {
		UserRegister user=new UserRegister();
		try {
			user.setFirstName(userRequestDto.getFirstName());
			user.setLasteName(userRequestDto.getLastename());
			user.setEmail(userRequestDto.getEmail());
			user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
			user.setContactId(userRequestDto.getContactId());
			userRegisterRepo.save(user);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return user;
	}

// we are try to getting user details by the findByid() method
	@Override
	public UserRequest getUserRegisterDetails(Long id) {
		Optional<UserRegister>byId = userRegisterRepo.findById(id);
		UserRegister userRegister=byId.get();
		return new UserRequest(userRegister.getFirstName(),userRegister.getLasteName(),userRegister.getEmail());
	}

//we are try to check the user details by using the checkuserdetails() method
	@Override
	public UserRegister checkUserDetails(UserRequestDto userRequestDto) {
		UserRegister findByEmail=userRegisterRepo.findByEmail(userRequestDto.getEmail());
		if(findByEmail!=null) {
			String decode=new String(Base64.getDecoder().decode(findByEmail.getPassword()));
			if(decode.equals(userRequestDto.getPassword())) {
				return findByEmail;
			}
		}
		return findByEmail;
	
	}
//now we are uploading multipart  data 
	@Override
	public UserRegister uploadMultiUserRegister(UserRequestDto userRequestDto, MultipartFile[] files) {
		UserRegister user=new UserRegister();
		try {
		user.setFirstName(userRequestDto.getFirstName());;
		user.setLasteName(userRequestDto.getLastename());;
		user.setEmail(userRequestDto.getEmail());;
		user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
		user.setContactId(userRequestDto.getContactId());
		userRegisterRepo.save(user);
		if(files!=null && files.length>0) {
		for(MultipartFile multiFile:files) {
			FilesEntity fr=new FilesEntity();
			fr.setFileName(multiFile.getOriginalFilename());
			fr.setFileType(multiFile.getContentType());
			fr.setData(multiFile.getBytes());
			fileRepo.save(fr);
		}
			
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return user;
	}
//now we are checking the all users data 
	@Override
	@Cacheable(value="getAllUsers")
	public List<UserRegister> getAllUserRegisterDetails() {
		List<UserRegister> list = userRegisterRepo.findAll();
        System.out.println("get the records from database...............................!");
		return list;
	}
}
