package com.smhrd.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smhrd.entity.Board;
import com.smhrd.mapper.BoardMapper;

@Service // 해당 클래스가 Service임을 지칭하는 키워드
public class BoardService {
	
	// BoardMapper 객체 생성
	@Autowired // 스프링 메모리에 올라간 해당 객체를 자동으로 연결하는 키워드
	BoardMapper mapper;
	
	// 게시글 전체조회 기능
	public ArrayList<Board> boardList() {
		return mapper.boardList();
	}

	// 게시글 입력 기능
	public void boardInsert(Board vo) {
		mapper.boardInsert(vo);
	}

	// 게시글 조회 기능
	public Board boardContents(int idx) {
		return mapper.boardContents(idx);
	}

	// 게시글 삭제 기능
	public void boardDelete(int idx) {
		mapper.boardDelete(idx);
	}

	// 게시글 수정 기능
	public void boardUpdate(Board vo) {
		mapper.boardUpdate(vo);
	}

	// 게시글 조회수 기능
	public void boardCount(int idx) {
		mapper.boardCount(idx);
	}
	

	

}








