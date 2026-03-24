package com.SanFran.SanFranCommunityRoughAPI.models;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column
    private String names;
    private String idDocument;
    private String email;
    private String password;
    private String role;
    private String subRole;

    public User() {
    }

    public User(UUID id, String names, String idDocument, String email, String password, String role, String subRole) {
        this.id = id;
        this.names = names;
        this.idDocument = idDocument;
        this.email = email;
        this.password = password;
        this.role = role;
        this.subRole = subRole;
    }

    public UUID getId() {
        return id;
    }

    public String getNames() {
        return names;
    }

    public void setNames(String names) {
        this.names = names;
    }

    public String getIdDocument() {
        return idDocument;
    }

    public void setIdDocument(String idDocument) {
        this.idDocument = idDocument;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getSubRole() {
        return subRole;
    }

    public void setSubRole(String subRole) {
        this.subRole = subRole;
    }
}
