
package com.rtf.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rtf.Entity.Custmer;
import com.rtf.Modal.ResponseMessage;
import com.rtf.Service.CustmerService;
import com.rtf.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class CustmerController {

	@Autowired
	CustmerService custmerService;

	@Operation(summary = "Create User Custmers", description = "e commerece online books store  register the users")

	@ApiResponses({

			@ApiResponse(responseCode = "201", description = "user register successfully"),

			@ApiResponse(responseCode = "400", description = "user register failure"),

			@ApiResponse(responseCode = "500", description = "Internal server error")

	})

	@PostMapping("/customerRegister")
	public ResponseEntity<ResponseMessage> createCustmers(@RequestBody Custmer custmer) {
		try {
			if (custmer.getEmail() == null || custmer.getEmail().isEmpty() || custmer.getName() == null
					|| custmer.getName().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new ResponseMessage(400, Constants.FAILED, "email and name cannot be empty"));
			}
			Custmer insertCustmers = custmerService.insertCustmers(custmer);

			if (insertCustmers != null) {
				return ResponseEntity.status(HttpStatus.CREATED).body(
						new ResponseMessage(201, Constants.SUCCESS, "Customer saved successfully", insertCustmers));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new ResponseMessage(400, Constants.FAILED, "Customer save failed", insertCustmers));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ResponseMessage(500, Constants.FAILED, "Internal server error"));
		}
	}

	@PostMapping("/custmerupdate")
	public ResponseEntity<ResponseMessage> custmerUpdates(@RequestBody Custmer custmer) {
		try {
			if (custmer.getEmail() == null || custmer.getEmail().isEmpty() || custmer.getName() == null
					|| custmer.getName().isEmpty()) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new ResponseMessage(400, Constants.FAILED, "email and name can't be empty"));

			}
			if (custmer.getId() != null) {
				Custmer insertCustmers = custmerService.UpdateCustmers(custmer);
				return ResponseEntity.ok(
						new ResponseMessage(201, Constants.SUCCESS, "custmer updated successfully", insertCustmers));
			}
		} catch (Exception e) {
			return ResponseEntity.ok(new ResponseMessage(500, Constants.FAILED, "Internal server error"));
		}
		return null;

	}

}
