package com.chatapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    @Enumerated(EnumType.STRING)
    private Status status = Status.OFFLINE;

    private String profilePic;

    private LocalDateTime createdAt = LocalDateTime.now();

    public enum Role { USER, ADMIN }
    public enum Status { ONLINE, OFFLINE }

    public User() {}

    public User(Long id, String name, String email, String password, Role role, Status status, String profilePic, LocalDateTime createdAt) {
        this.id = id; this.name = name; this.email = email; this.password = password;
        this.role = role; this.status = status; this.profilePic = profilePic; this.createdAt = createdAt;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id; private String name; private String email; private String password;
        private Role role = Role.USER; private Status status = Status.OFFLINE;
        private String profilePic; private LocalDateTime createdAt = LocalDateTime.now();

        public Builder id(Long id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder password(String password) { this.password = password; return this; }
        public Builder role(Role role) { this.role = role; return this; }
        public Builder status(Status status) { this.status = status; return this; }
        public Builder profilePic(String profilePic) { this.profilePic = profilePic; return this; }
        public User build() {
            return new User(id, name, email, password, role, status, profilePic, createdAt);
        }
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public Status getStatus() { return status; }
    public String getProfilePic() { return profilePic; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(Role role) { this.role = role; }
    public void setStatus(Status status) { this.status = status; }
    public void setProfilePic(String profilePic) { this.profilePic = profilePic; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
