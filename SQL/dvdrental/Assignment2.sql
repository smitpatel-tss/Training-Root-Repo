-- 1. Show film ratings with average film length greater than 115 minutes.
select
	rating,avg(length)
from film
group by rating
having avg(length)>115;

-- 2. Display months (from payment_date) with total revenue greater than 5000.
select
	extract(month from payment_date) payment_month,sum(amount)
from payment
group by payment_month
having sum(amount)>5000;

-- 3. Show top 5 customers by total payment.
select
c.first_name,sum(p.amount) total_amount
from
customer c join payment p
using(customer_id)
group by c.customer_id
order by total_amount desc
limit 5;

-- 4. Show customers who rented films in more than 15 different categories.
select
c.first_name,count(distinct fc.category_id)
from film_category fc join film f using(film_id)
join inventory i using(film_id)
join rental r using(inventory_id)
join customer c using(customer_id)
group by c.customer_id
having count(distinct fc.category_id)>15;


-- 5. Show customers who never made any payment.
select
*
from customer c left join payment p using(customer_id)
where p.customer_id is null;

-- 6. Display films that were never rented.
select 
f.*
from film f left join inventory i using(film_id)
left join rental r using(inventory_id)
where r.rental_id is null;

-- 7. Display films with total rental count greater than 10 ordered by rental count.
select
f.title,count(r.rental_id) total_rental_count
from film f join inventory i using(film_id)
join rental r using(inventory_id)
group by f.film_id
having count(r.rental_id)>10
order by total_rental_count;

-- 8. Display category with highest total revenue.
select 
c.category_id,c.name,sum(p.amount) total_revenue
from category c join film_category fc using(category_id)
join film f using(film_id)
join inventory i using(film_id)
join rental r using(inventory_id)
join payment p using(rental_id)
group by c.category_id
order by total_revenue desc
limit 1;

-- 9. Show top 3 most rented films.
select
f.title,count(r.rental_id) total_rental_count
from film f join inventory i using(film_id)
join rental r using(inventory_id)
group by f.film_id
order by total_rental_count desc
limit 3;

-- 10. Display customers who rented films only from category 'Action'.
select
 c.*
from category ct join film_category fc using(category_id)
join film f using(film_id)
join inventory i using(film_id)
join rental r using(inventory_id)
join customer c using(customer_id)
group by c.customer_id
having  count(distinct ct.category_id)=1 and max(ct.name)='Action';

-- 11. Display cities where total payment revenue is greater than 10,000.
select
c.city
from city c join address using(city_id)
join customer cs using (address_id) join payment p using(customer_id)
group by c.city_id
having sum(p.amount)>10000;

-- 12. Show film titles, category, total rentals and total revenue per film.
select
f.title,c.name,count(r.rental_id) as total_rentals,sum(p.amount) as total_revenue
from category c join film_category fc using(category_id)
join film f using(film_id)
join inventory i using(film_id)
join rental r using(inventory_id)
join payment p using(rental_id)
group by f.film_id,c.name
order by total_revenue;

-- 13. Display customers, city, total rentals, total payment ordered by highest revenue.
select 
c.*,ci.city,count(r.rental_id),sum(p.amount) revenue
from rental r join
payment p using(customer_id)
join customer c using(customer_id)
join address a using (address_id) join city ci using(city_id)
group by c.customer_id,ci.city_id
order by revenue desc;

-----------------------------DDL--------------------------------------
-- ▶Use the SELECT INTO statement to create a new table called film_r with
-- film_id, title and rental_rate that contains films with the rating R and rental duration 5 days from the film table.

SELECT
 	film_id,title,rental_rate
INTO TABLE new_table
	FROM film
WHERE rating='R' and rental_duration=5


SELECT * FROM new_table;


SELECT
 	*
INTO TEMP TABLE short_film
	FROM film
WHERE length<60;

SELECT * FROM short_film;


