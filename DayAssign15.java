
// User defined Exception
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
