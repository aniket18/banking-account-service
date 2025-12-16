package com.banking.account_service.services;

import com.banking.account_service.dto.BranchResponse;
import com.banking.account_service.entity.Branch;
import com.banking.account_service.exception.BranchNotFoundException;
import com.banking.account_service.repositories.BranchRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BranchService {

        private final BranchRepository branchRepository;

        @Transactional(readOnly = true)
        public List<BranchResponse> getAllBranches(){
            log.info("Fetching all branches");

           List<Branch> branches = branchRepository.findAll();

           return branches.stream()
                   .map(this::mapToResponse)
                   .collect(Collectors.toList());

        }

        @Transactional(readOnly = true)
        public List<BranchResponse> getActiveBranches(){
            log.info("Fetching all active branches");

            List<Branch> activeBranches = branchRepository.findByIsActive(true);

            return activeBranches.stream()
                    .map(this::mapToResponse)
                    .collect(Collectors.toList());
        }

        @Transactional(readOnly = true)
        public BranchResponse getBranchByCode(String branchCode){
            log.info("Fecthing branch with code: {}", branchCode);

           Branch branch = branchRepository.findByBranchCode(branchCode)
                    .orElseThrow(()-> new BranchNotFoundException(
                            "Branch with code " + branchCode + " not found."
                    ));
           return mapToResponse(branch);
        }

        @Transactional(readOnly = true)
        public BranchResponse getBranchByIfsc(String ifscCode){
            log.info("Fetching branch with Ifsc code: {}", ifscCode);

            Branch branch = branchRepository.findByIfscCode(ifscCode)
                    .orElseThrow(() -> new BranchNotFoundException(
                            "Branch with IFSC code " + ifscCode + " not found."
                    ));

            return mapToResponse(branch);
        }

        @Transactional(readOnly = true)
        public List<BranchResponse> getBranchesByCity(String city){
            log.info("Fetching branches in city: {}", city);

            List<Branch> branches = branchRepository.findByCity(city);

            return branches.stream()
                    .map(this::mapToResponse)
                    .collect(Collectors.toList());
        }




        private BranchResponse mapToResponse(Branch branch){
            return BranchResponse.builder()
                    .branchId(branch.getBranchId())
                    .branchCode(branch.getBranchCode())
                    .branchName(branch.getBranchName())
                    .ifscCode(branch.getIfscCode())
                    .addressLine1(branch.getAddress_Line1())
                    .addressLine2(branch.getAddress_Line2())
                    .city(branch.getCity())
                    .state(branch.getState())
                    .postalCode(branch.getPostalCode())
                    .country(branch.getCountry())
                    .phoneNumber(branch.getPhoneNumber())
                    .email(branch.getEmail())
                    .isActive(branch.getIsActive())
                    .build();
        }

}
