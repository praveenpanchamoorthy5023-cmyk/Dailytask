import java.io.*;

// Synchronized method 

class Ticketcounter{
int availticket =  10;

 public synchronized void count(String name,int requestedtickets){
  if(availticket>=requestedtickets){
    System.out.println(name + "trying to book"+requestedtickets+" tickets");
    availticket -= requestedtickets ;

    try{
     Thread.sleep(2000);
    }
    catch(Exception e){
    }
  }
  else{
   System.out.println("There  is no extra tickets" +availticket);
  }
 }
}

class Customer extends Thread{
 Ticketcounter counter;
 String name ;
 int requestedtickets;
 Customer(Ticketcounter counter,String name,int requestedtickets){
   this.counter = counter;
   this.name = name;
   this.requestedtickets = requestedtickets;
  }
  public void run(){
   counter.count(name,requestedtickets) ;
  }
}

class DayAssign{
public static void main(String[] args){
Ticketcounter counter = new Counter();
Customer c1 = new Customer(counter,"Praveen",4);
Customer c2 = new Customer(counter,"Iyyanar",3);
Customer c3 = new Customer(counter,"Mukesh",2);
c1.start();
c2.start();
c3.start();
}
}
