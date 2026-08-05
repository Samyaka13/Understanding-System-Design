# Strategy Design Pattern

- **Strategy Design pattern is a design pattern that encapsulates a family of algorithm in different classes and use them interchangeably during runtime**
- **Here each class represents a different strategy that implements a common abstraction and is related to a context class that have no relation with the any specific strategy and is related to the abstraction**

## UML FOR EG 1 (PAYMENT)
```mermaid
classDiagram

class PaymentStrategy {
    <<interface>>
    +pay()
}

class UpiPayment {
    +pay()
}

class CardPayment {
    +pay()
}

class WalletPayment {
    +pay()
}

class PaymentService {
    -PaymentStrategy strategy
    +PaymentService(PaymentStrategy)
    +checkout()
}

PaymentStrategy <|.. UpiPayment
PaymentStrategy <|.. CardPayment
PaymentStrategy <|.. WalletPayment

PaymentService --> PaymentStrategy : uses
```
