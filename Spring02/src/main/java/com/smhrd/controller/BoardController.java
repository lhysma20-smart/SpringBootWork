package com.smhrd.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.smhrd.entity.Board;
import com.smhrd.service.BoardService;

@Controller
public class BoardController {
	
	// Service 객체 주입받기
	@Autowired
	BoardService service;
	
	// boardUpdate.do -> 게시글 수정
	@RequestMapping("/boardUpdate.do")
	public String boardUpdate(Board vo) {
		System.out.println("boardUpdate.do 요청!");
		// 실습. service와 mapper에 boardUpdate 메소드를 통해서 해당 게시글을 수정해주시오
		// 수정이 완료되었으면 다시 게시글 목록으로 이동해주세요
		service.boardUpdate(vo);
		return "redirect:/boardList.do";
	}
	
	
	// boardUpdateForm.do -> 게시글 수정화면 이동
	@RequestMapping("/boardUpdateForm.do")
	public String boardUpdateForm(int idx, Model model) {
		System.out.println("boardUpdateForm.do 요청!");
		Board vo = service.boardContents(idx);
		model.addAttribute("vo", vo);
		return "boardUpdateForm";
	}
	
	// boardDelete.do -> 게시글 삭제
	@RequestMapping("/boardDelete.do")
	public String boardDelete(int idx) {
		System.out.println("boardDelete.do 요청!");
		service.boardDelete(idx);
		return "redirect:/boardList.do";
	}
	
	
	// boardContents.do -> 게시글 상세보기
	@RequestMapping("/boardContents.do")
	public String boardContents(int idx, Model model) {
		System.out.println("boardContents.do 요청!");
		// 조회수 1올리는 기능
		service.boardCount(idx);
		Board vo = service.boardContents(idx);
		System.out.println(vo);
		model.addAttribute("vo", vo);
		return "boardContents";
	}
	
	
	// boardInsert.do -> 게시글 입력
	@RequestMapping("/boardInsert.do")
	public String boardInsert(Board vo) {
		System.out.println("boardInsert.do 요청!");
		System.out.println(vo);
		service.boardInsert(vo);
		// 해당 url로 다시 요청하는 방식 redirect 방식
		return "redirect:/boardList.do";
	}
	
	
	
	// boardInsertForm.do -> 게시글 입력페이지 이동
	@RequestMapping("/boardInsertForm.do")
	public String boardInsertForm() {
		System.out.println("boardInsertForm.do 요청!");
		return "boardInsertForm";
	}
	
	// boardList.do -> 게시글 메인페이지
	@RequestMapping("/boardList.do")
	public String boardList(Model model) { // Model을 사용할때는 매개변수에 표시
		System.out.println("boardList.do 요청!");
		
		ArrayList<Board> list = service.boardList();
		
		// 모델에 게시글 저장하기
		// model.addAttribute("key", value);
		// model에 데이터가 저장될때는 Object형태로 업캐스팅 되서 저장이 된다
		model.addAttribute("list", list);
		
		return "boardList"; // WEB-INF/views/boardList.jsp
	}
	
	

}












