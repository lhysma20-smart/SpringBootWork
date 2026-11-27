package com.smhrd.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Board {
	// 게시글 정보 (번호, 제목, 내용, 작성자, 날짜, 조회수)를 
	// 하나로 묶어주는 클래스 -> VO, DTO
	private int idx; // 번호
	private String title; // 제목
	private String contents; // 내용
	private String writer; // 작성자
	private String indate; // 날짜
	private int count; // 조회수
	// 아이디 컬럼 추가됨으로 필드도 추가해줘야함
	// private String id;

}









