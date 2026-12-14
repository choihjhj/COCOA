# 📖 < COCOA> 서비스 소개
> Spring + MyBatis 기반 웹툰 서비스   
> 웹툰 조회, 댓글, 포인트 충전 및 유료 에피소드 구매 기능을 제공하는 웹툰 플랫폼입니다.   
> Oracle DB를 활용하여 데이터 정합성을 확보하고, 동시성 제어 및 SQL 인덱스 최적화를 경험했습니다     
   
---     
## 🙂 프로젝트 개요
- **프로젝트명** : COCOA
- **목적** : Spring MVC와 MyBatis를 활용한 웹툰 서비스 구현 및 데이터베이스 설계, 트랜잭션 처리, 쿼리 최적화 경험
- **개발 기간** : 2023.07 ~ 2023.10    
- **인원** : 3명 (Front-end 1명, Back-end 2명)
- **담당 역할** : Back-end 개발 및 프로젝트 리드
- **주요 기능** : 회원 관리, 웹툰 및 에피소드 조회, 댓글 및 좋아요, 포인트 충전, 유료 에피소드 구매, 구매 목록 조회      
     
<!-- **내가 맡은 주요 기능** : 댓글, 좋아요, 충전, 결제 파트-->

---           
## 💻 개발 환경 및 기술 스택
- **Backend** : Java 11, Spring Framework 5.0.7
- **Database** : Oracle DB (ojdbc8 19.3.0.0)
- **Persistence** : MyBatis
- **Server** : Apache Tomcat 9.0     
- **View** : JSP
- **Build Tool** : Maven
- **Development Tool** : STS 3
- **Library** : Lombok


<!-- **Server Port Number** : 8081 -->     
 
---       
## ⚡ 기술적 문제 해결     
### 1. 댓글 좋아요 상태 기반 API 분리로 설계 개선
**문제**    
- 하나의 좋아요 버튼으로 POST API에서 좋아요 여부 조회 후 추가 및 취소 서비스를 분기 처리
- 하나의 API에서 서로 다른 동작을 처리하면서 예외 처리와 서비스 로직이 복잡해지고, POST 요청으로 삭제까지 처리하는 HTTP 메서드의 의미가 모호해짐      
    
**해결**     
- 댓글 목록 조회 시 사용자별 좋아요 여부를 나타내는 isLiked 값을 EpCommentDTO에 포함하여 반환
- 프론트엔드는 기존 좋아요 버튼을 유지하면서 isLiked 값에 따라 좋아요 추가(POST) 또는 취소(DELETE) API 호출    
- 좋아요 추가와 취소를 각각 별도의 API 및 서비스 로직으로 분리     
     
**결과**      
- 기존 좋아요 버튼 UI를 유지하면서 API 호출 및 상태 관리 단순화
- HTTP 메서드의 의미에 맞게 좋아요 추가와 취소 동작 분리
- 기능별 예외 처리와 서비스 책임을 명확히 하여 유지보수성 향상   
     

---
### 2. 댓글 조회 패턴에 따른 복합 인덱스 설계 및 SQL 최적화
**문제**      
- 댓글 목록 조회 시 에피소드별 최신순 및 좋아요순 정렬에 따른 조회 성능 개선 필요
- 사용자별 좋아요 여부 확인 과정에서 반복적인 조회 발생

**해결**    
- 조회 조건과 정렬 기준을 고려한 복합 인덱스 설계
  - EPCOMMENT(EPID, LIKECNT DESC) : 베스트 댓글 조회    
  - EPCOMMENT(EPID, WRITEDATE DESC) : 최신 댓글 조회   
  - LIKECOMMENT(USERID, COMMENTID) : 사용자별 좋아요 여부 조회   
    
**결과**     
- 베스트 및 최신 댓글 조회에 적합한 인덱스 구성
- 조회 조건과 정렬 기준을 반영하여 데이터 접근 효율 개선

---   
 
## 🧠 핵심 성과
- 프로젝트 기획부터 데이터베이스 설계, 구현, 테스트 및 코드 리뷰까지 프로젝트 리드 경험
- DB 복합 UNIQUE 제약조건과 트랜잭션을 활용한 구매 및 좋아요 동시성 제어
- 조회 패턴에 따른 Oracle 복합 인덱스 설계 경험
- 프론트엔드와 요구사항을 조율하여 API 설계 개선 경험

---
## 🔮 향후 개선 방향
- Redis 캐싱을 활용한 인기 웹툰 및 댓글 조회 성능 개선   
- 페이징 처리를 통한 대량 댓글 조회 최적화   
- Spring Boot 기반으로 프로젝트 마이그레이션    

   <br>
   <br>
       
