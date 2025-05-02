package Service;
import DAO.AccountDAO;
import Model.Account;


public class AccountService {


    private AccountDAO accountDAO;


    // no-args constructor for creating a new AccountService with a new AccountDAO.
    public AccountService(){
        this.accountDAO = new AccountDAO();
    }


    //Constructor for AccountService when an AccountDAO is provided
    public AccountService(AccountDAO accountDAO){
        this.accountDAO = accountDAO;
    }


    //Lets register and Validate registration before sending our connection to DB DAO

    //Now lets create a register using Account
    //this is where Model.Account will be used
    public Account register(Account account){


        //check if username exists
        //check if password exists and is more than 4 characters long 
        if(account.getUsername() == null || 
            account.getUsername().trim().isEmpty() ||
            account.getPassword()== null ||
            account.getPassword().length() < 4){

            return null;
        }


        //Check if username already exists in database
        //accountDAO.getUsername() gets what the user wants to create as their username
        //account.getAccountByUsername() is a method that will be implemented in AccountDAO
        if(accountDAO.getAccountByUsername(account.getUsername()) != null){

            //IF passed Account EXISTS (!=null)
            return null;
            //we can't create an account with that username
        }

        //If all checks passed, we can safely insert the new account
        return accountDAO.insertAccount(account);
    }
    

    //Login 
    public Account login(String username, String password){
        if(username  == null || password == null) return null;

        //Check if Account Exists with AccountDAO IF EXISTS return account else NULL
        return accountDAO.getAccountByUsernameAndPassword(username,password);

    }


}
