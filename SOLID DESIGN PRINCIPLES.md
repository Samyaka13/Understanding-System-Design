# Understanding of SYSTEM Design

## SOLID DESIGN PRINCIPLES

- ###  S → Single responsibility principle:

According to it, a class should have a single reason to change. It does not mean that a class should have only one task to perform but all the methods in the class should relate to a single reason. 

#### A bad design that violates SINGLE RESPONSIBILITY PRINCIPLE  :

```java
class Employee{
    public void salarayCalculator(){
        
    };
    public void loginAtEmployeePortal(){
        
    };
    public void logOutAtEmployeePortal(){
        
    };
}
```
The above design is very naive if someone ever have to change something in the salaryCalculator then they have one reason to update the class also if someone have to make changes in the employee portal then again the class is affected.

#### A better design would be 
```java
class Salary{
    public void salaryCalculator(){
        
    };
}

class EmployeePortal{
    public void loginAtEmployeePortal(){
        
    };
    public void logOutAtEmployeePortal(){
        
    };
}
```
- One class = One function that is for sure not SRP instead it is One class = One responsibility

- ### O → Open Close principle 
- A class should be open for extension but closed for modification that is what open close principle states
- To identify that OPEN CLOSE PRINCIPLE is broken or not we have to identify that if adding one business requirment requires modifying the other exsisiting

#### A bad design would be
```java
class PaymentIntegration{
    void PaymentMethod(String path){
        if(path == 'upi'){
            System.out.println("Payment done from UPI");
        }
        if(path == 'card'){
            System.out.println("Payment done from Card");
        }
    }
}
```
Now if someone wants to add some other payment method then they have to modify the PaymentIntegration class again.

#### A better Design would be


```java
interface PaymentStrategy{
    void pay();
}

class Upi implements PaymentStrategy{
    void pay(){
        System.out.println("PAID USING UPI");
    }
}
class Card implements PaymentStrategy{
    void pay(){
        System.out.println("PAID USING CARD");
    }
}

class Payment{
    PaymentStrategy strategy;
    Payment(PaymentStrategy strategy){
        this.strategy = strategy;
    }
    public void execute(){
        strategy.pay();
    }
}

void main(String[] args) {
    Payment service = new Payment(new Upi());
    service.execute();
}
```

The above example is for Strategy design pattern that eventually helps us to achieve open close principle 

