select * from Accounts;

BEGIN;
	INSERT INTO  Accounts(name,balance)
	VALUES('Chiku',150);

	SAVEPOINT state1;

	UPDATE Accounts SET Balance=4000 WHERE name='Chiku';
	INSERT INTO Accounts(name,balance) VALUES('Jack',2000);

	SAVEPOINT state2;

	UPDATE Accounts SET balance=999 WHERE name='Chiku';

	SAVEPOINT state3; 

	INSERT INTO  Accounts(name,balance)
	VALUES('Hardik',1000);

	SELECT * FROM Accounts;

	ROLLBACK TO SAVEPOINT state1;

	SELECT * FROM Accounts;	
	ROLLBACK;
	SELECT * FROM Accounts;	

SELECT * FROM Accounts;	

CREATE OR REPLACE FUNCTION notify_account_create()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    RAISE NOTICE 'Account created for %', NEW.name;
    RETURN NEW;
END;
$$;

CREATE TRIGGER account_insert_trigger
AFTER INSERT
ON Accounts --Table name
FOR EACH ROW
EXECUTE FUNCTION notify_account_create();

INSERT INTO Accounts(name,balance) VALUES('Tannu',150);


CREATE OR REPLACE FUNCTION prevent_negative_bal()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    IF NEW.balance < 0 THEN
	RAISE EXCEPTION 'Balance cannot be negative';
	END IF;
	RETURN new;
END;
$$;

CREATE OR REPLACE TRIGGER check_balance
	before update
	on Accounts
	For each row
	execute function prevent_negative_bal();

update Accounts set balance=-70 where name='Tannu';

select * from Accounts;


Create or replace function Before_Delete_Accounts()
Returns Trigger
language plpgsql
as $$
Begin
	raise notice 'Deleted Row with ID %', old.id;
	return new;
End;
$$;

Create or replace Trigger Before_Delete_Accounts_Trigger
Before Delete
On Accounts
For each row
Execute function Before_Delete_Accounts();

delete from Accounts where id=5;

select * from Accounts;
