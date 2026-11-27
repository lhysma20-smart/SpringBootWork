<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
<script src="https://cdn.jsdelivr.net/npm/jquery@3.7.1/dist/jquery.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.16.1/dist/umd/popper.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>
<script src="http://code.jquery.com/jquery-latest.min.js"></script>
</head>
<body>

   <div class="container">
     <h2>Spring으로 만든 게시판입니다.</h2>
     <div class="card">
       <div class="card-header bg-warning">게시글 목록</div>
       <div class="card-body" id="view">
          <!-- 게시글 목록 -->
          <table class="table table-hover">
             <thead>
               <tr class="table-warning">
                  <th>번호</th>
                  <th>제목</th>
                  <th>작성자</th>
                  <th>작성일</th>
                  <th>조회수</th>
               </tr>
            </thead>
            <tbody id="list"> 
               
            </tbody>
          </table>
          <button onclick="goForm()" type="button" class="btn btn-primary">글쓰기</button>
       </div> 
       <!-- 글쓰기 폼 -->
       <div class="card-body" id="wform" style="display : none;">
       		<form id="frm">
       			<table class="table">
       				<tr>
       					<td>제목</td>
       					<td><input placeholder="제목을 입력하세요." type="text" name="title" class="form-control"></td>
       				</tr>
       				<tr>
       					<td>내용</td>
       					<td><textarea placeholder="내용을 입력하세요." class="form-control" name="contents" rows="7" cols=""></textarea></td>
       				</tr>
       				<tr>
       					<td>작성자</td>
       					<td><input placeholder="작성자를 입력하세요." type="text" name="writer" class="form-control"></td>
       				</tr>
       				<tr>
       					<td colspan="2" align="center">
       						<button onclick="goView()" type="button" class="btn btn-outline-warning">돌아가기</button>
       						<button id="clear" type="reset" class="btn btn-outline-danger">초기화</button>
       						<button onclick="goInsert()" type="button" class="btn btn-outline-success">작성</button>
       					</td>
       				</tr>
       				
       			</table>
       		</form>
       </div>
       <div class="card-footer">헬스케어과정 - 박병관</div>
     </div>
   </div>   
   
   <script type="text/javascript">
      // 비동기통신으로 Spring Server에서 json데이터 가져오기
      $(document).ready(function(){
         // HTML이 다 로드되고 안에 기능을 작동하겠다
         loadList();
      });
      
      // 전체 게시글정보 (JSON) 가져오기
      function loadList(){
          $.ajax({
              url : "boardList.do", // 요청url
              type : "get", // 요청방식
              dataType : "json", // 받아올 데이터 타입
              success : makeView, // 통신성공시 요청 함수 (콜백함수)
              error : function() { alert("error"); }
           }); 
      }
      
      function makeView(data){
         // boardList.do 요청 성공시 작동하는 함수
         console.log(data);
         let html = ""; // 테이블안에서 보여줄 게시글 정보
         for(let i = 0; i < data.length; i++){
	     	html += "<tr>";
	     	html += "<td>" + data[i].idx + "</td>";
	     	html += "<td id='t" + data[i].idx + "'>";
	     	// a태그 href속성에 javascript를 사용하면 javascript함수를 작동시킨다
	     	html += "<a href='javascript:goContents(" + data[i].idx + ")'>";
	     	html += data[i].title;
	     	html += "</a>";
	     	html += "</td>";
	     	html += "<td id='w" + data[i].idx + "'>" + data[i].writer + "</td>";
	     	html += "<td>" + data[i].indate + "</td>";
	     	html += "<td>" + data[i].count + "</td>";
	     	html += "</tr>";
	     	
	     	// 상세보기 내용 추가
	     	// 해당 상세보기에 고유 id값 주기
	     	html += "<tr id='c" + data[i].idx + "' style='display:none;'>";
	     	html += "<td>내용</td>";
	     	html += "<td colspan='4'>";
	     	html += "<textarea id='ta" + data[i].idx + "' readonly='readonly' rows='7' class='form-control'>";
	     	html += data[i].contents;
	     	html += "</textarea>";
	     	
	     	// 수정 삭제 버튼 추가
	     	html += "<br>";
	     	// 문제.
	     	// 삭제버튼 클릭시 goDelete라는 함수가 작동되면서
	     	// goDelete라는 함수는 boardDelete.do 곳으로 비동기 요청을 해서
	     	// 해당 게시글을 삭제시킨다
	     	// 게시글을 삭제 했으면 새로운 게시글 목록을 불러와서 적용해야 한다
	     	html += "<button type='button' onclick='goDelete(" + data[i].idx + ")' class='btn btn-outline-danger'>삭제</button>";
	     	html += "&nbsp;&nbsp;";
	     	html += "<span id='u" + data[i].idx + "'>"; // 수정버튼을 구분해주기위한 태그
	     	html += "<button type='button' onclick='goUpdateForm(" + data[i].idx + ")' class='btn btn-outline-success'>수정</button>";
	     	html += "</span>";
	     	html += "</td>";
	     	html += "</tr>";
	     	
         }
         $("#list").html(html);
         goView();
      }
      
   function goForm(){
	   // 글쓰기 버튼 눌렀을때
	   $("#view").css("display", "none");
	   $("#wform").css("display", "block");
   }
   
   function goView(){
	   // 돌아가기 버튼 눌렀을때
	   $("#view").css("display", "block");
	   $("#wform").css("display", "none");
   }
   
   function goInsert(){
	   // 게시글 작성
	   // form태그 안의 값을 한번에 가져오는 방법
	   let data = $("#frm").serialize();
	   console.log(data);
	   
	   $.ajax({
		   url : "boardInsert.do",
		   type : "post",
		   data : data,
		   success : loadList,
		   error : function() { alert("error"); }
	   });
	   
	   $("#clear").trigger("click");
	   
   }
   
   function goContents(idx){
	   // 게시글 상세보기 기능
	   let stateCss = $("#c"+idx).css("display");
	   
	   if(stateCss == "none"){
		   $("#c"+idx).css("display", "table-row");
		   $("#ta"+idx).attr("readonly", true);
	   }else{
		   $("#c"+idx).css("display", "none");
	   }
	   
   }
   
   function goDelete(idx){
	   // 게시글 삭제
	   $.ajax({
		   url : "boardDelete.do",
		   type : "get",
		   data : { "idx" : idx },
		   success : loadList,
		   error : function() { alert("error"); }
	   });
	   
   }
   
   function goUpdateForm(idx){
	   // 게시글 수정화면
	   $("#ta"+idx).attr("readonly", false);
	   
	   // 기존 제목과 작성자 값 가져오기
	   let title = $("#t"+idx).text();
	   let writer = $("#w"+idx).text();
	   
	   // 제목과 작성자 부분에 들어갈 input태그 만들기
	   let tInput = "<input id='ti" + idx + "' value='" + title + "' type='text' class='form-control'>";
	   let wInput = "<input id='wi" + idx + "' value='" + writer + "' type='text' class='form-control'>";
	   
	   // 제목과 작성자 부분에 input태그 넣기
	   $("#t"+idx).html(tInput);
	   $("#w"+idx).html(wInput);
	   
	   // 실제 수정기능이 있는 버튼으로 바꾸기
	   let uButton = "<button onclick='goUpdate(" + idx + ")' class='btn btn-outline-primary'>수정하기</button>";
	   $("#u"+idx).html(uButton);
	   
	   
   }
   
   function goUpdate(idx){
	   // 게시글 수정
	   // 수정할 게시글 제목, 내용, 작성자 정보 가져오기
	   let title = $("#ti"+idx).val();
	   let contents = $("#ta"+idx).val();
	   let writer = $("#wi"+idx).val();
	   
	   // 수정데이터 정보를 객체로 만들기
	   let data = { idx, title, contents, writer };
	   console.log(data);
	   
	   // 게시글 수정 (비동기통신)
	   $.ajax({
		   url : "boardUpdate.do",
		   type : "post",
		   data : data,
		   success : loadList,
		   error : function() { alert("error"); }
	   });
	   
   }
   
      
   
   </script>
   
   
   
   
   
</body>
</html>









