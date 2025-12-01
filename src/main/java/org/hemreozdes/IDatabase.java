package org.hemreozdes;

public interface IDatabase {
    void login(String username,String password);
    boolean checkConnection();
    //CRUD
    void create(Data data);
    void read();
    void update();
    void delete();
}
