package com.rtf.Service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.rtf.Entity.UserRegister;
import com.rtf.Modal.UserRequest;
import com.rtf.Modal.UserRequestDto;

public interface UserRegisterService {

	public UserRegister insertUserRegister(UserRequestDto userRequestDto);

	public UserRequest getUserRegisterDetails(Long id);

	public UserRegister checkUserDetails(UserRequestDto userRequestDto);

	public UserRegister uploadMultiUserRegister(UserRequestDto userRequestDto, MultipartFile[] files);

	public List<UserRegister> getAllUserRegisterDetails();

}
