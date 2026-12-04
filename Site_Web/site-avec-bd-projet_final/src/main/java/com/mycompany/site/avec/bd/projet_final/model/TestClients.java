package com.mycompany.site.avec.bd.projet_final.model;

import java.util.List;

public class TestClients {

   public static void main(String[] args) {
    Clients clients = new Clients();

    clients.delete("DD9E0D5D9DD54E48AF16DA269135A736");

    System.out.println("Client supprimé avec succès !");
}
}