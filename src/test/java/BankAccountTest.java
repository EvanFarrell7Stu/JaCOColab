package ie.atu;


import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankAccountTest {

    BankAccount account;

    @BeforeEach
    void setup(){
        account= new BankAccount();
    }

    void constructorInitialisation(){
        account= new BankAccount("ACC12345");
        assertEquals("ACC12345", account.getAccNo());
        assertEquals("Paul", account.getName());
    }
}
