package com.example.TASK_MANAGER.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.TASK_MANAGER.DTO.PrivilegeDTO;
import com.example.TASK_MANAGER.service.PrivilegeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/privileges")
public class PrivilegeController {

@Autowired
PrivilegeService privilegeService;
    

    @PostMapping("/create")
    public ResponseEntity<PrivilegeDTO> createPrivilege(@Valid @RequestBody PrivilegeDTO privilegeDTO) {
    	PrivilegeDTO savedPrivilege=privilegeService.createPrivilege(privilegeDTO);
        return ResponseEntity.ok(savedPrivilege);
    }

    @GetMapping
    public ResponseEntity<Object> getAllPrivileges(@Valid @RequestParam int page,int size) {
    	Page<PrivilegeDTO> privileges=(Page<PrivilegeDTO>) privilegeService.getAllPrivileges(page,size);
    	
        return ResponseEntity.ok(privilegeService.getAllPrivileges(size, size));
    }
    @GetMapping("/{id}")
    public ResponseEntity<PrivilegeDTO> getPrivilegeById(@PathVariable Long id) {
    	PrivilegeDTO privilegeDTO=privilegeService.getPrivilegeId();
    	return ResponseEntity.ok(privilegeDTO);
    	
    }
    @PutMapping("/{id}")
    public ResponseEntity<PrivilegeDTO> updatePrivilege(
            @PathVariable Long id,
            @RequestBody PrivilegeDTO dto) {
				return null;
    	
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePrivilege(@PathVariable Long id) {
        privilegeService.deletePrivilege(id);
        return ResponseEntity.ok("Privilege deleted successfully");
    }
}
