package com.group.rest_demo.controller;

import com.group.rest_demo.model.CloudVendor;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorAPIService {
	
	CloudVendor cloudvendor;
    // get request
	@GetMapping
    public CloudVendor getCloudVendorDetails() {

        return cloudvendor;
        //("C1", "Vendor 1", "Address 1", "");
    }
	
	@PostMapping
	public String createCloudVendorDetails(@RequestBody CloudVendor cloudvendor) {
		this.cloudvendor = cloudvendor;
		return "Cloud Vendor Created Successfully";
	}
	
	@PutMapping
	public String updateCloudVendorDetails(@RequestBody CloudVendor cloudvendor) {
		this.cloudvendor = cloudvendor;
		return "Cloud Vendor Updated Sucessfully";
	}
	
	@DeleteMapping("{vendorId}")
	public String deleteCloudVendorDetails(String vendorId) {
		this.cloudvendor = null;
		return "Cloud Vendor Deleted Sucessfully";
	}
}
