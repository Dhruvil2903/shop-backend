-- One user and one database for each service.
-- PostgreSQL runs this file only once, when the volume is still empty.

CREATE
USER catalog        PASSWORD 'catalog';
CREATE
USER identity       PASSWORD 'identity';
CREATE
USER inventory      PASSWORD 'inventory';
CREATE
USER orders         PASSWORD 'orders';
CREATE USER payment PASSWORD 'payment';
CREATE USER notification PASSWORD 'notification';
CREATE USER customer PASSWORD 'customer';
CREATE USER review PASSWORD 'review';
CREATE USER shipping PASSWORD 'shipping';
CREATE USER reporting PASSWORD 'reporting';

CREATE DATABASE catalog OWNER catalog;
CREATE DATABASE identity OWNER identity;
CREATE DATABASE inventory OWNER inventory;
CREATE DATABASE orders OWNER orders;
CREATE DATABASE payment OWNER payment;
CREATE DATABASE notification OWNER notification;
CREATE DATABASE customer OWNER customer;
CREATE DATABASE review OWNER review;
CREATE DATABASE shipping OWNER shipping;
CREATE DATABASE reporting OWNER reporting;
