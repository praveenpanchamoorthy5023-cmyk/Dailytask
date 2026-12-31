
// User defined Exception

// Write a Java program using User Defined Exception to check the bank account balance before withdrawing money.

// Requirements:
//1. Get the account balance from the user.
//2. Get the withdrawal amount from the user.
//3. Create a custom exception named InsufficientBalanceException.
//4. If the withdrawal amount is greater than the account balance, throw the custom exception.
//5. Otherwise, subtract the withdrawal amount from the account balance.
//6. Use throw and throws.
//7. Handle the exception using try-catch.

import java.io.*;
import java.util.*;



class InsufficientBalanceException extends Exception{
    int balance ;
    int withdrawal ;
  InsufficientBalanceException(String msg){
     super(msg);
   }
}


class DayAssign15{
 public static void main(String[] args)throws InsufficientBalanceException{
Scanner s = new Scanner(System.in);
  System.out.println("Enter your balance");
   int balance = s.nextInt();
  System.out.println("Enter the amount");
   int withdrawal = s.nextInt();
    
  try{
     if(withdrawal>balance){
       throw new InsufficientBalanceException("check your balance");
      }
  else{
       balance =  balance - withdrawal ;
       System.out.println(balance);
      }
   }
  catch(InsufficientBalanceException e){
    System.out.println(e.getMessage());

    }

 }
}