package com.smhrd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.smhrd.entity.Member;
import com.smhrd.service.MemberService;

@Controller
public class MemberController {
	
	@Autowired
	MemberService service;
	
	// join.do -> 회원가입
	@RequestMapping("/join.do")
	public String join(Member vo) {
		System.out.println("join.do 요청!");
		System.out.println(vo);
		service.join(vo);
		return "redirect:/loginForm.do";
	}
	
	
	// joinForm.do -> 회원가입 화면 이동
	@RequestMapping("/joinForm.do")
	public String joinForm() {
		System.out.println("joinForm.do 요청!");
		return "joinForm";
	}
	

	// loginForm.do -> 로그인 화면 이동
	@RequestMapping("/loginForm.do")
	public String loginForm() {
		System.out.println("loginForm.do 요청!");
		return "loginForm";
	}
	
	
}







