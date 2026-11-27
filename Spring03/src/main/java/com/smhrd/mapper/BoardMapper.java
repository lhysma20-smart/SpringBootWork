package com.smhrd.mapper;

import java.util.ArrayList;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.smhrd.entity.Board;

@Mapper // MyBatis와 연결하는 Mapper 파일임을 명시하는 키워드
public interface BoardMapper {
	
	// 게시글 전체 조회
	@Select("SELECT * FROM BOARD ORDER BY INDATE DESC")
	public ArrayList<Board> boardList();

	// 게시글 입력
	@Insert("INSERT INTO BOARD(TITLE, CONTENTS, WRITER) VALUES(#{title}, #{contents}, #{writer})")
	public void boardInsert(Board vo);

	// 게시글 조회
	@Select("SELECT * FROM BOARD WHERE IDX = #{idx}")
	public Board boardContents(int idx);

	// 게시글 삭제
	@Delete("DELETE FROM BOARD WHERE IDX = #{idx}")
	public void boardDelete(int idx);

	// 게시글 수정
	@Update("UPDATE BOARD SET TITLE = #{title}, CONTENTS = #{contents}, WRITER = #{writer} WHERE IDX = #{idx}")
	public void boardUpdate(Board vo);

	// 게시글 조회수
	@Update("UPDATE BOARD SET COUNT = COUNT + 1 WHERE IDX = #{idx}")
	public void boardCount(int idx);
	

}










