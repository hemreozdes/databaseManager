package org.hemreozdes;

public class PostgreSqlDatabase implements IDatabase{
    private String username="Hamit";
    private String password="5555";
    private Boolean isLoginSuccessful=false;

    @Override
    public void login(String username,String password) {
        if(this.username == username && this.password == password){
            isLoginSuccessful=true;
            System.out.println("Logged into PostgreSql database");
        }else{
            isLoginSuccessful=false;
            System.out.println("Access to PostgreSql database failed");
        }
    }
    @Override
    public boolean checkConnection() {
        return isLoginSuccessful ? true : false;
    }
    @Override
    public void create(Data data) {
        System.out.println("Data added"+data.getDataName());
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