## 🧩 ERD 
![image](https://github.com/user-attachments/assets/25d70032-9e05-46cf-a90a-0ca92b2c81a3)

<br>
<br>
<br>

## ✨ 기능 별 페이지 구성 (메뉴 트리)
![image](https://github.com/user-attachments/assets/1de230e1-f158-4bc6-b007-c4e56d9c5f72)




## ✔️ Endpoints 
      
**HOME**    
|HTTP|URI|설명|   
|:------:|:---:|:---:|   
|GET|/|홈페이지 요청|    
|GET|/layout|특정 요일에 맞는 웹툰 목록 조회|       
|GET|/errorPage|에러 페이지 요청|       
      
**WEBTOON**    
|HTTP|URI|설명|   
|:------:|:---:|:---:|   
|GET|/toondetail|웹툰 상세 정보 및 에피소드 목록 조회| 
      
      
**PURCHASE**    
|HTTP|URI|설명|   
|:------:|:---:|:---:|   
|GET|/purchase|유료 에피소드 구매 전 에피소드 가격 및 사용자 포인트 잔액 조회|   
|POST|/purchase|유료 에피소드 구매| 

      
      
**CHARGE**    
|HTTP|URI|설명|   
|:------:|:---:|:---:|   
|GET|/charge|포인트 충전 페이지 요청|   
|POST|/charge|포인트 충전|    
      
      
**EPISODE**    
|HTTP|URI|설명|   
|:------:|:---:|:---:|   
|GET|/episode|에피소드 내용 및 댓글 조회|   
      
      
**EPCOMMENT**    
|HTTP|URI|설명|   
|:------:|:---:|:---:|   
|GET|/lastestComment|최신 댓글 목록 조회|  
|GET|/bestComment|베스트 댓글 목록 조회|  
|POST|/like/{commentId}|좋아요 추가|  
|DELETE|/removeLike/{commentId}|좋아요 삭제|  
|POST|/newcomment |댓글 추가|  
|DELETE|/removecomment |댓글 삭제|  
|PUT|/modifycomment |댓글 수정|   

      
      
**SEARCH**    
|HTTP|URI|설명|   
|:------:|:---:|:---:|   
|GET|/search|검색 페이지 요청|  
|GET|/search/ajax|검색어를 기반으로 웹툰 목록 조회|       
      
**TOONUSER**    
|HTTP|URI|설명|   
|:------:|:---:|:---:|   
|GET|/login|로그인 페이지 요청|  
|POST|/login|로그인|  
|POST|/signup|회원가입|  
|GET|/myinfo|마이 페이지 요청|  
|POST|/louout|로그아웃|  
|DELETE|/remove|회원탈퇴|  
|GET|/cocoahistory|포인트 사용 내역 목록 조회|       
|GET|/mystorage|사용자가 구매한 에피소드 목록 조회|     
<br>
<br>    

## 💥 COCOA WEBTOON 서비스 화면 
**메인 화면**     
- 요일에 해당하는 웹툰 목록 조회    
![image](https://github.com/user-attachments/assets/5300a1f0-8f1f-4172-a699-93ea440ee611)     

**웹툰 페이지 화면**      
- 해당 웹툰의 유/무료 회차 전체 목록을 확인할 수 있습니다.     
- 무료 회차는 전체 관람 가능하지만, 유료 회차는 로그인 후 포인트로 구매해야 관람 가능합니다.       
![image](https://github.com/user-attachments/assets/751adec4-1ddc-43af-b26f-cae14bf431bd)      
   
**회차 페이지 화면**      
- 웹툰의 회차를 클릭해서 접속할 시 웹툰을 감상할 수 있으며 댓글 작성, 수정, 삭제 및 베스트/최신순 댓글을 조회할 수 있습니다.
- 또한, 댓글 좋아요 기능도 이용할 수 있습니다. 
![image](https://github.com/user-attachments/assets/a888a59d-633a-42c5-b030-4f13962e4599)    
![image](https://github.com/user-attachments/assets/c396aac4-5483-42b6-815e-f23eb15a701f)    

**유료 회차 구매 페이지 화면**      
- 유료 회차를 구매하기 위한 페이지 입니다. 로그인이 되어 있는 사용자는 유료회차를 구매할 수 있습니다.
- 잔액 포인트 조회가 되며 만약 포인트 부족시에는 포인트 충전을 하고 온 뒤 구매 가능 하도록 하였습니다.
![image](https://github.com/user-attachments/assets/be314a22-53fe-421f-99d9-870aaaf56e3f)   

**포인트 충전 페이지 화면**  
- 포인트 충전은 가상으로 신용카드 번호와 비밀번호를 입력하도록 하여 충전이 가능하도록 구현하였습니다.
![image](https://github.com/user-attachments/assets/44294bd7-b121-4236-a0ad-f8ab8391ca47)    

**검색 페이지 화면**  
- 웹툰 검색을 할 수 있는 검색 페이지 입니다. 검색어에 해당하는 작가 및 작품이 전체 조회 되도록 구현하였습니다.
- 클릭 시 웹툰 페이지로 이동합니다. 
![image](https://github.com/user-attachments/assets/c62b8d49-234b-4d41-a051-a63a736e0595)     

**보관함 페이지 화면**  
- 사용자는 최근 감상한 웹툰들과 구매한 웹툰 목록을 보관함을 통해 조회할 수 있습니다.   
![image](https://github.com/user-attachments/assets/1b9c699f-1593-4e8c-b96e-5c58660dbcce)    
![image](https://github.com/user-attachments/assets/9fe52160-eade-4c9d-b26c-28ed1d157b93)    

 
**회원가입 및 로그인 화면**         
![image](https://github.com/user-attachments/assets/e253597a-95b1-4978-bd1d-7b326f77dc8d)     
![image](https://github.com/user-attachments/assets/e39ea55c-781a-4440-b448-d93ba2efdbb9)      

**마이페이지 화면**     
- 로그인 후 마이페이지 탭으로 이동하면 사용자 아이디와 포인트 잔액이 보여지고 포인트 충전, 포인트 사용 내역, 로그아웃, 회원탈퇴를 할 수 있습니다.      
![image](https://github.com/user-attachments/assets/703d663d-d814-4718-94db-bc8cdef20c31)

**포인트 사용 내역 페이지 화면**     
- 사용자는 포인트에 관한 충전 및 사용 내역을 최신순으로 조회할 수 있습니다.      
![image](https://github.com/user-attachments/assets/411da994-3fb0-4886-927b-d02e9f6b591b)     

<!--
## 👉 개선 사항
- 코코아 충전 기능을 카카오 결제 API를 연동하여 QR 단건 결제로 개선해 볼 것
-->