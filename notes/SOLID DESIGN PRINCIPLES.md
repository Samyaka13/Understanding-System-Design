# Understanding SYSTEM Design

## SOLID DESIGN PRINCIPLES

- ###  S → Single responsibility principle (SRP):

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

- ### O → Open Close principle (OCP):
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

- ### L → Liskov Substitution Principle(LSP):
 It states that a subclass should be able to replace its parent class without changing the correctness of the program.

#### An eg that does not follows the Liskov Substitution Principle is:

```java
abstract class Vehicle {
    void EngineStart() {
        System.out.println("Engine started");
    }
}

class Car extends Vehicle {
    @java.lang.Override
    void EngineStart() {
        System.out.println("Car engine started");
    }
}

class Bicycle extends Vehicle {
    @java.lang.Override
    void EngineStart() {
        throw new UnsupportedOperationException();
    }
}
```

 - Here in the above example the problem is not that bicycle does not have engine but the problem is that the abstraction itself 
 - IT should have been two classes EnginableVheicle and NonEnginableVhecile and the engine should be inside the one without that 
 - ```java
   List<Integer> l = new ArrayList<>();
   List<Integer> l2 = new LinkedList<>();
   //THis is the example of Liskov Susbstitution Principle being followed 
   ```
**A subclass should follow the contract laid off by the parent class in order to  follow this principle**

- ### I → Interface Segregation Principle

Clients should not be forced to depend on methods they donot use or we can see say classes should not be implemented with the methods that are not required by them

#### An violation of this method is 
```java
interface worker{
    void work();
    void Eat();
    void sleep();
}

class Humans implements worker{
    void work(){
        System.out.println("Human is working");
    }
    void eat(){
        System.out.println("Human is eating");
    }
    void sleeping(){
        System.out.println("Human is sleeping");
    }
}

class Robot implements worker{
    void work(){
        System.out.println("Robot is working");
    }
    void eat(){
        throw new UnsupportedOperationException();
    }
    void sleeping(){
        throw new UnsupportedOperationException();
    }
}
```
Here the Robot class depends on the methods that are not required by it 

#### A better design would be
```java
interface Eatable{
    void eat();
}
interface Workable{
    void work();
}
interface Sleepable{
    void sleep();
}
class Human implements Eatable, Workable,Sleepable{
    void work(){
        System.out.println("Human is working");
    }
    void eat(){
        System.out.println("Human is eating");
    }
    void sleeping(){
        System.out.println("Human is sleeping");
    }
}
class Robots implements Workable{
    void work(){
        System.out.println("Human is working");
    }
}
```
- **Donot confuse it with SRP, SRP (Single responsibility deals with classes and in order to change a class there should be a single reason wheere as this one works with interface**
- SRP -> DEALS WITH CLASSES 
- ISP -> DEALS WITH INTERFACES

- ### D → Dependency Inversion Principle
It states that high level modules should not depend on low level modules. They both should depend on abstraction.
Abstraction should not depend on details, details should depend upon abstraction 

#### A bad design would be 

```java

class UpiPayment{
    void payment(){
        System.out.println("Paid using UPI");
    } 
}
class PaymentService {
    UpiPayment pay = new UpiPayment();
    public void executePayment(){
        pay.payment();
    }
}
```

Now as above we can see the dependency of higher module(Payment Service) is on the lower module (UPI payment) hence it violated dependency inversion principle

#### A better design will be

```java
interface PaymentMethod {
    void pay();
}

class UpiPayment implements PaymentMethod {
    @java.lang.Override
    public void pay() {
        System.out.println("Payment done using UPI");
    }
}
class PaymentService{
    PaymentMethod payment = new UpiPayment();
    public void execute(){
        payment.pay();
    }
}
```
Here both the higher module and the lower module are depending upon abstraction  