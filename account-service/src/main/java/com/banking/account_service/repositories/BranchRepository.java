package com.banking.account_service.repositories;

import com.banking.account_service.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BranchRepository extends JpaRepository<Branch,Integer> {

    //Find branch by Code
    Optional<Branch> findByBranchCode(String branchCode);

    //Find branch by Ifsc code
    Optional<Branch> findByIfscCode(String ifscCode);

    //Find all active branches
    List<Branch> findByIsActive(Boolean isActive);

    //Find branches by city
    List<Branch> findByCity(String city);

    //Find branches by state
    List<Branch> findByState(String state);

    //Check if branch exists by branch code
    boolean existsByBranchCode(String branchCode);

    //Check if branch exists by ifsc code
    boolean existsByIfscCode(String ifscCode);
}
