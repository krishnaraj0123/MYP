package com.example.TASK_MANAGER.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.TASK_MANAGER.DTO.PrivilegeDTO;
import com.example.TASK_MANAGER.Entity.Privilege;
import com.example.TASK_MANAGER.repository.PrivilegeRepo;
import com.example.TASK_MANAGER.repository.RoleRepo;
import com.example.TASK_MANAGER.service.PrivilegeService;

@Service
public class PrivilegeServiceImpl implements PrivilegeService {

    private PrivilegeRepo privilegeRepo;
    private final RoleRepo roleRepo;

    public PrivilegeServiceImpl(PrivilegeRepo privilegeRepo, RoleRepo roleRepo) {
        this.privilegeRepo = privilegeRepo;
        this.roleRepo = roleRepo;
    }

    @Override
   public Privilege createPrivilege(Privilege privilege) {
    	if (privilegeRepo.existsByName(privilege.getName))
    	{
    		throw new RuntimeException("Privilege already exists");
    		
    	}
    	return privilegeRepo.save(privilege);
    	
    }
    
    @Override
    public PrivilegeDTO createPrivilege(PrivilegeDTO privilegeDTO) {

        // Check if privilege already exists
        if (privilegeRepo.findByName(privilegeDTO.getName()).isPresent()) {
            throw new RuntimeException("Privilege already exists");
        }

       
        Privilege privilege = new Privilege();
        privilege.setName(privilegeDTO.getName());

        // Save to database
        Privilege savedPrivilege = privilegeRepo.save(privilege);

      
        return new PrivilegeDTO(savedPrivilege.getId(), savedPrivilege.getName());
    }
    @Override
    public List getAllPrivileges() {
        return privilegeRepo.findAll();
    }

    @Override
    public Privilege updatePrivilege(Long id, Privilege updatedPrivilege) {
        Privilege privilege = privilegeRepo.findById(id).orElseThrow(() -> new RuntimeException("privilege not found"));
        privilege.setName(updatedPrivilege.getName());
        privilege.setDescription(updatedPrivilege.getDescription());

        return privilegeRepo.save(privilege);
    }
    @Override
    public void deletePrivilege(Long id) {
    	Privilege privilege = new Privilege();
    	if(!privilege.getRoles().isEmpty()) {
    		throw new RuntimeException("privilege Assigned to roles ");
    		
    	}
    	privilegeRepo.delete(privilege);
    	
    }
    @Override
    public void assignprivilegeToRole(Long privilegeid,Long Roleid) {
    	Privilege privilege=privilegeRepo.findById(privilegeid).orElseThrow(()->new RuntimeException("RolenotFound"));
    	Role role=roleRepo.findById(role id).orElseThrow(()-> new RuntimeException("Role not Found"));
    	role.getPrivileges().add(privilege);
    	roleRepo.save(role);
    	
    }



	@Override
	public PrivilegeDTO getPrivilegeById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PrivilegeDTO getPrivilegeId() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PrivilegeDTO> getAllPrivileges(int page, int size) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getAllPrivileges1() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getAllPrivileges1(int size, int size2) {
		// TODO Auto-generated method stub
		return null;
	}
}
