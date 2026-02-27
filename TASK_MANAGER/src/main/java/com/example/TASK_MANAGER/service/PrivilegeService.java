package com.example.TASK_MANAGER.service;

import java.util.List;

import com.example.TASK_MANAGER.DTO.PrivilegeDTO;
import com.example.TASK_MANAGER.Entity.Privilege;

public interface PrivilegeService {

    PrivilegeDTO createPrivilege(PrivilegeDTO privilegeDTO);

    PrivilegeDTO getPrivilegeById(Long id);

    List<PrivilegeDTO> getAllPrivileges(int page, int size);

    void deletePrivilege(Long id);

	Privilege createPrivilege(Privilege privilege);

	Privilege updatePrivilege(Long id, Privilege updatedPrivilege);

	void assignprivilegeToRole(Long privilegeid, Long Roleid);

	PrivilegeDTO getPrivilegeId();

	Object getAllPrivileges1();

	Object getAllPrivileges();

	Object getAllPrivileges1(int size, int size2);
}
