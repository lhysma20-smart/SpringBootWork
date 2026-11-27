-- 회원테이블 생성 --
-- 실습. 회원 테이블을 만드시오--
/* member이름의 테이블을 생성하는데
	총 3개의 컬럼이 있다 (id, pw, nick)
	id = 널이 없어야 하며, 길이는 200, 기본키 설정
	pw = 널이 없어야 하며, 길이는 200
	nick = 널이 없어야 하며, 길이는 200
*/
CREATE TABLE MEMBER(
	ID VARCHAR(200) NOT NULL,
	PW VARCHAR(200) NOT NULL,
	NICK VARCHAR(200) NOT NULL,
	PRIMARY KEY(ID)
);

-- 관리자 계정 미리 넣어주기 -- 
-- 아이디 admin 비밀번호 1234 닉네임 관리자 -- 
INSERT INTO MEMBER VALUES('admin', '1234', '관리자');

COMMIT;

SELECT * FROM MEMBER;








