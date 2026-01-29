package bdd;

import app.User; 

public class FakeUsers {

    public static User[] usuariosPadrao() {
        return new User[] {
            new User("Maria", "maria@email.com", "123"),
            new User("João", "joao@email.com", "abc"),
            new User("Teste", "teste@example.com", "senha123")
        };
    }
}
