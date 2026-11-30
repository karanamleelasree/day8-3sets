create database college_db;
create table students(student_id int primary key,
student_name varchar(100),age int,department varchar(50),marks int);
insert into values students(101,"sai",19,"CSE",100);
select * from students where marks>75;
update students set marks = 100 where id =101;