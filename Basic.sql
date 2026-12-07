-- DDL	Data Definition Languages

-- Table creation with the contrains

CREATE TABLE  user
(

    id INT PRIMERY KEY,
    name varchar(30) not null
    email varchar(30) NOT NULL,
	city varchar(30) NOT NULL,
	age int CHECK(age >=19)
	pincode int

)

CREATE TABLE ORDERS (
        id INT PRIMERY KEY,
        customer_id int not null,
        amount Decimal (10,7),
        paid Boolean Default FALSE,
        order_date DATE ,
        FOREIGN KEY (customer_id) REFERENCES user(id)
)


-- ALTER command - (used for the Add , remove, rename the column name )

ALTER TABLE user ADD Country varchar(30);  -- add colums

ALTER TABLE user DROP COLUMN city ;  -- drop column

ALTER TABLE user RENAME COLUMN name TO full_name ;


-- TRUNCATE (remove the all table data )
TRUNCATE TABLE user;  -- keep the defination and row 

DROP TABLE user ;  -- delete the row and table structure also 



-- DML Data Manipulation

-- INSERT = add a new toy. UPDATE = repaint a toy. DELETE = take a toy out.


-- INSERT
INSERT INTO user (id , name , email, city, age, pincode)
VALUES (1,'neerajkhalkar@gmail,com'. 'Riya', 'Mumbai', 23, 323232);



-- UPDATE 

UPDATE TABLE user 
set name = 'riya & neeraj'
where id = 1;

 -- DELETE 
DELETE from user WHERE id = 1;


-- NOTE THAT USE EVERY TIME USE THE WHERE WITH THE UPDATE AND DELETE


-- DQL	Data Query -- Reading the data

-- Just looking through the window. You don't touch or change anything.


SELECT * FROM USER;



-- TCL: COMMIT and ROLLBACK

-- COMMIT - its like the PEN - once right can't erase. 
-- ROLLBACK - ITS like the pencil 


BEGIN;

UPDATE TABLE user set name = 'vikas' where id = 2;

update table user se t name = 'sham' where id = 3;

COMMIT;


-- if somethings went wroung instread;

ROLLBACK;

--A transaction = a group of statements that succeed or fail together (the A in ACID: Atomicity).
-- SAVEPOINT lets you roll back to a midpoint.
-- After COMMIT, you can't ROLLBACK.



