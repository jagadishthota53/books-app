package com.rtf;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rtf.Controller.UserRegisterController;
import com.rtf.Entity.UserRegister;
import com.rtf.Modal.UserRequestDto;
import com.rtf.Service.UserRegisterService;

@WebMvcTest(UserRegisterController.class)
public class UserRegisterControllerTest {
	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private UserRegisterService userRegisterService;

	@Test
	public void testUserRegistration() throws Exception { // 1 input data
		UserRequestDto userRequest = new UserRequestDto();
		userRequest.setEmail("jagadish33@gmail.com");
		userRequest.setPassword("massraja@33"); // 2 Mock service response
		UserRegister mockResponse = new UserRegister();
		mockResponse.setId(1L);
		mockResponse.setEmail("test@gmail.com"); // 3 Mock service call
		when(userRegisterService.insertUserRegister(userRequest)).thenReturn(mockResponse); // 4 perform Post and
																							// validate response
		mockMvc.perform(post("/userregisters").contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON).content(new ObjectMapper().writeValueAsString(userRequest)))
				.andExpect(status().isCreated()).andExpect(content().contentType(MediaType.APPLICATION_JSON));
	}

	@Test
	public void getAllUserTest() throws JsonProcessingException, Exception {
		// input request
		UserRegister list1 = new UserRegister();
		list1.setFirstName("jagadish");
		list1.setLasteName("rambabu");
		list1.setEmail("abc@gmail.com");
		// input request
		UserRegister list2 = new UserRegister();
		list2.setLasteName("hello");
		list2.setEmail("xyz@gmail.com");
		List<UserRegister> asList = Arrays.asList(list1, list2);
		when(userRegisterService.getAllUserRegisterDetails()).thenReturn(asList);
		mockMvc.perform(get("/getAllUsers").accept(MediaType.APPLICATION_JSON)).andExpect(status().isOk())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(content().json(new ObjectMapper().writeValueAsString(asList)));
	}
	@Test
	public void testUserLogin()throws Exception{
		UserRequestDto userRequest=new UserRequestDto();
		userRequest.setEmail("jagadee49@gmail.com");
		userRequest.setFirstName("jagadee");
		userRequest.setLastename("rambabu");
		userRequest.setPassword("Rambabu@1501");
		//mock service response
		UserRegister mock=new UserRegister();
		mock.setId(1L);
		mock.setEmail("rambabu@gmail.com");
		//perform post and validate response
		mockMvc.perform(post("/userlogin")
				.contentType(MediaType.APPLICATION_JSON)
				.accept(MediaType.APPLICATION_JSON)
				.content(new ObjectMapper().writeValueAsString(userRequest)))
		        .andExpect(status().isOk()).andExpect(content().contentType(MediaType.APPLICATION_JSON));
	}

}
