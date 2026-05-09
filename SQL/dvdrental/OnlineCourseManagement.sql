CREATE TABLE STUDENT (
    student_id serial primary key,
    full_name varchar(200) not null,
    email varchar(100) unique not null,
    phone varchar(15),
    date_of_birth date not null,
    registration_date date default current_date
);

CREATE TABLE INSTRUCTOR (
    instructor_id serial primary key,
    full_name varchar(200) not null,
    email varchar(100) unique not null,
    expertise varchar(100),
    experience_years int check(experience_years >= 0)
);

CREATE TABLE CATEGORY (
    category_id serial primary key,
    category_name varchar(100) unique not null
);

CREATE TABLE COURSE (
    course_id serial primary key,
    title varchar(100) not null,
    description text,
    price numeric(10,2) not null check(price >= 0),
    duration_hours int not null check(duration_hours > 0),
    instructor_id int not null references INSTRUCTOR(instructor_id),
    category_id int not null references CATEGORY(category_id)
);

CREATE TABLE ENROLLMENT (
    enrollment_id serial primary key,
    student_id int not null references STUDENT(student_id),
    course_id int not null references COURSE(course_id),
    enrollment_date date default current_date,
    status varchar(20) not null check(status in ('ACTIVE', 'COMPLETED', 'CANCELLED')),
    unique(student_id, course_id)
);

CREATE TABLE PAYMENT (
    payment_id serial primary key,
    enrollment_id int not null references ENROLLMENT(enrollment_id),
    amount numeric(10,2) not null check(amount >= 0),
    payment_date date default current_date,
    payment_method varchar(30) not null,
    transaction_reference varchar(100) unique not null
);

CREATE TABLE ASSIGNMENT (
    assignment_id serial primary key,
    course_id int not null references COURSE(course_id),
    title varchar(200) not null,
    max_marks int not null check(max_marks > 0),
    due_date date not null
);

CREATE TABLE REVIEW (
    review_id serial primary key,
    student_id int not null references STUDENT(student_id),
    course_id int not null references COURSE(course_id),
    rating int not null check(rating between 1 and 5),
    comment text,
    review_date date default current_date,
    unique(student_id, course_id)
);



INSERT INTO STUDENT (full_name, email, phone, date_of_birth, registration_date) VALUES
('Alice Johnson', 'alice.johnson@example.com', '1234567890', '2000-05-15', '2023-01-10'),
('Bob Smith', 'bob.smith@example.com', '2345678901', '1999-08-22', '2023-02-12'),
('Charlie Davis', 'charlie.davis@example.com', '3456789012', '2001-03-30', '2023-03-05'),
('Diana Lee', 'diana.lee@example.com', '4567890123', '2000-11-20', '2023-04-01'),
('Ethan Wright', 'ethan.wright@example.com', '5678901234', '1998-12-25', '2023-01-15'),
('Fiona Green', 'fiona.green@example.com', '6789012345', '2001-06-05', '2023-02-20'),
('George Brown', 'george.brown@example.com', '7890123456', '1999-09-14', '2023-03-18'),
('Hannah White', 'hannah.white@example.com', '8901234567', '2000-07-07', '2023-04-10'),
('Ian Black', 'ian.black@example.com', '9012345678', '2001-01-01', '2023-01-25'),
('Julia Adams', 'julia.adams@example.com', '1123456789', '1998-04-16', '2023-02-28');


INSERT INTO INSTRUCTOR (full_name, email, expertise, experience_years) VALUES
('Dr. Emily Carter', 'emily.carter@example.com', 'Mathematics', 10),
('Dr. Michael Scott', 'michael.scott@example.com', 'Physics', 8),
('Dr. Sarah Parker', 'sarah.parker@example.com', 'Computer Science', 12),
('Dr. John Evans', 'john.evans@example.com', 'Chemistry', 7),
('Dr. Laura Wilson', 'laura.wilson@example.com', 'Biology', 9);



INSERT INTO CATEGORY (category_name) VALUES
('Science'),
('Mathematics'),
('Programming'),
('Arts'),
('Physics');


INSERT INTO COURSE (title, description, price, duration_hours, category_id, instructor_id) VALUES
('Calculus 101', 'Intro to Calculus', 150.00, 40, 2, 1),
('Physics Basics', 'Basic Physics Concepts', 120.00, 35, 5, 2),
('Python Programming', 'Learn Python from scratch', 200.00, 50, 3, 3),
('Organic Chemistry', 'Introduction to Organic Chemistry', 180.00, 45, 1, 4),
('Biology Fundamentals', 'Basic Biology Course', 160.00, 40, 1, 5),
('Linear Algebra', 'Matrices and Vectors', 140.00, 38, 2, 1),
('Data Structures', 'Essential CS Data Structures', 220.00, 55, 3, 3),
('Modern Art', 'Art Appreciation', 100.00, 30, 4, 5),
('Electromagnetism', 'Physics Advanced', 130.00, 42, 5, 2),
('Advanced Python', 'Python for Experts', 250.00, 60, 3, 3);


