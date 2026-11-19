package com.hospital.HospitalManagementSystem.Security;

import com.hospital.HospitalManagementSystem.Entity.Role;
import com.hospital.HospitalManagementSystem.Entity.Type.PermissionType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class RolePermissionMapping {

    private static final Map<Role, Set<PermissionType>> map=Map.of(
            Role.PATIENT,Set.of(PermissionType.PATIENT_READ,PermissionType.APPOINTMENT_READ,PermissionType.APPOINTMENT_WRITE),
            Role.DOCTOR,Set.of(PermissionType.APPOINTMENT_DELETE,PermissionType.APPOINTMENT_WRITE),
            Role.ADMIN,Set.of(PermissionType.PATIENT_READ,PermissionType.APPOINTMENT_WRITE,PermissionType.PATIENT_WRITE,PermissionType.APPOINTMENT_READ,
                    PermissionType.APPOINTMENT_DELETE,PermissionType.USER_MANAGE,PermissionType.REPORT_VIEW)


    );

    public static Set<SimpleGrantedAuthority> getAuthoritiesForRole(Role role) {
        return map.get(role).stream().map(permission->new SimpleGrantedAuthority(permission.getPermission()))
                .collect(Collectors.toSet());
    }
}
