package com.smhrd.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Member {
	// 문제 Member Table을 참고해서 Member Class를 설계하시오
	// get,set,생성자는 롬복을 통해 만들어주세요
	// Board Class를 참고할것!
	private String id; // 아이디
	private String pw; // 비밀번호
	private String nick; // 닉네임
}




