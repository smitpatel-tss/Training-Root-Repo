SELECT * FROM users;
SELECT * FROM loan_officers;
SELECT * FROM borrowers;
SELECT * FROM documents;
SELECT * FROM loan_properties;
SELECT * FROM loan_applications;
SELECT * FROM loans;
SELECT * FROM emis;
SELECT * FROM penalties;
SELECT * FROM payments;
SELECT * FROM notifications;
SELECT * FROM audit_logs;

SELECT * FROM emis WHERE status='UPCOMING' AND loan_id = 2 ORDER BY due_date  LIMIT 1;



INSERT INTO loan_properties (
    loan_type,
    interest_rate,
    min_amount,
    max_amount,
    min_tenure,
    max_tenure,
    late_payment_penalty_percentage,
    missed_emi_penalty_percentage,
    grace_period_days,
    min_required_cibil_score,
    foreclosure_allowed,
    min_emi_before_foreclosure,
    foreclosure_penalty_percent
) VALUES 
-- HOME LOAN
(
    'HOME',
    8.50,
    50000.00,
    1000000.00,
    12,
    120,
    2.50,
    3.00,
    5,
    700,
    TRUE,
    6,
    2.00
),

-- PERSONAL LOAN
(
    'PERSONAL',
    12.00,
    10000.00,
    500000.00,
    6,
    60,
    3.00,
    4.00,
    3,
    650,
    TRUE,
    3,
    3.50
),

-- BUSINEES LOAN
(
    'BUSINESS',
    9.00,
    50000.00,
    800000.00,
    12,
    84,
    2.00,
    2.50,
    5,
    680,
    TRUE,
    6,
    2.50
);






-- DROP SCHEMA public CASCADE;
-- CREATE SCHEMA public;