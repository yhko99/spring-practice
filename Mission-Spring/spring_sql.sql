create table t_board(
    no number(5) primary key
    , title varchar2(200) not null
    , writer varchar2(200) not null
    , content varchar2(4000) not null
    , view_cnt number(5) default 0
    , reg_date date  default sysdate
);

create sequence seq_t_board_no nocache;

insert into t_board(no, title, writer, content)
 values(seq_t_board_no.nextval, '처음입니다', '홍길동', '처음이네요. 잘부탁드려요');
 
insert into t_board(no, title, writer, content)
 values(seq_t_board_no.nextval, '두번째입니다', '고길동', '이빠, 처음이네요. 잘부탁드려요');
 
insert into t_board(no, title, writer, content)
 values(seq_t_board_no.nextval, '안녕하세요', '홍길순', '삼빠, 처음이네요. 잘부탁드려요'); 
 
commit;