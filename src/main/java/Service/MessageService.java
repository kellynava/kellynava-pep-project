package Service;

import java.util.*;
import DAO.AccountDAO;
import DAO.MessageDAO;
import Model.Message;


public class MessageService {
    
    //Create private DAO instance to handle SQL operations
    private MessageDAO messageDAO;


    //No-args constructor: everytime we make a new MessageService
    //WE ALSO create a new MessageDAO so we can connect to DB
    public MessageService(){
        this.messageDAO = new MessageDAO();
    }


    //Create message  = INSERT message into DB IF its valid
    public Message createMessage(Message message){

        //Lets check for message_text if EMPTY or no longer than 255 chars
        //If any of these are true -> return null (NOT VALID)
        if(message.getMessage_text() == null ||
            message.getMessage_text().trim().isEmpty() ||
            message.getMessage_text().length() > 255)
        {              
            //INVALID
            return null;
        }

        //IF ALL CHECKS PASSED -> call DAO to insert it into DB
        return messageDAO.insertMessage(message);
    }



    //get ALL mesages from DB using DAO method
    public List<Message> getAllMessages(){

        //have to implement getAllMessages() in DAO-> MessageDAO
        return messageDAO.getAllMessages();
    }

    //get ONE message by ID using DAO
    public Message getMessageById(int message_id){

        //have to implement .getMessageById() in DAO-> MessageDAO
        return messageDAO.getMessageById(message_id);
    }

    //Delete message if it exists
    public Message deletMessageById(int message_id){
        return messageDAO.deletMessageById(message_id);
    }

    //Update message text by ID
    public Message updateMessage(int message_id, String newMessage){

        //check if new Message is VALID
        if(newMessage == null ||
            newMessage.trim().isEmpty() ||
            newMessage.length() > 255)
        {
            return null;
        }

        //IF VALID -> update it using DAO
        return messageDAO.updateMessageText(message_id, newMessage);
    }


    //GET ALL messages posted_by  SPECIFIC account ID
    public List<Message> getMessagesByAccountId(int account_id){
        return messageDAO.getMessagesByAccountId(account_id);
    }







}


