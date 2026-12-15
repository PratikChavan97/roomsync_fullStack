package com.roomsync.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.roomsync.enums.Role;
import com.roomsync.enums.VerificationStatus;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique=false, nullable=false)
	private String fullName;
	
	@Column(unique=true, nullable=false)
	private String email;
	
	@Enumerated(EnumType.STRING)
	private Role role;
	
	@Enumerated(EnumType.STRING)
	private VerificationStatus verificationStatus = VerificationStatus.UNVERIFIED;
	
	private Integer reliabilityScore = 100;
	
	private Boolean hasUnpaidDues = false;
	
	@CreationTimestamp
	@Column(updatable=false)
	private LocalDateTime createdAt;
	
}
