package org.hemreozdes;

public class MySqlDatabase implements IDatabase{
    private String username="Emre";
    private String password="1111";
    private Boolean isLoginSuccessful=false;

    @Override
    public void login(String username,String password) {
        if(this.username == username && this.password == password){
            isLoginSuccessful=true;
            System.out.println("Logged into MySql database");
        }else{
            isLoginSuccessful=false;
            System.out.println("Access to MySql database failed");
        }
    }
    @Override
    public boolean checkConnection() {
        return isLoginSuccessful ? true : false;
    }
    @Override
    public void create(Data data) {
        System.out.println("Data added: "+data.getDataName());
    }
    @Override
    public void read() {
        System.out.println("Data read");
    }
    @Override
    public void update() {
        System.out.println("Data updated");
    }
    @Override
    public void delete() {
        System.out.println("Data deleted");
    }
}
