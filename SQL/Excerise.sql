 
 -- sections - Comparison Q1–4
 --- 1 People with salary above 70000
SELECT * from users where salary > 70000;

--- 2 People with salary 40000 or less
SELECT * from users where salary <= 40000;

----3 People whose city is not Pune. How many rows, and who is missing?
-- need to check the people from the table and subtract also people whose location is null
-- basically need to add the null values
SELECT  count(*) from users where city <> 'Pune' OR city IS NULL;


-- 4 People with pincode greater than 600000
select pincode from users where pincode < 600000;


-- Logical Q5–9
-- 5 IT people earning more than 50000
select * from users where dept = 'IT'AND salary > 50000;


-- 6 People in HR or Sales
select * from users where dept in ('HR', 'SALES');
SELECT * FROM users 
WHERE dept = 'HR' OR dept = 'SALES';

-- 7 People in Pune who are not in IT (use NOT)
select * from users where city = 'Pune'and dept <> 'IT';
select * from users where city = 'Pune'and NOT dept = 'IT';

--- 8 IT or Finance people earning at least 60000
select * from users where dept in ('IT', 'Finance') AND salary >= 60000;  
select * from users  WHERE (dept = 'IT' OR dept = 'Finance') AND salary >= 60000 ; 


-- //2. Which condition executes first?
-- //SQL follows this precedence:
-- Operator	Precedence
-- NOT	1 (Higher)
-- AND	2
-- OR	3 (Lower)

--9 Precedence: what does dept='Sales' OR dept='HR' AND salary > 50000 return?
-- AND runs first, so it means Sales, or (HR and salary above 50000).
-- 6 rows: Karan, Pooja, Ritu, Sana, Priya, Tanvi


-- List – IN / NOT IN Q10–13


-- 10 People in HR or Admin, using IN
select * from users where dept in ('HR', 'Admin');


--  11 People living in Delhi, Surat or Kochi
select * from users where city in ('Delhi', 'Surat','Kochi') ;

-- 12People not in IT, HR or Sales
select * from users where city not in ('Delhi', 'Surat','Kochi') ;


-- 13 NULL trap: city NOT IN ('Pune','Mumbai','Delhi'). How many rows? How do you get Manoj too?
-- NULL trap: city NOT IN ('Pune','Mumbai','Delhi'). How many rows? How do you get Manoj too?
select * from users where city not in ('Pune','Mumbai','Delhi') OR city IS NULL;



-- Range – BETWEEN Q14–17

-- 14 Salary from 50000 to 70000 (inclusive)
select * from users  where salary between  500000 AND  600000;


-- 15 Salary outside 40000–60000 (NOT BETWEEN)
select * from users  where salary  NOT between  500000 AND  600000;


-- 16 Pune-area pincodes: 411000 to 411999

select * from users where city = 'Pune'and  pincode between  411000 AND  411999;


-- 17 IT people with salary between 40000 and 55000

select * from users  where dept = 'IT' AND salary between  50000 AND  60000;






-- Pattern – LIKE Q18–22

-- The LIKE operator searches for a specific text pattern in a column using wildcards:
-- • % (Percent Sign): Matches zero, one, or multiple characters. Putting % before 'h' ('%h') tells the database to match any sequence of characters as long as 'h' is the very last character (e.g., Sarah, Noah, h).
-- • _ (Underscore): Matches exactly one single character.

-- Common LIKE Patterns

-- You can adjust where you place the wildcards depending on what you want to match:

-- Pattern	What It Matches	Example Matches
-- LIKE '%h'	Ends with "h"	Sarah, Noah, Joseph
-- LIKE 'h%'	Starts with "h"	Hannah, Henry, h
-- LIKE '%h%'	Contains "h" anywhere	John, Sarah, Michael
-- LIKE '_h%'	Has "h" as the second character	Chris, Ahmed, Rhea
-- LIKE '____'	Exactly 4 characters long	John, Sara, Alex




-- 18Names ending with h
select * from users where name LIKE '%h';

select * from users where name LIKE 'h%';


select * from users where name LIKE '%h%';

select * from users where name LIKE '_h%';

select * from users where name LIKE '____';


-- 19Names starting with A
-- 20Emails that are not on @mail.com
-- 21Last names starting with S
-- 22Five-letter names that end with a (use _)


-- Missing values – IS NULL Q23–26
-- 23People with no address

select * from users where address is null;
-- 24 People with both city and salary present
select * from users where city is not null and salary is not null;

-- 25People with missing salary or salary below 35000

select * from users where salary is null OR salary <=35000;
-- 26 Why do COUNT(*) and COUNT(salary) give different numbers?


-- Subquery – IN (SELECT) / EXISTS Q27–30
-- 27 The highest-paid person (scalar subquery)

 select name , salary from users where salary =  (SELECT MAX(salary) FROM users);


-- 28Everyone in a department where someone earns above 85000
-- 29Non-Sales people who live in a city where a Sales person lives
-- 30Top earner of each department using NOT EXISTS. What goes wrong with NULL salaries?