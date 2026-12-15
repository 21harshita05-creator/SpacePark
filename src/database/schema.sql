
-- =====================================
-- SPACEPARK DATABASE
-- =====================================

CREATE DATABASE IF NOT EXISTS spacepark;

USE spacepark;

-- =====================================
-- USERS TABLE
-- Compatible with AuthenticationService
-- =====================================

CREATE TABLE IF NOT EXISTS users (

    user_id VARCHAR(20) PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    email VARCHAR(150) NOT NULL UNIQUE,

    password VARCHAR(255) NOT NULL,

    phone_number VARCHAR(20) NOT NULL,

    role VARCHAR(20) NOT NULL,

    admin_role VARCHAR(50),

    shift VARCHAR(30),

    membership_type VARCHAR(30) DEFAULT 'Regular'

) ENGINE=InnoDB;

-- =====================================
-- VERIFY TABLE CREATION
-- =====================================

SHOW TABLES;

DESCRIBE users;

SELECT * FROM users;

CREATE TABLE IF NOT EXISTS payments (
    payment_id VARCHAR(50) PRIMARY KEY,
    ticket_id VARCHAR(50) NOT NULL,
    amount DOUBLE NOT NULL,
    payment_method VARCHAR(50) NOT NULL,
    payment_status VARCHAR(30) NOT NULL,
    payment_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS parking_tickets (
    ticket_id VARCHAR(50) PRIMARY KEY,
    vehicle_number VARCHAR(30) NOT NULL,
    slot_id VARCHAR(50) NOT NULL,
    entry_time TIMESTAMP NOT NULL,
    exit_time TIMESTAMP NULL,
    parking_fee DOUBLE DEFAULT 0.0,
    status VARCHAR(30) NOT NULL
);

