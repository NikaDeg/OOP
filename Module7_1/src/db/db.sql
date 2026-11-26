
DROP DATABASE IF EXISTS converter;


CREATE DATABASE converter;


USE converter;
CREATE TABLE currency
(
    abbreviation CHAR(3) NOT NULL,
    name VARCHAR(50) NOT NULL,
    conversionRateToUSD DECIMAL(10, 4) NOT NULL,
    PRIMARY KEY (abbreviation)
);


INSERT INTO currency (abbreviation, name, conversionRateToUSD) VALUES
    ('USD', 'US Dollar', 1.0000),
    ('EUR', 'Euro', 1.0973),
    ('PLN', 'Polish Zloty', 0.2486),
    ('CZK', 'Czech Koruna', 0.0449),
    ('SEK', 'Swedish Krona', 0.0976),
    ('TRY', 'Turkish Lira', 0.0197),
    ('PHP', 'Philippine Peso', 0.0157),
    ('DKK', 'Danish Krone', 0.1468);


DROP USER IF EXISTS 'appuser'@'localhost';


CREATE USER 'appuser'@'localhost' IDENTIFIED BY 'appuser';


GRANT SELECT ON converter.currency TO 'appuser'@'localhost';
FLUSH PRIVILEGES;