CREATE TABLE IF NOT EXISTS film_rating(rating,rating_count)
	AS
	SELECT rating,COUNT(film_id)
FROM film
	GROUP BY rating;


SELECT * FROM film_rating;


Create table if not exists film_rating_P
as select rating, count(film_id) from film
where rating::text like 'P%'
group by rating;

select * from film_rating_P;


CREATE SEQUENCE IF NOT EXISTS mySequence
	AS INT
	INCREMENT BY 5
	START WITH 100;

SELECT NEXTVAL('mySequence');

CREATE SEQUENCE IF NOT EXISTS mySequence2
	AS INT
	INCREMENT BY 5
	MINVALUE 10
	MAXVALUE 100
	CYCLE
	START WITH 10;

SELECT NEXTVAL('mySequence2');

-- find out all films that have been rented more than average times of all films
SELECT
f.title,count(r.rental_id)
from 
film f join inventory i using(film_id)
join rental r using(inventory_id)
group by f.film_id,f.title
having count(r.rental_id)>
(
SELECT AVG(rental_count)
FROM (
    SELECT COUNT(r.rental_id) AS rental_count
    FROM film f
    JOIN inventory i USING (film_id)
    JOIN rental r USING (inventory_id)
    GROUP BY f.film_id
	)t
);


-- Display films whose rental rate is higher than the average rental rate of all films.
SELECT * FROM film
where rental_rate>(
select avg(rental_rate)
from film
);

-- Show customers whose total payment is greater than the average total payment of all customers.
SELECT
c.*,sum(p.amount)
from customer c join payment p using(customer_id)
group by c.customer_id
having sum(p.amount)>(
select avg(total_payment) from(
select sum(p.amount) as total_payment
from customer c join payment p using(customer_id)
group by c.customer_id
)t
);


SELECT title,rental_rate
from film
where
rental_rate<(
select avg(rental_rate) from film
)
order by rental_rate desc;

select avg(rental_rate) from film;

SELECT title,film_id
from film
where film_id in (
select film_id
from category join film_category using(category_id)
where name='Action'
)
order by film_id;

--customers who live in postal code 52137
select
c.* from customer c join address a using(address_id)
where a.postal_code='52137';

select film_id,title,length,rating
from film f
where length>(
select avg(length)
from film
where rating=f.rating
);

-- Find out all films having length greater than average length of all films
select film_id,title,length,rating
from film f
where f.length>(
select avg(length)
from film
);

--show payments that are greater than customers avg payment
select p.* from payment p
where p.amount>(
select avg(amount) from payment pp where p.customer_id=pp.customer_id
);

explain analyze(select p.* from payment p
where p.amount>(
select avg(amount) from payment pp where p.customer_id=pp.customer_id
));

explain analyze(select p.* from payment p
where p.amount>(
select avg(amount) from payment pp
));

SELECT first_name,last_name
FROM customer c
WHERE EXISTS(
SELECT 1 FROM payment p
WHERE p.customer_id=c.customer_id AND amount>11
);

SELECT first_name,last_name
FROM customer c
WHERE NOT EXISTS(
SELECT 1 FROM payment p
WHERE p.customer_id=c.customer_id AND amount>11
);

SELECT first_name,last_name
FROM customer
WHERE EXISTS(
SELECT NULL
)
ORDER BY first_name,last_name;

SELECT title
FROM film f
WHERE NOT EXISTS(
SELECT 1 FROM 
inventory i join rental r using(inventory_id)
WHERE i.film_id=f.film_id
);

-- Show customers who have never made any payment.
select c.*
from customer c
where
not exists(
select 1 from payment p where p.customer_id=c.customer_id
);

-- Display films that have never been rented.

SELECT title
FROM film f
WHERE NOT EXISTS(
SELECT 1 FROM 
inventory i join rental r using(inventory_id)
WHERE i.film_id=f.film_id
);

