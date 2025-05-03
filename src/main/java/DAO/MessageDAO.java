package DAO;

import Model.Message;
import Util.ConnectionUtil;
import java.sql.*;

public class MessageDAO {
    
    public Message insertMessage( Message message){
        Connection connection = ConnectionUtil.getConnection();

        try{
            String sql = "INSERT INTO message (posted_by , message_text, time_posted_epoch) VALUES (?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, message.getPosted_by());
            ps.setString(2, message.getMessage_text());
            ps.setLong(3, message.getTime_posted_epoch());

            ps.executeUpdate(); //returns int how many lines were updated after INSERT
            ResultSet rs = ps.getGeneratedKeys();

            if(rs.next()){
                int generatedId = rs.getInt(1);
                return new Message(
                    generatedId,                //new message_id from DB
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

}
