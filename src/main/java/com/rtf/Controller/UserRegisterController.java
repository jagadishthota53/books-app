package com.rtf.Controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rtf.Entity.UserRegister;
import com.rtf.Modal.ResponseMessage;
import com.rtf.Modal.UserRequest;
import com.rtf.Modal.UserRequestDto;
import com.rtf.Service.UserRegisterService;
import com.rtf.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "UserRegisterController", description = "User registration and login controller")
@RestController
@Slf4j
public class UserRegisterController {

    @Autowired
    private UserRegisterService userRegisterService;

    @Operation(summary = "Create User Register", description = "Registers a new user for the online bookstore")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "User registered successfully"),
        @ApiResponse(responseCode = "400", description = "User registration failed"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/userregisters")
    public ResponseEntity<ResponseMessage> createUserRegister(@RequestBody UserRequestDto userRequestDto) {
        try {
            log.info("Received user register request: {}", userRequestDto);

            if (userRequestDto.getEmail() == null || userRequestDto.getEmail().isEmpty()
                    || userRequestDto.getPassword() == null || userRequestDto.getPassword().isEmpty()) {
                log.warn("User email or password cannot be empty");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                        new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
                                "Email and password cannot be empty"));
            }

            UserRegister userRegister = userRegisterService.insertUserRegister(userRequestDto);
            log.info("User registered successfully: {}", userRegister);

            if (userRegister != null) {
                return ResponseEntity.status(HttpStatus.CREATED)
                        .body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
                                "User registered successfully", userRegister));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
                                "User registration failed", userRegister));
            }
        } catch (Exception e) {
            log.error("Error occurred while saving user:", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
                            "Internal server error"));
        }
    }

    @GetMapping("/userdetails/{id}")
    public UserRequest getUserDetails(@PathVariable Long id) {
        log.info("Fetching user details by ID: {}", id);
        return userRegisterService.getUserRegisterDetails(id);
    }

    @PostMapping("/uploadMultiData")
    public ResponseEntity<ResponseMessage> createUserRegisterUploadFile(@RequestParam String jsonData,
                                                                        @RequestParam MultipartFile[] files) {
        try {
            log.info("Uploading multipart data...");
            UserRequestDto userDto = new ObjectMapper().readValue(jsonData, UserRequestDto.class);
            UserRegister userRegister = userRegisterService.uploadMultiUserRegister(userDto, files);

            if (userRegister != null) {
                log.info("Multipart data saved successfully");
                return ResponseEntity.status(HttpStatus.CREATED)
                        .body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS,
                                "User registered successfully with files", userRegister));
            } else {
                log.warn("Multipart data save failed");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
                                "User registration failed", userRegister));
            }
        } catch (Exception e) {
            log.error("Error occurred while saving multipart data:", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
                            "Internal server error"));
        }
    }

    @GetMapping("/getAllUsers")
    public List<UserRegister> getAllUserDetails() {
        log.info("Fetching all user details...");
        return userRegisterService.getAllUserRegisterDetails();
    }

    @Operation(summary = "User Login", description = "Authenticates user credentials for login")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "User login successful"),
        @ApiResponse(responseCode = "400", description = "Invalid login credentials"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/userlogin")
    public ResponseEntity<ResponseMessage> checkLogin(@RequestBody UserRequestDto userRequestDto) {
        try {
            if (userRequestDto.getEmail() == null || userRequestDto.getEmail().isEmpty()
                    || userRequestDto.getPassword() == null || userRequestDto.getPassword().isEmpty()) {
                log.warn("Email or password is empty during login attempt");
                return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
                        "Email and password cannot be empty"));
            }

            UserRegister checkUserDetails = userRegisterService.checkUserDetails(userRequestDto);
            if (checkUserDetails != null) {
                log.info("User logged in successfully: {}", userRequestDto.getEmail());
                return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS,
                        "Login successful", checkUserDetails));
            } else {
                log.warn("Invalid credentials for email: {}", userRequestDto.getEmail());
                return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED,
                        "Invalid credentials"));
            }
        } catch (Exception e) {
            log.error("Error occurred during user login:", e);
            return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED,
                    "Internal server error"));
        }
    }
}
