package com.smhrd.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smhrd.entity.Member;
import com.smhrd.mapper.MemberMapper;

@Service
public class MemberService {
	
	@Autowired
	MemberMapper mapper;

	// 회원가입 기능
	public void join(Member vo) {
		mapper.join(vo);
	}

}






