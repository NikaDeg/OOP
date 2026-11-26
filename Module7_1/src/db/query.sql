USE converter;
SELECT * FROM currency;
SELECT * FROM currency WHERE abbreviation = 'EUR';
SELECT COUNT(*) AS allCurrencies FROM currency;
SELECT * FROM currency WHERE conversionRateToUSD = (SELECT MAX(conversionRateToUSD) FROM currency);
