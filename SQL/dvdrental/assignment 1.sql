select * from actor;

select first_name,last_name from actor;

select first_name||' '||last_name full_name from actor;

select now();

select first_name||' '||last_name full_name from actor order by full_name;

select first_name||' '||last_name full_name from actor order by first_name,last_name;

select first_name||' '||last_name full_name from actor order by first_name desc , last_name

select * from rental

select distinct customer_id from rental

select * from rental where customer_id=184

select * from rental where rental_date >='2005-05-01' and rental_date<='2005-06-01'

select * from rental where rental_date between '2005-05-01' and '2005-06-01'

select * from rental where rental_date between '2005-05-01' and '2005-06-01' order by customer_id

select * from rental where customer_id in(184,185,195) order by customer_id

select * from rental where customer_id not in(184,185,195)

select * from customer where first_name='Jamie'

select * from customer where first_name='Jamie' and last_name='Rice'

select * from customer where first_name='Rodriguez' or last_name='Adam'

select * from customer where first_name like 'An%'

select * from customer where first_name like '%an'

select * from customer where first_name like 'A__'

select * from customer where length(first_name) between 3 and 7 and first_name  like 'A%'

select * from customer where create_date between '2006-01-01' and '2006-06-30'

select * from customer where create_date between '2006-01-01' and '2006-06-30' and address_id>20

-- Find customers who belong to store 1 or store 2 and have an email address.
select * from customer where store_id=1 or store_id=2 and email is not null

--Find customers whose: First name starts with ‘M’, Length of first name is between 4 and 6, And they are active.
select * from customer where first_name like 'M%' and length(first_name) between 4 and 6

-- Find customers who :Do NOT have an email address, Belong to store 1, And are active'.
select * from customer where email is null and store_id=1 and active=1

select * from customer where email is not null and store_id not in(1,2,3)

select 1=1 as result --true

SELECT true AND false AS result; --false

SELECT false AND false AS result; --false

SELECT false AND null AS result; --false

SELECT null AND null AS result; --null


SELECT true OR false AS result; --true

SELECT false OR false AS result; --false

SELECT false OR null AS result; --null

SELECT null OR null AS result; --null

-- select * from customer order by create_date desc limit 1

select * from customer order by create_date desc  limit 1 offset 0

-- Find the first five films sorted by film_id
select * from film order by film_id limit 5

-- Retrieve 4 films starting from the fourth one ordered by film_id
select * from film order by film_id offset 3 limit 4

-- Retrieve the top 10 most expensive films by rental rate
select * from film order by rental_rate desc limit 10

select film_id, title from film order by film_id fetch first 10 row only

select c.first_name,c.last_name, r.rental_id from customer c inner join rental r on c.customer_id=r.customer_id

select c.first_name,c.last_name, r.rental_id from customer c left join rental r on c.customer_id=r.customer_id where r.customer_id is null

select distinct customer_id from rental

-- Show films with rental_rate between 0.99 and 2.99 along with language name.
select * from film f join language l on f.language_id=l.language_id where rental_rate between 0.99 and 2.99

-- Display rentals between '2005-05-01' and '2005-05-31' with customer name ordered by rental_date.
select * from
rental r inner join customer c
on r.customer_id=c.customer_id
where rental_date
between '2005-05-01' and '2005-05-31'
order by r.rental_date


------------------ASSIGNMENT------------

-- 1 Display customer first name, last name and city.
-- (Tables: customer, address, city)

select c.first_name,c.last_name,city.city
from customer c inner join address a
on c.address_id=a.address_id
inner join city
on a.city_id=city.city_id

-- 2 Show film title and category name ordered by category.
-- (Tables: film, film_category, category)

select f.title,c.name from film f
inner join film_category fc
on f.film_id=fc.film_id
inner join category c
on fc.category_id=c.category_id
order by c


-- 3 Display customer name and payment amount where amount between 5 and 10 ordered by amount descending.
select c.first_name||' '||c.last_name,p.amount from customer c
inner join payment p
on c.customer_id=p.customer_id
where amount between 5 and 10
order by amount desc


-- 4 Show films where rating IN ('PG','R') with category name ordered by rating.

select f.title,c.name,f.rating
from film f inner join film_category fc
on f.film_id=fc.film_id
inner join category c on fc.category_id=c.category_id
where f.rating in('PG','R')
order by f.rating

-- 5 Display customer name and total number of rentals (use GROUP BY).
select c.first_name,count(c.customer_id)
from customer c inner join rental r
on c.customer_id=r.customer_id
group by c.customer_id

-- OR
select c.first_name,count(c.customer_id)
from customer c inner join rental r
using(customer_id)
group by c.customer_id

