package us.dtaylor.docsapi.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Schema(description = "User entity representing a user in the system with roles and department")
public class User {

    @Id
    @Schema(description = "Unique identifier for the user", example = "u-alice", required = true)
    private String id;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    @Schema(description = "List of roles assigned to the user", example = "[\"user\", \"manager\"]", required = true)
    private List<String> roles = new ArrayList<>();

    @Schema(description = "Department the user belongs to", example = "Planning", required = true)
    private String department;

    public User() {}

    public User(String id, List<String> roles, String department) {
        this.id = id;
        this.roles = roles != null ? new ArrayList<>(roles) : new ArrayList<>();
        this.department = department;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
