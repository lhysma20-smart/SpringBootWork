package com.smhrd.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import com.smhrd.entity.Member;

@Mapper
public interface MemberMapper {

	// 회원가입
	@Insert("INSERT INTO MEMBER VALUES(#{id}, #{pw}, #{nick})")
	public void join(Member vo);

}








