CREATE TABLE address(
	address_id serial primary key,
	city varchar not null,
	state varchar not null,
	pincode varchar(6) not null
);

CREATE TABLE students(
	student_id serial primary key,
	roll_number int not null unique,
	age int not null check(age >0),
	name varchar not null,
	address_id int not null references address(address_id)
);


CREATE TABLE course(
	course_id serial primary key,
	course_name varchar not null,
	fees numeric check (fees>=0)
);

CREATE TABLE enrollment (
    enrollment_id serial primary key,
    student_id int not null references students(student_id) on delete cascade,
    course_id int not null references course(course_id) on delete cascade,
    unique(student_id, course_id)
);

select * from course;