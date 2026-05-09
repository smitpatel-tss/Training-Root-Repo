package com.tss.repository;

import com.tss.config.DBConnection;
import com.tss.entity.Address;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddressRepositoryImpl implements AddressRepository{
    Connection connection= DBConnection.connect();

    @Override
    public List<Address> getAllAddresses() {
        List<Address> addresses=new ArrayList<>();

        try{
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery("SELECT * FROM address");

            while (resultSet.next()){
                addresses.add(new Address(
                        resultSet.getInt("address_id"),
                        resultSet.getString("city"),
                        resultSet.getString("state"),
                        resultSet.getString("pincode")
                ));
            }

            return addresses;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return addresses;
    }

    @Override
    public int insertAddress(Address address) {
        try{
            PreparedStatement statement=connection.prepareStatement(
                    "INSERT INTO address(city,state,pincode) VALUES(?,?,?) RETURNING address_id"
            );
            statement.setString(1,address.getCity());
            statement.setString(2,address.getState());
            statement.setString(3,address.getPinCode());

            ResultSet resultSet=statement.executeQuery();

            if(resultSet.next()){
                return resultSet.getInt("address_id");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public Address getAddressById(int id){
        try{
            String sql="SELECT * FROM address WHERE address_id="+id;
            Statement statement=connection.createStatement();
            ResultSet resultSet=statement.executeQuery(sql);

            if(resultSet.next()){
                return new Address(resultSet.getInt("address_id"),
                        resultSet.getString("city"),
                        resultSet.getString("state"),
                        resultSet.getString("pincode"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