-- 6 Show category name and total number of films in each category ordered by total descending.
select c.name,count(fc.film_id) as total
from category c inner join film_category fc
on c.category_id=fc.film_id
group by c.category_id
order by total desc

-- OR
select c.name,count(fc.film_id) as total
from category c inner join film_category fc
using(category_id)
group by c.category_id
order by total desc

-- 7 Show distinct customer_ids from payment where amount IN (5,7,9).
select distinct customer_id
from payment where amount in(5,7,9)

-- 8 Display distinct film lengths where rating IN ('PG','G').
select distinct length
from film
where rating IN ('PG','G')

-- 9 Show distinct districts where city_id IN (1,2,3,4)
select distinct a.district
from city c join address a
on c.city_id=a.city_id
where a.city_id in(1,2,3,4)

-- 10 Show distinct payment amounts where amount between 2 and 8 AND staff_id IN (1,2) ordered descending.
select distinct p.amount
from payment p join staff s
on p.staff_id=s.staff_id
where p.amount between 2 and 8
and
p.staff_id in(1,2)

-- 11 Display distinct film lengths where length between 80 and 120 AND rating IN ('PG-13','R') ordered by length.
select distinct length from film
where length between 80 and 120
and
rating in('PG-13','R')
order by length

-- 12 Show distinct customer_ids where customer_id between 50 and 150 AND store_id IN (1,2).
select distinct customer_id 
from customer 
where customer_id between 50 and 150
and
store_id in(1,2)

-- 13 Display distinct districts where city_id between 1 and 100 ordered alphabetically.
select distinct district from address
where city_id between 1 and 100
order by district

-- 14 Display films where length between 60 and 80 OR rating = 'PG' ordered by length.
select title from film
where length between 60 and 80
or
rating='PG'
order by length

-- 15 Show payments where amount between 2 and 4 OR customer_id = 10 ordered by amount descending.
select * from payment
where amount between 2 and 4
or
customer_id=10
order by amount desc

-- 16 Display rentals between two dates OR staff_id = 1 ordered by rental_date
select * from rental
where rental_date between '2005-05-01' and '2005-06-01'
or
staff_id=1
order by rental_date

-- 17 Show films where replacement_cost between 15 and 20 OR rental_rate = 0.99.
select * from film
where 
replacement_cost between 10 and 20
or
rental_rate=0.99

-- 18 Display actors whose last_name between 'A' and 'F' OR first_name IN ('JOHN','MIKE').
select * from actor
where last_name
between 'A' and 'F'
or
first_name in('JOHN','MIKE')

-----------
-- find out film which has not been yet rented
select * from film f
left join inventory i using (film_id)
left join rental r using(inventory_id)
where r.inventory_id is null

select count(customer_id) as num_of_customer from customer

select avg(amount) from payment

select sum(amount) from payment

select min(amount) from payment

select max(amount) from payment

select count(distinct amount) from payment

-- find out total payment made by each customer

select customer_id,sum(amount) as total from payment
group by customer_id
order by total desc

select c.first_name,avg(p.amount) as total from customer c join payment p using(customer_id)
group by c.customer_id


-- Show category name and total number of films in each category ordered by total descending.
select c.name,count(f.*) total
from film f join film_category fc
using(film_id)
join category c using(category_id)
join inventory using(film_id)
join rental using (inventory_id)
group by c.name
order by total desc
 
-- Display city name and number of customers in each city.
select ci.city,count(c.customer_id) number_of_custome
from customer c join address a using(address_id)
join city ci using (city_id)
group by ci.city
 
-- Show staff name and total payment amount handled by each staff member
select s.first_name,sum(p.amount)
from staff s join payment p using(staff_id)
group by s.staff_id

-- number of films rented
select
f.title,
count(f.film_id) total_rented
from
film f join inventory i
using(film_id)
join rental
using(inventory_id)
group by f.title
having count(f.film_id)>10
order by total_rented desc

-- Display customer names who made more than 30 rentals.
select c.first_name,count(r.rental_id) total_rental
from rental r join customer c using(customer_id)
group by c.customer_id
having count(r.rental_id)>30

-- Show categories having more than 60 films.
select
c.name,count(fc.*)
from category c join film_category fc using(category_id)
group by c.category_id
having count(fc.*)>60

-- Display films with average rental rate per rating  greater than 2.
select
rating,avg(rental_rate) from film
group by rating
having avg(rental_rate) >2

-- Show customers whose total payment is between 100 and 200.
select 
customer.first_name,sum(amount)
from
customer join payment using(customer_id)
group by customer_id
having sum(amount) between 100 and 200

-- category is rented how many times
select 
c.name,count(rental_id) total_rentals
from category c join film_category using(category_id) 
	join film f using(film_id)
	join inventory i
	using(film_id)
	join rental
	using(inventory_id)
group by c.category_id
order by total_rentals desc

