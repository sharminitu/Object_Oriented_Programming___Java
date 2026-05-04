// package Bank;

class Account{
    public String name;
    protected String email;
    private String pass;

    //getter & setter ;

    public String getPassword(){
        return this.pass;
    }

    public void setPassword(String password){
        this.pass = password;
    }
}
    public class Bank{

        public static void main(String args[]){
            Account account1 = new Account();
            account1.name = "Sharmin's Account";
            account1.email = "Sharmin66@gmil.com";
            account1.setPassword("adsf");
            System.out.println(account1.getPassword());
        }

}


