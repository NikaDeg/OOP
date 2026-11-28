package dao;

import entity.ConverterModel;

import java.sql.*;

import datasource.MariaDbConnection;

import java.util.*;

public class CurrencyDao {

    public List<ConverterModel> getAllCurrencies() {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT abbreviation, name, conversionRateToUSD FROM currency";
        List<ConverterModel> currencies = new ArrayList<ConverterModel>();
        if (conn == null) {
            return currencies;
        }
        try {
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery(sql);

            while (rs.next()) {
                String abbreviation = rs.getString(1);
                String name = rs.getString(2);
                double rate = rs.getDouble(3);
                ConverterModel currency = new ConverterModel(abbreviation, name, rate);
                currencies.add(currency);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return currencies;
    }

    public double getExchangeRate(String abbreviation) {
        Connection conn = MariaDbConnection.getConnection();
        String sql = "SELECT conversionRateToUSD FROM currency WHERE abbreviation=?";

        double rate = 0.0;
        int count = 0;

        if (conn == null) {
            return rate;
        }

        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, abbreviation);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                count++;
                rate = rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (count == 1) {
            return rate;
        } else {
            return 0.0;
        }
    }
}