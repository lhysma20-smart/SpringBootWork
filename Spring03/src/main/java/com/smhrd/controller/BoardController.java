package com.smhrd.controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.smhrd.entity.Board;
import com.smhrd.service.BoardService;

@Controller
public class BoardController {
	
	// Service 객체 주입받기
	@Autowired
	BoardService service;
	
	// / -> boardList.do로 요청하기
	@RequestMapping("/")
	public String main() {
		return "main";
	}
	
	// boardUpdate.do -> 게시글 수정
	@RequestMapping("/boardUpdate.do")
	public @ResponseBody void boardUpdate(Board vo) {
		System.out.println("boardUpdate.do 요청!");
		service.boardUpdate(vo);
	}
	
	// boardDelete.do -> 게시글 삭제
	@RequestMapping("/boardDelete.do")
	public @ResponseBody void boardDelete(int idx) {
		System.out.println("boardDelete.do 요청!");
		service.boardDelete(idx);
	}
	
	// boardContents.do -> 게시글 상세보기
	@RequestMapping("/boardContents.do")
	public @ResponseBody Board boardContents(int idx) {
		System.out.println("boardContents.do 요청!");
		Board vo = service.boardContents(idx);
		System.out.println(vo);
		return vo;
	}
	
	// boardInsert.do -> 게시글 입력
	@RequestMapping("/boardInsert.do")
	public @ResponseBody void boardInsert(Board vo) {
		System.out.println("boardInsert.do 요청!");
		System.out.println(vo);
		service.boardInsert(vo);
	}

	// boardList.do -> 게시글 전체데이터 뿌려주기
	@RequestMapping("/boardList.do")
	public @ResponseBody ArrayList<Board> boardList() { 
		System.out.println("boardList.do 요청!");
		ArrayList<Board> list = service.boardList();
		return list;
	}
	
	

}












