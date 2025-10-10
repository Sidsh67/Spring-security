package com.student.management.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EnrollmentNumber {

	@Id
	private Long id;
	@ManyToOne
	private Student student;
	@ManyToOne
	private Course course;
	
	private Date enrollmentDate;
	
}
