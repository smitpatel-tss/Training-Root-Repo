CREATE DOMAIN contact_name AS   VARCHAR NOT NULL CHECK (length(value)>5);

CREATE TABLE mailing_list(
id SERIAL PRIMARY KEY,
first_name contact_name NOT NULL,
last_name contact_name NOT NULL,
email VARCHAR NOT NULL,
CHECK (length(first_name)>5 AND length(last_name)>5));

INSERT INTO mailing_list(first_name,last_name,email)
	VALUES
		('TSS','SWABHAV','sjdf2398@gmail.com');


CREATE TYPE address AS (area varchar(30),city varchar(30),pincode bigint);

ALTER TABLE mailing_list ADD COLUMN Address address;

insert into mailing_list(first_name,last_name,email,address)
	VALUES('divyaraj','dhaduk','tanmay@jotangia.com',('nana mava','New York',380005));

select * from mailing_list;

SELECT 
    (address).area,
    (address).city,
    (address).pincode
FROM mailing_list;

CREATE TYPE gender AS ENUM('male','female');

ALTER TABLE mailing_list
ADD COLUMN gender gender;

insert into mailing_list(first_name,last_name,email,address,gender)
	VALUES('insan_ka_name','surname','email_Ki_Id_Hai_BHaii',('Mombasa','LA',39931),'male');

select * from mailing_list;

ALTER TYPE gender
ADD VALUE 'other';

insert into mailing_list(first_name,last_name,email,address,gender)
	VALUES('insan_ka_name','surname','email_Ki_Id_Hai_BHaii',('Mombasa','LA',39931),'other');

select * from mailing_list;	


-------------------------SECTION A-------------------------------

create domain positive_number as int check(value>0);

create domain valid_email varchar(100) check(value like '%@%');

CREATE TABLE students(
	student_id serial primary key,
	student_name varchar not null,
	age positive_number,
	email valid_email
);

INSERT INTO students(student_name,age,email)
	VALUES
		('Neel',0,'emailaddress');


CREATE TYPE payment_status as enum('Pending','Completed','Failed');

CREATE TABLE payments(
	payment_id serial primary key,
	amount numeric(8,2),
	status payment_status not null
);

ALTER TYPE payment_status
ADD VALUE 'processing';

CREATE TYPE simple_address as (city VARCHAR(50),state VARCHAR(50));

CREATE TABLE customers(
	customer_id serial primary key,
	customer_name varchar(100),
	address simple_address
);

INSERT INTO customers(customer_name,address)
	VALUES
		('Prem',('rajkot','Bihar'));

SELECT (address).city,(address).state from customers;

-- Update the state for one customer.
UPDATE customers
SET address.state='tamilnadu'
where customer_id=1;
select * from customers;