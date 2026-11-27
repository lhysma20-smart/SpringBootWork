package com.smhrd.mapper;

import java.util.ArrayList;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.smhrd.entity.Member;

@Mapper
public interface MemberMapper {

	// 회원가입
	@Insert("INSERT INTO MEMBER VALUES(#{id}, #{pw}, #{nick})")
	public void join(Member vo);

	// 로그인
	@Select("SELECT * FROM MEMBER WHERE ID = #{id} AND PW = #{pw}")
	public Member login(Member vo);

	// 회원정보 수정
	@Update("UPDATE MEMBER SET PW = #{pw}, NICK = #{nick} WHERE ID = #{id}")
	public void update(Member info);

	// 회원목록
	@Select("SELECT * FROM MEMBER WHERE ID != 'admin'")
	public ArrayList<Member> adminList();

	// 회원삭제
	@Delete("DELETE FROM MEMBER WHERE ID = #{id}")
	public void memberDelete(String id);

}








