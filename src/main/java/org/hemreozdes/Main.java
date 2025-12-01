package org.hemreozdes;
public class Main {
    public static void main(String[] args) {
            DbManager mySqlManager = new DbManager(new MySqlDatabase());
            mySqlManager.loginToDb("Emre","1111");
            mySqlManager.createToDb(new Data("Hello"));
            mySqlManager.readToDb();

            DbManager postgreSqlManager= new DbManager(new PostgreSqlDatabase());
            postgreSqlManager.loginToDb("Hamit","0000");
        }
    }