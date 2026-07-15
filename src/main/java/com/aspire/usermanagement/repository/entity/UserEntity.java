package com.aspire.usermanagement.repository.entity;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JacksonInject.Value;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="USER_TL")
@Data
public class UserEntity implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="USER_ID")
	private Long userId;
	@Column(name="FIRST_NAME",length =50,nullable=false)
	private String firstName;
	@Column(name = "LAST_NAME",length =50,nullable=false)
	private String lastName;
	@Column(name="EMAIL_ID,")
	private String emailId;
	@Column(name="PASSWORD,length=50,nullable=false")
	private String password;
	private String mobileNumber;
	private String localDateofBirth;
	
	
	
	

}
