package Controller;

import Model.Account;
import Service.AccountService;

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
        // app.get("example-endpoint", this::exampleHandler);
        app.post("/register", this::handleRegister);
        app.post("/login", this::handleLogin);

        return app;
    }

    /**
     * This is an example handler for an example endpoint.
     * @param context The Javalin Context object manages information about both the HTTP request and response.
     */
    // private void exampleHandler(Context context) {
    //     context.json("sample text");
    // }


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


}