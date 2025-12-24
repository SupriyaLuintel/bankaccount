
/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    int accountnumber;
    String holdername;
    double balance;
    
    BankAccount(int accno,String name,double balance){
    this.accountnumber=accno;
    this.holdername=name;
    this.balance=balance;
    
        }
        void deposit(){
            System.out.println("accountnumber" +this.accountnumber);
            System.out.println("holdername" +this.holdername);
            this.balance=15000;
            System.out.println("balance" +this.balance);
            System.out.println("deposit amount: 6000");
            System.out.println("balance" +(this.balance+6000));
        }
         void withdraw(){
             System.out.println("withdraw amount: 4000");
             System.out.println("balance" +((this.balance+6000)-4000));
         }
        
            
            
            
            
        }


    
