package com.banking.account_service.controllers;


import com.banking.account_service.dto.BranchResponse;
import com.banking.account_service.dto.GenericApiResponse;
import com.banking.account_service.entity.Branch;
import com.banking.account_service.services.BranchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/branch")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Branch Management", description = "APIs for managing bank branches")
public class BranchController {

    private BranchService branchService;

    /**
     * Get all branches
     * /api/v1/branch/all
     */
    @GetMapping("/all")
    @Operation(summary = "Get All Branches", description = "Fetches a list of all bank branches.")
    public ResponseEntity<GenericApiResponse<List<BranchResponse>>> getAllBranches(){
        log.info("Received request to get all branches");

       List<BranchResponse> branches = branchService.getAllBranches();

       return ResponseEntity.ok(GenericApiResponse.success("Fetched all branches successfully", branches));
    }

    /**
     * Get active branches
     * GET /api/v1/branch/active
     */
    @GetMapping("/active")
    @Operation(summary = "Get Active Branches", description = "Fetches a list of all active bank branches.")
    public ResponseEntity<GenericApiResponse<List<BranchResponse>>> getActiveBranches(){
        log.info("Request received to get active branches");

       List<BranchResponse> activeBranches = branchService.getActiveBranches();

       return ResponseEntity.ok(GenericApiResponse.success("Fetched active branches successfully", activeBranches));
    }

    /**
     * Get branch by branch code
     * GET /api/v1/branch/code/{branchCode}
     */
    @GetMapping("/code/{branch_code}")
    @Operation(summary = "Get branch by code", description = "Fetches branch details by branch code.")
    public ResponseEntity<GenericApiResponse<BranchResponse>> getBranchByCode(@PathVariable("branch_code")
                                                                                  String branchCode){
        log.info("Request received to get branch by code ");

       BranchResponse branch = branchService.getBranchByCode(branchCode);

       return ResponseEntity.ok(GenericApiResponse.success("Fetched branch successfully", branch));
    }

    /**
     * Get branch by IFSC code
     * GET /api/v1/branch/ifsc/{ifscCode}
     */
    @GetMapping("/ifsc/{ifsc_code}")
    @Operation(summary = "Get branch by IFSC code", description = "Fetches branch details by IFSC code.")
    public ResponseEntity<GenericApiResponse<BranchResponse>> getBranchByIfsc(@PathVariable("ifsc_code")
                                                                                  String ifscCode){
        log.info("Request received to et branch by ifsc code");

        BranchResponse branch = branchService.getBranchByIfsc(ifscCode);

        return ResponseEntity.ok(GenericApiResponse.success("Fetched branch successfully", branch));
    }

    /**
     * Get branch by city
     * GET /api/v1/branch/city/{city}
     */
    @GetMapping("/city/{city}")
    @Operation(summary = "Get branches by city", description = "Fetches a list of branches located in the specified city.")
    public ResponseEntity<GenericApiResponse<List<BranchResponse>>> getBranchesByCity(@PathVariable("city")
                                                                                          String city){
        log.info("Request received to get branches by city");

        List<BranchResponse> branchesByCity = branchService.getBranchesByCity(city);

        return ResponseEntity.ok(GenericApiResponse.success("Fetched branches successfully",
                branchesByCity));
    }
}
