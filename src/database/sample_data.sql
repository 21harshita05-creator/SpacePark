
USE spacepark;

INSERT INTO users
(user_id, name, email, password, phone_number, role)
VALUES
('SAMPLE001', 'Rahul Sharma', 'rahul.sample@example.com',
 'demo123', '9876543210', 'CUSTOMER'),

('SAMPLE002', 'Priya Verma', 'priya.sample@example.com',
 'demo123', '9876543211', 'CUSTOMER'),

('SAMPLE003', 'Demo Admin', 'admin.sample@example.com',
 'demo123', '9876543212', 'ADMIN');