-- Show actors who have never acted in a film with rating 'R'.
select a.* from actor a
where not exists(
select 1 from film_actor fa join film f using(film_id) where f.rating='R' and fa.actor_id=a.actor_id
);

SELECT first_name, last_name
FROM (
SELECT first_name, last_name, customer_id, SUM(amount) AS total
FROM customer
INNER JOIN payment USING(customer_id)
GROUP BY customer_id
) AS partquery
ORDER BY total
LIMIT 5;

-- maximum rental count from any customer
SELECT max(t.rental_count)
from (
select count(*) as rental_count from rental group by customer_id
)t;

--calculate avg film replacement cost by category
select t.category_name,t.avg_cost
from (
select c.name as category_name,avg(replacement_cost) as avg_cost
from category c join film_category fc using(category_id)
join film f using(film_id)
group by c.category_id
)t;

-- Display each customer along with their total payment amount (using subquery in SELECT instead of JOIN).
select c.first_name||' '||c.last_name as customer_name,
(
select sum(amount)  from payment p
where c.customer_id=p.customer_id
) as total_payment
from customer c;

-- Display each film along with the number of times it has been rented.
select f.title , (
select count(*)
from inventory i join rental r using(inventory_id)
where f.film_id=i.film_id
) as number_of_rentals
from film f
order by number_of_rentals desc;

CREATE FUNCTION PaymentByCustomer(cust_id int)
RETURNS numeric
LANGUAGE plpgsql
AS $$
DECLARE
    totalPayment numeric;
BEGIN
    SELECT SUM(amount)
    INTO totalPayment
    FROM payment
    WHERE customer_id = cust_id;

    RETURN totalPayment;
END;
$$;

select * from PaymentByCustomer(2);

select PaymentByCustomer(cust_id:=1)

--find out total number of times film having a film_id was rented

CREATE FUNCTION totalRental(filmId int)
RETURNS int
LANGUAGE plpgsql
AS $$
DECLARE
	total_rentals int;
BEGIN
	SELECT count(rental_id) into total_rentals
	from inventory join rental using(inventory_id)
	group by film_id
	having film_id=filmId;

	return total_rentals;
end;
$$;

select totalRental(filmId :=1)

CREATE FUNCTION totalRentalShort(filmId int)
RETURNS int
LANGUAGE plpgsql
AS $$	
BEGIN
	return( select count(rental_id)
	from inventory join rental using(inventory_id)
	group by film_id
	having film_id=filmId);
end;
$$;

select totalRentalShort(filmId :=1)

--find out the total number of time film having a film_id was rented, if its >10 return highly rented film else 
--return film rented very less 

CREATE OR REPLACE FUNCTION totalRentalQuentity(filmId int,threshold int)
RETURNS varchar
LANGUAGE plpgsql
AS $$
DECLARE
	total_rental int;
BEGIN
	SELECT count(rental_id) into total_rental
	from inventory join rental using(inventory_id)
	where film_id = filmId;
	
	if threshold<total_rental then
		return 'Highly Rented';
	else
		return 'Less Rented';
	end if;
end;
$$;

select totalRentalQuentity(1,10);

-- Find out the total rental of films by a customer - and give the status to the customer as VIP
-- if films rented > 30 -> VIP, if its is upto 10  status is -> Regular , else status -> New

CREATE FUNCTION customerStatus(c_id int)
RETURNS text
LANGUAGE plpgsql
AS $$
DECLARE
	totalRental int;
BEGIN
	SELECT COUNT(rental_id) into totalRental
	FROM rental
	WHERE customer_id=c_id;

	IF totalRental > 30 THEN
		return 'VIP';
	ELSIF totalRental BETWEEN 10 and 30 THEN
		RETURN 'Regular';
	ELSE
		RETURN 'New';
	END IF;
END;
$$;

select customerStatus(1)