INSERT INTO ENROLLMENT (student_id, course_id, enrollment_date, status) VALUES
(1, 1, '2023-01-15', 'ACTIVE'),
(1, 2, '2023-01-16', 'ACTIVE'),
(1, 3, '2023-01-17', 'ACTIVE'),
(2, 1, '2023-02-01', 'COMPLETED'),
(2, 4, '2023-02-02', 'ACTIVE'),
(3, 3, '2023-03-05', 'ACTIVE'),
(3, 7, '2023-03-06', 'ACTIVE'),
(4, 5, '2023-04-01', 'CANCELLED'),
(5, 1, '2023-01-20', 'ACTIVE'),
(6, 2, '2023-02-25', 'COMPLETED');


INSERT INTO PAYMENT (amount, payment_date, payment_method, transaction_reference, enrollment_id) VALUES
(150.00, '2023-01-15', 'CARD', 'TXN001', 1),
(120.00, '2023-01-16', 'CARD', 'TXN002', 2),
(200.00, '2023-01-17', 'CARD', 'TXN003', 3),
(150.00, '2023-02-01', 'PAYPAL', 'TXN004', 4),
(180.00, '2023-02-02', 'CARD', 'TXN005', 5),
(200.00, '2023-03-05', 'CARD', 'TXN006', 6),
(220.00, '2023-03-06', 'CARD', 'TXN007', 7),
(160.00, '2023-04-01', 'PAYPAL', 'TXN008', 8),
(140.00, '2023-01-20', 'CARD', 'TXN009', 9),
(250.00, '2023-04-05', 'CARD', 'TXN010', 10);


INSERT INTO ASSIGNMENT (title, max_marks, due_date, course_id) VALUES
('Calculus HW1', 100, '2023-02-01', 1),
('Physics Lab', 50, '2023-02-15', 2),
('Python Project', 100, '2023-03-01', 3),
('Organic Chem HW', 80, '2023-03-20', 4),
('Biology Report', 70, '2023-04-01', 5),
('Linear Algebra Quiz', 50, '2023-02-10', 6),
('DS Assignment', 100, '2023-03-05', 7),
('Art Sketch', 40, '2023-04-15', 8),
('Electromagnetism Lab', 60, '2023-03-10', 9),
('Advanced Python Project', 100, '2023-04-20', 10);


INSERT INTO REVIEW (student_id, course_id, rating, comment, review_date) VALUES
(1, 1, 5, 'Excellent course!', '2023-02-05'),
(1, 2, 4, 'Good course', '2023-02-10'),
(1, 3, 5, 'Loved Python!', '2023-03-05'),
(2, 1, 4, 'Helpful', '2023-02-20'),
(2, 4, 3, 'Average', '2023-02-25'),
(3, 3, 5, 'Great explanations', '2023-03-10'),
(3, 7, 4, 'Challenging', '2023-03-15'),
(4, 5, 2, 'Not helpful', '2023-04-05'),
(5, 1, 3, 'Ok course', '2023-03-20'),
(6, 2, 5, 'Excellent!', '2023-04-25');



----------------------------------QUERIES-------------------------------

-- Total revenue per course
SELECT 
c.title,sum(p.amount)
FROM
PAYMENT p join ENROLLMENT using(enrollment_id)
join COURSE c using(course_id)
group by c.course_id;

-- Students per category
SELECT 
cat.category_name,
count(distinct e.student_id)
FROM
CATEGORY cat
join COURSE using(category_id)
join ENROLLMENT e using(course_id)
group by cat.category_id;


-- Instructor course count
SELECT 
i.full_name,
count(c.course_id)
FROM
INSTRUCTOR i
join COURSE c using(instructor_id)
group by i.instructor_id;


-- Courses with highest rating
SELECT 
c.title,
avg(r.rating) average_rating
FROM
COURSE c
join ENROLLMENT using(course_id)
join REVIEW r using(course_id)
group by c.course_id
order by average_rating desc
limit 1;

-- Students enrolled in more than 2 courses
SELECT 
s.full_name,
count(e.course_id)
FROM
STUDENT s
join ENROLLMENT e using(student_id)
group by s.student_id
having count(e.course_id) > 2;