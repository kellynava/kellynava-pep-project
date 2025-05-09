package Controller;

import Model.Account;
import Model.Message;
import Service.AccountService;
import Service.MessageService;
import io.javalin.Javalin;
import io.javalin.http.Context;
 
/**  
 * TODO: You will need to write your own endpoints and handlers for your controller. 
 * The endpoints you will need can be
 * found in readme.md as well as the test cases. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
public class SocialMediaController {
    /**
     * In order for the test cases to work, you will need to write the endpoints in the startAPI() method, as the test
     * suite must receive a Javalin object from this method.
     * @return a Javalin app object which defines the behavior of the Javalin controller.
     */
    public Javalin startAPI() {
        Javalin app = Javalin.create();

        //ACCOUNT
        // app.get("example-endpoint", this::exampleHandler);
        app.post("/register", this::handleRegister);
        app.post("/login", this::handleLogin);



        //MESSAGES
        app.post("/messages", this::createMessage);
        app.get("/messages", this::getAllMessages);
        app.get("/messages/{message_id}", this::getMessageById);

        app.delete("/messages/{message_id}", this::deleteMessage);
        app.patch("/messages/{message_id}", this::updateMessage);
        app.get("/accounts/{account_id}/messages", this::getMessagesByAccountId);


        return app;
    }

    /**
     * This is an example handler for an example endpoint.
     * @param context The Javalin Context object manages information about both the HTTP request and response.
     */
    // private void exampleHandler(Context context) {
    //     context.json("sample text");
    // }



    //ACCOUNT
    //handler for handleRegister
    private void handleRegister(Context context){
        Account account = context.bodyAsClass(Account.class);
        AccountService service = new AccountService();
        Account createdAccount = service.register(account);


        if(createdAccount != null){
            context.json(createdAccount);
        } else {
            //IF registration is not successful response status should be 400 (Client error)
            context.status(400);
        }
    }


    // handler for handleLogin
    private void handleLogin(Context context){
        Account credentials = context.bodyAsClass(Account.class);
        AccountService service = new AccountService();
        Account result = service.login(credentials.getUsername(), credentials.getPassword());

        if(result != null){
            context.json(result);
        }else{
            //If password and username does not have match in DB resturn 401 (Unauthorized)
            context.status(401);
        }
    }



    
    ///MESSAGES

    //CREATE MESSAGE
    private void createMessage(Context context) {
        MessageService service = new MessageService();
        Message message = context.bodyAsClass(Message.class);
        Message created = service.createMessage(message);

        if (created != null) {
            context.json(created);
        } else {
            context.status(400);
        }
    }

    
    //GET ALL MESAGES
    private void getAllMessages(Context context) {
        MessageService service = new MessageService();
        context.json(service.getAllMessages());
    }




    ////GET MESSAGEBYID
    private void getMessageById(Context context) {
        int messageId = Integer.parseInt(context.pathParam("message_id"));
        MessageService service = new MessageService();
        Message result = service.getMessageById(messageId);
    
        if (result != null) {
            context.json(result);
        } else {
            context.status(200); // return empty body
        }
    }



    //DELETEMESSAGE
    private void deleteMessage(Context context) {
        int messageId = Integer.parseInt(context.pathParam("message_id"));
        MessageService service = new MessageService();
        Message deleted = service.deletMessageById(messageId);
    
        if (deleted != null) {
            context.json(deleted);
        } else {
            context.status(200); // idempotent behavior: return empty
        }
    }


    //UPDATE MESSAGE
    private void updateMessage(Context context) {
        int messageId = Integer.parseInt(context.pathParam("message_id"));
        MessageService service = new MessageService();
        Message incoming = context.bodyAsClass(Message.class);
        Message updated = service.updateMessage(messageId, incoming.getMessage_text());
    
        if (updated != null) {
            context.json(updated);
        } else {
            context.status(400);
        }
    }


    //GET ALL MESSAGES BY ACCOUNT_ID
    private void getMessagesByAccountId(Context context) {
        int accountId = Integer.parseInt(context.pathParam("account_id"));
        MessageService service = new MessageService();
        context.json(service.getMessagesByAccountId(accountId));
    }
}