CREATE FUNCTION fact(num int)
returns int
language plpgsql
as $$
declare
	ans int=1;
begin
	loop
		if num=1 then
			exit;
		
		end if;
		ans=ans*(num);
		num=num-1;
	end loop;
	return ans;
end;
$$
		
select fact(5)

CREATE OR REPLACE FUNCTION categoryPrinter(cat_id int)
returns void
language plpgsql
as $$
declare
	f Record;
begin
	for f in select * from
	film_category join film using (film_id) where category_id=cat_id
	loop
		raise notice '% (%mins)',f.title,f.length;
	end loop;
end;
$$

select categoryPrinter(2)


CREATE OR REPLACE FUNCTION returnTable(cat_id int)
returns TABLE(
	film_title varchar,
	category_name varchar
)
language plpgsql
as $$
begin
	return query
		select f.title as film_title,c.name as category_name from film f join film_category using (film_id)
		join category c using (category_id)
		where c.category_id=cat_id;

end;
$$

select film_title,category_name from returnTable(2);

create or replace function getFilmData(len int)
returns void
language plpgsql
as $$ 
declare 
	film_cursor cursor for select title, release_year from film
		where length > len order by length;
	film_record record;
begin
	open film_cursor;
	loop
		fetch next from film_cursor into film_record;
		exit when not found;

		raise notice '% is recorded in %',film_record.title,film_record.release_year;
	end loop;
	close film_cursor;
end;
$$;

select getFilmData(80);

create or replace function getFilmData_table(len int)
returns table(title varchar, release_year int)
language plpgsql
as $$ 
declare 
	film_cursor cursor for select f.title, f.release_year from film as f
		where length > len order by length;
	film_record record;
begin
	open film_cursor;
	loop
		fetch next from film_cursor into film_record;
		exit when not found;

		raise notice '% is recorded in %',film_record.title,film_record.release_year;

		title=film_record.title;
		release_year=film_record.release_year;
		return next;
	end loop;
	close film_cursor;
end;
$$;

select * from getFilmData_table(80);

create or replace function getFilmData_table_date(len int)
returns table(title varchar, release_year int, num_of_year int)
language plpgsql
as $$ 
declare 
	film_cursor cursor for select f.title, f.release_year from film as f
		where length > len order by length;
	film_record record;
	current_year int := EXTRACT(YEAR FROM CURRENT_DATE);
begin
	open film_cursor;
	loop
		fetch next from film_cursor into film_record;
		exit when not found;

		raise notice '% is recorded in %',film_record.title,film_record.release_year;

		title=film_record.title;
		release_year=film_record.release_year;
		num_of_year= current_year - release_year;

		return next;
	end loop;
	close film_cursor;
end;
$$;

select * from getFilmData_table_date(80);

create or replace function demoImplicitCursor()
returns void
language plpgsql
as $$ 
declare
	rec record;
	v_Count int:=0;
begin
	for rec in select title from film limit 5
	loop
		v_count:=v_count+1;
		raise notice 'Row% -> %',v_count,rec.title;
	end loop;
end;
$$;

select demoImplicitCursor()

DO $$
DECLARE
    rec RECORD;
BEGIN
    FOR rec IN SELECT title FROM film LOOP
        RAISE NOTICE ' Name: %',  rec.title;
    END LOOP;
END $$;

DO $$
DECLARE
	film_name TEXT;
BEGIN
	SELECT title INTO film_name
	FROM film WHERE title LIKE 'A%';

	RAISE NOTICE 'Title with A: %',film_name;
END;
$$


--------------------------------------------------------------------
--ASSIGNMENT 5/3
-- get_customer_rental_summary(p_customer_id INT)
-- The function should:
-- Accept customer_id as input.
-- Use a cursor to fetch all rentals for that customer.
-- For each rental:
-- Display
-- Rental ID
-- Film Title
-- Rental Date
-- Return Date
-- Calculate and return:
-- Total Rentals
-- Total Amount Paid

