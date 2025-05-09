package DAO;

import Model.Message;
import Util.ConnectionUtil;
import java.sql.*;
import java.util.*; //List and ArrayList



public class MessageDAO {
    

    //INSERT MESSAGE    (from DB)
    public Message insertMessage( Message message){
        Connection connection = ConnectionUtil.getConnection();

        try{
            String sql = "INSERT INTO message (posted_by , message_text, time_posted_epoch) VALUES (?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, message.getPosted_by());
            ps.setString(2, message.getMessage_text());
            ps.setLong(3, message.getTime_posted_epoch());

            ps.executeUpdate(); //returns int how many lines were updated after INSERT
            ResultSet rs = ps.getGeneratedKeys();  //ONLY DONE TO GENERATE IDs OF EVERY MESSAGE

            if(rs.next()){
                int generatedId = rs.getInt(1);   //WHEN GENERATING ID'S (autoincrement)
                return new Message(
                    generatedId,                //new message_id from DB   -> every message needs its own uniqueID
                    message.getPosted_by(),
                    message.getMessage_text(),
                    message.getTime_posted_epoch()
                );
            }

        } catch (SQLException e){
            e.printStackTrace();;
        }
        return null;
    }




    //GET ALL MESSAGES      (from DB)
    public List<Message> getAllMessages(){
        Connection connection = ConnectionUtil.getConnection();
        List<Message> messages = new ArrayList<>();

        try {
            String sql = "SELECT * FROM message";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Message message = new Message(
                    rs.getInt("message_id"),
                    rs.getInt("posted_by"),
                    rs.getString("message_text"),
                    rs.getLong("time_posted_epoch")
                );
                messages.add(message);
            }

        } catch (SQLException e){
            e.printStackTrace();
        }
        return messages;
    }



    //GET ONE MESSAGE BY ID
    public Message getMessageById(int message_id){
        Connection connection = ConnectionUtil.getConnection();

        try {
            String sql = "SELECT * FROM message WHERE message_id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, message_id);
            ResultSet rs = ps.executeQuery(); // RUN the query

            if (rs.next()){
                return new Message(
                    rs.getInt("message_id"),
                    rs.getInt("posted_by"),
                    rs.getString("message_text"),
                    rs.getLong("time_posted_epoch")
                );
            }

        } catch (SQLException e){
            e.printStackTrace();
        }
        return null; // NOT FOUND
    }




    //DELETE MESSAGE BY ID  (return deleted message) (null = NOT FOUND)
    public Message deletMessageById(int message_id){
        Connection connection = ConnectionUtil.getConnection();

        // First, check if the message exists
        Message messageToDelete = getMessageById(message_id);

        if(messageToDelete != null){
            try {
                String sql = "DELETE FROM message WHERE message_id = ?";
                PreparedStatement ps = connection.prepareStatement(sql);
                ps.setInt(1, message_id);
                ps.executeUpdate();             //DELETE message
            } catch (SQLException e){
                e.printStackTrace();
            }
        }

        // Return the deleted message (NULL = DOES NOT EXIST, NOT FOUND)
        return messageToDelete;
    }
 



    //UPDATE message_text by ID
    public Message updateMessageText(int message_id , String message_text){
        Connection connection = ConnectionUtil.getConnection();

        try{
            String sql = "UPDATE message SET message_text = ? WHERE message_id = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, message_text);
            ps.setInt(2, message_id);
            int rowsUpdatedps = ps.executeUpdate();
    
            if(rowsUpdatedps > 0){
                return getMessageById(message_id);
            }
    
            return null;

        }catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }




    //GET ALL messages written  by specific user (account_id)
    // GET ALL messages written by a specific user (account_id)
    public List<Message> getMessagesByAccountId(int account_id){
        Connection connection = ConnectionUtil.getConnection();
        List<Message> messages = new ArrayList<>();

        try {
            String sql = "SELECT * FROM message WHERE posted_by = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, account_id);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                Message message = new Message(
                    rs.getInt("message_id"),
                    rs.getInt("posted_by"),
                    rs.getString("message_text"),
                    rs.getLong("time_posted_epoch")
                );
                messages.add(message);
            }

        } catch (SQLException e){
            e.printStackTrace();
        }

        return messages;
    }


}
