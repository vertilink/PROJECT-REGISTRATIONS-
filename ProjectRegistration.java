package com.studentproject.registration.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "project_registrations")
public class ProjectRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
        name = "project_code",
        nullable = false,
        length = 100
    )
    private String projectCode;

    @Column(
        name = "member_count",
        nullable = false
    )
    private Integer memberCount;

    // Compatible with PostgreSQL
    @Column(
        name = "submitted_at",
        nullable = false
    )
    private LocalDateTime submittedAt;

    @OneToMany(
        mappedBy = "registration",
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @OrderBy("memberNumber ASC")
    private List<StudentMember> members = new ArrayList<>();

    @PrePersist
    public void beforeSave() {
        if (submittedAt == null) {
            submittedAt = LocalDateTime.now();
        }
    }

    public void addMember(StudentMember member) {
        members.add(member);
        member.setRegistration(this);
    }

    public Long getId() {
        return id;
    }

    public String getProjectCode() {
        return projectCode;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public Integer getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(Integer memberCount) {
        this.memberCount = memberCount;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public List<StudentMember> getMembers() {
        return members;
    }
}