create or replace function get_customer_rental_summary(p_customer_id INT)
returns table(
	 total_rental int,
	total_amount numeric
)
language plpgsql
as $$ 
declare 
	customer_cursor cursor for select r.rental_id,f.title, r.rental_date,r.return_date,p.amount
	from film f join inventory i using(film_id) join rental r using(inventory_id) left join payment p
	using(rental_id)
	where r.customer_id=p_customer_id;
	film_record record;
	
	
begin
	total_rental :=0;
	total_amount :=0;
	open customer_cursor;
	loop
		fetch customer_cursor into film_record;
		exit when not found;

		raise notice 'RentalId:% , FilmTitle:% , RentalDate:% , ReturnDate:%',
		film_record.rental_id,film_record.title,film_record.rental_date,film_record.return_date;

		total_rental:=total_rental+1;
		total_amount:=total_amount+COALESCE(film_record.amount,0);
		
	end loop;
	close customer_cursor;
	return next;
end;
$$;

select total_rental,total_amount from get_customer_rental_summary(1);


-- Create a function that loops through rentals and finds overdue movies.
-- Task
-- Create a function:
-- get_overdue_rentals(p_days INT)

-- The function should:
-- Accept number of days as input.
-- Use a cursor to retrieve rentals where:
-- return_date IS NULL
-- For each record:
-- Calculate how many days the movie has been rented

create or replace function get_overdue_rentals(p_days INT)
returns table(
	 total_rental_days int,
	f_id int
)
language plpgsql
as $$ 
declare 
	customer_cursor cursor for select (CURRENT_DATE - r.rental_date::date) as rental_days ,f.film_id  
	from film f join inventory i using(film_id) join rental r using(inventory_id)
	where (CURRENT_DATE - r.rental_date::date)>p_days and r.return_date is null;
	film_record record;
begin
	
	open customer_cursor;
	loop
		fetch customer_cursor into film_record;
		exit when not found;
		total_rental_days:=film_record.rental_days;
		f_id:=film_record.film_id;
		return next;
	end loop;
	close customer_cursor;
	
end;
$$;

select total_rental_days,f_id from get_overdue_rentals(7400);

-- ASSIGNMENTS – Transactions with Stored Procedure
-- Create a stored procedure that performs a DVD rental transaction.
-- Start transaction
-- Check if a film copy is available
-- Insert a record into rental
-- Update the inventory status
-- Commit transaction
-- If inventory not available → rollback.
 
CREATE OR REPLACE PROCEDURE transaction_procedure(f_id int,c_id int,staffId int)
LANGUAGE plpgsql
AS $$
DECLARE
	available_record record;
BEGIN
	select i.inventory_id into available_record  from inventory i
	left join rental r 
		ON i.inventory_id = r.inventory_id
        AND r.return_date IS NOT NULL
	where r.return_date is not null and i.film_id=f_id
	limit 1;
	
	if available_record is null then
		raise notice 'Film Copy Not Available.';
		rollback;
		return;
	end if;

	insert into rental(inventory_id,rental_date,customer_id,staff_id)
	values(available_record.inventory_id,CURRENT_DATE,c_id,staffId);

	UPDATE inventory
	set last_update=CURRENT_DATE
	WHERE inventory_id=available_record.inventory_id;

	COMMIT;
	raise notice 'Rental Successful';

END;
$$;

call transaction_procedure(10,5,1);


-- Use SAVEPOINT and ROLLBACK TO SAVEPOINT.
-- Start transaction
-- Update return_date in rental
-- Create SAVEPOINT payment_step
-- Insert payment into payment
-- If payment fails → rollback to savepoint
-- Commit transaction

-- Generate report + transactional logging.
-- Start transaction
-- Insert report metadata into report_log
-- Generate report showing
-- film title
-- number of rentals
-- total revenue
-- Commit transaction



