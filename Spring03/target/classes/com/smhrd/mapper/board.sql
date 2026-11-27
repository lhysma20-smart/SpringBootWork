-- 게시판 테이블 (BOARD) 생성 --

CREATE TABLE BOARD(
	IDX INT NOT NULL AUTO_INCREMENT,
	TITLE VARCHAR(500) NOT NULL,
	CONTENTS VARCHAR(2000) NOT NULL,
	WRITER VARCHAR(100) NOT NULL,
	INDATE DATETIME NOT NULL DEFAULT NOW(),
	COUNT INT NOT NULL DEFAULT 0,
	PRIMARY KEY(IDX)
);

-- 게시글 확인하기 --
SELECT * FROM BOARD;

-- 게시글 입력하기 --
INSERT INTO BOARD(TITLE, CONTENTS, WRITER)
VALUES('오늘은 수요일 입니다!', '오늘 수업끝나고 오천동 광장에서 삼겹살 구워드실분?', '이정환');

-- 게시글 한번에 여러개 입력하기 -- 
INSERT INTO BOARD(TITLE, CONTENTS, WRITER)
VALUES
('순천 웃장 국밥 끝내줍니다', '끝나고 국밥을 먹죠 삼겹살 보다는', '서준원'),
('Ctrl + C, Ctrl + V 잘합시다', '복사 붙여넣기 했는데 잘 돌아가요', '박병관'),
('버그를 잡았는데 새로운 버그가 나왔습니다', '하나를 해결하면 하나가 또나오네요', '고민성'),
('점심메뉴 추천 받습니다. 매우 중요', '오늘 가야밀면 먹고싶긴 해요', '고선아');

-- INSERT 이후에 반드시 해야하는 것 -- 
COMMIT;

-- 특정 게시글 삭제 -- 
SELECT * FROM BOARD;

-- 문제. 5번 게시글을 삭제하시오 --
DELETE FROM BOARD WHERE IDX = 5;
COMMIT;

-- 문제. 4번 게시글의 작성자 이름을 홍길동으로 바꿔주세요.
UPDATE BOARD
SET WRITER = '홍길동'
WHERE IDX = 4;

COMMIT;

SELECT * FROM BOARD;

-- Board 테이블에 id 컬럼 추가하기 --
ALTER TABLE BOARD ADD COLUMN ID VARCHAR(200) NOT NULL;

COMMIT;

SELECT * FROM BOARD;

-- BOARD 테이블에 ID 컬럼 삭제 -- 
ALTER TABLE BOARD DROP COLUMN ID;

COMMIT;

SELECT * FROM BOARD;





















