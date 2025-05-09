package DAO;

import Model.Account;
import Util.ConnectionUtil;
import java.sql.*;


//ERROR FORGOT TO PUT 
//Statement.RETURN_GENERATED_KEYS
//Because I had to create an account_id that is AUTO_INCREMENTED *****


public class AccountDAO {
    
    //Insert Account into DB
    public Account insertAccount(Account account){
        Connection connection = ConnectionUtil.getConnection();

        try{
            //only insert in those because account_id is a value auto_incremented
            String sql = "INSERT INTO account (username, password) VALUES (?,?)";
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, account.getUsername());
            ps.setString(2, account.getPassword());
            ps.executeUpdate();                 //Executes statement INSERT TO ->returns int (rows affected)

            //Returns rs containing auto-generated keys created by INSERT
            //Such as the auto generated account_id incremented by each user added.
            ResultSet rs = ps.getGeneratedKeys();   

            if(rs.next()){
                int generatedId = rs.getInt(1);

                //new Because when we query we are creating a Java obj based on data from DB
                return new Account(
                    generatedId,
                    account.getUsername(),
                    account.getPassword()
                );
            }

        }catch (SQLException e){
            e.printStackTrace();
        }

        return null;
    }

    


    //get account by username
    public Account getAccountByUsername(String username){

        Connection connection = ConnectionUtil.getConnection();

        try{
            //Write SQL logic here
            String sql = "SELECT * FROM account WHERE username =?";
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();      

            //Traversing through ResultSet rs
            if(rs.next()){

                //new Because when we query we are creating a Java obj based on data from DB
                return new Account(
                    //Get all values as a with variable name as String
                    rs.getInt("account_id"),
                    rs.getString("username"),
                    rs.getString("password")
                );
            }
        }catch(SQLException e){
            e.printStackTrace();
        }

        //If nothing found or error happenend
        return null;
    }




    //getAccountByUsernameAndPassword
    public Account getAccountByUsernameAndPassword(String username, String password){
        Connection connection = ConnectionUtil.getConnection();

        try{
            String sql = "SELECT * FROM account WHERE username = ?  AND password = ?";
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1,username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                
                //new Because when we query we are creating a Java obj based on data from DB
                return new Account(
                    rs.getInt("account_id"),
                    rs.getString("username"),
                    rs.getString("password")
                );
            }

        }catch(SQLException e){ 
            e.printStackTrace();
        }
        return null;
    }



}
