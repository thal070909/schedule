# 일정 관리 앱 백엔드 서버 만들기

## 프로젝트 소개
Spring Boot를 이용하여 일정(Schedule)을 생성, 조회, 수정, 삭제(CRUD)할 수 있는 REST API 서버입니다.

## 스택
* **Language:** Java 17
* **Framework:** Spring Boot
* **Database:** MySQL
* **ORM:** Spring Data JPA

## ERD 
<img width="370" height="232" alt="화면 캡처 2026-07-01 112216" src="https://github.com/user-attachments/assets/38375f58-d0ac-4646-a176-6324edf818cb" />

## API 명세서

| 기능 | Method | URL | Request 내용 (Body / Query) | Response 상태 |
| :--- | :---: | :--- | :--- | :---: |
| **일정 생성** | `POST` | `/api/schedules` | `title`, `content`, `author`, `password` | 200 OK |
| **전체 일정 조회** | `GET` | `/api/schedules` | `author` (선택) | 200 OK |
| **단건 일정 조회** | `GET` | `/api/schedules/{id}` | Path Variable: `id` | 200 OK |
| **일정 수정** | `PUT` | `/api/schedules/{id}` | Path: `id` / Body: `title`, `author`, `password` | 200 OK |
| **일정 삭제** | `DELETE`| `/api/schedules/{id}` | Path: `id` / Body: `password` | 200 OK |
