package com.smartcommerce.smartcommerce_api.entity;

import com.smartcommerce.smartcommerce_api.entity.base.BaseEntity;
import com.smartcommerce.smartcommerce_api.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users", indexes = {
	    @Index(name = "idx_email", columnList = "email")
	},
	uniqueConstraints = {
	        @UniqueConstraint(name = "uq_user_email", columnNames = "email")
	    }
	)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User extends BaseEntity {

	@Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

	@Column(name = "email", nullable = false, length = 100)
	private String email;

	@Column(name = "phone_number", length = 15)
    private String phoneNumber;


	@Column(name = "password", nullable = false, length = 255)
	private String password;

	@Builder.Default
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 5)  // sized to your longest role name
	private Role role = Role.USER;

	@Builder.Default
    @Column(name = "is_active", nullable = false)
	private boolean active = true;

	@Builder.Default
    @Column(name = "is_account_non_locked", nullable = false)
	private boolean accountNonLocked = true;

	@Builder.Default
	@Column(name = "is_account_non_expired", nullable = false)
	private boolean accountNonExpired = true;

	@Builder.Default
	@Column(name = "is_credentials_non_expired", nullable = false)
	private boolean credentialsNonExpired = true;
}
