package com.smhrd.controller;

import java.util.ArrayList;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.smhrd.entity.Member;
import com.smhrd.service.MemberService;

@Controller
public class MemberController {
	
	@Autowired
	MemberService service;
	
	// memberDelete.do -> 회원 삭제
	@RequestMapping("/memberDelete.do")
	public String memberDelete(String id) {
		System.out.println("memberDelete.do 요청!");
		// 문제. service에 memberDelete 메소드를 통해 id가 일치하는 회원을 삭제하고
		// 다시 adminList 페이지로 이동하시오
		service.memberDelete(id);
		return "redirect:/adminList.do";
	}
	
	// adminList.do -> 관리자 페이지 이동
	@RequestMapping("/adminList.do")
	public String adminList(Model model) {
		System.out.println("adminList.do 요청!");
		ArrayList<Member> list = service.adminList();
		model.addAttribute("list", list);
		return "adminList";
	}
	
	
	// update.do -> 회원정보 수정
	@RequestMapping("/update.do")
	public String update(Member info, HttpSession session) {
		System.out.println("update.do 요청!");
		// 문제. info 정보를 기준으로 회원정보를 수정하시오
		// 수정기준 -> id와 일치하는 회원의 비밀번호와 닉네임을 수정하시오
		service.update(info);
		// 회원정보 수정을 한 뒤에는 session에도 수정된 회원정보를 적용해야한다
		session.setAttribute("info", info);
		return "redirect:/boardList.do";
	}
	
	
	// updateForm.do -> 회원정보 수정화면 이동
	@RequestMapping("/updateForm.do")
	public String updateForm() {
		System.out.println("updateForm.do 요청!");
		return "updateForm";
	}
	
	// logout.do -> 로그아웃
	@RequestMapping("/logout.do")
	public String logout(HttpSession session) {
		System.out.println("logout.do 요청!");
		// 세션의 값을 만료시키는 방법
		// 1.특정 name의 값을 삭제하는 방법
		session.removeAttribute("info");
		// 2.이 사람이 가진 session 자체를 없애는 방법
		session.invalidate();
		return "redirect:/boardList.do";
	}
	
	
	// login.do -> 로그인
	@RequestMapping("/login.do")
	public String login(Member vo, HttpSession session) {
		System.out.println("login.do 요청!");
		// id와 pw가 일치한 회원의 id,pw,nick 정보를 가져오는
		// login기능을 구현하시오
		Member info = service.login(vo);
		System.out.println(info);
		
		// session에 값(로그인 정보) 저장하기
		if(info != null) {
			session.setAttribute("info", info);
			// session에 나이 설정하기
			// session.setMaxInactiveInterval(30);
		}
		
		return "redirect:/boardList.do";
	}
	
	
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







