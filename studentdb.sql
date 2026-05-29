-- ============================================================
--  Student Record Management System — Database Schema
--  Database: PostgreSQL
-- ============================================================

CREATE DATABASE studentdb;

\c studentdb

CREATE TABLE students (
        id         SERIAL PRIMARY KEY,
        name       VARCHAR(100) NOT NULL,
        course     VARCHAR(50)  NOT NULL,
        year_level VARCHAR(20)  NOT NULL
);