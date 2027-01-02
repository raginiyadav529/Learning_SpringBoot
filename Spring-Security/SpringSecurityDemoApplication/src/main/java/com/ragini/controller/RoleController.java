package com.ragini.controller;


import com.ragini.entity.Role;
import com.ragini.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private RoleService roleService ;

    public RoleController(RoleService roleService) {

        this.roleService = roleService ;
    }

    @PostMapping("/role")
    public ResponseEntity<String> addRoles(@RequestBody Role role){

        roleService.addRole(role) ;

        return ResponseEntity.ok("DONE") ;
    }

}
