package com.chatapp.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "groups")
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;

    @ManyToMany
    @JoinTable(
        name = "group_members",
        joinColumns = @JoinColumn(name = "group_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> members = new HashSet<>();

    private LocalDateTime createdAt = LocalDateTime.now();

    public Group() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id; private String name; private User createdBy;
        private Set<User> members = new HashSet<>(); private LocalDateTime createdAt = LocalDateTime.now();

        public Builder id(Long id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder createdBy(User createdBy) { this.createdBy = createdBy; return this; }
        public Builder members(Set<User> members) { this.members = members; return this; }
        public Group build() {
            Group g = new Group();
            g.id = id; g.name = name; g.createdBy = createdBy; g.members = members; g.createdAt = createdAt;
            return g;
        }
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public User getCreatedBy() { return createdBy; }
    public Set<User> getMembers() { return members; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCreatedBy(User createdBy) { this.createdBy = createdBy; }
    public void setMembers(Set<User> members) { this.members = members; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
