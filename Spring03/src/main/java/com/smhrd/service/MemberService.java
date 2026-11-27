package com.smhrd.service;

import java.util.ArrayList;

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

	// 로그인 기능
	public Member login(Member vo) {
		return mapper.login(vo);
	}

	// 회원정보 수정 기능
	public void update(Member info) {
		mapper.update(info);
	}

	// 회원목록 기능
	public ArrayList<Member> adminList() {
		return mapper.adminList();
	}

	// 회원삭제 기능
	public void memberDelete(String id) {
		mapper.memberDelete(id);
	}

}






