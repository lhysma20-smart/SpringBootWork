package com.smhrd.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

// 해당 클래스 형태 그대로 Table을 생성하겠다
@Entity



@Data
public class Board {
	// 클래스 그대로 Database에 Table 생성
	@Id // primary key 설정
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idx; // 번호
	
	private String title; // 제목
	
	@Column(length = 2000)
	private String contenets; // 내용
	
	private String writer; // 작성자
	
	@Column(insertable = false, columnDefinition = "datetime default now()")
	private Date indate; // 날짜
	
	@Column(insertable = false, columnDefinition = "int default 0")
	private Long count; // 조회수

}

