package org.hemreozdes;

public class DbManager {
    private IDatabase database;

    DbManager(IDatabase database){
        this.database=database;
    }
    void loginToDb(String user,String pass){
        database.login(user,pass);
    }
    void createToDb(Data data){
        database.create(data);
    }
    void readToDb(){
        database.read();
    }
    void updateToDb(){
        database.update();
    }
    void deleteToDb(){
        database.delete();
    }
}
