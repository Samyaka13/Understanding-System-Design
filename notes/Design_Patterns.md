# DESIGN PATTERNS 

| Category       | What it deals with                                      | Examples                                                        |
| -------------- | ------------------------------------------------------- | --------------------------------------------------------------- |
| **Creational** | How objects are created                                 | Factory Method, Abstract Factory, Builder, Singleton, Prototype |
| **Structural** | How objects/classes are composed                        | Adapter, Decorator, Facade, Composite, Proxy                    |
| **Behavioral** | How objects communicate and distribute responsibilities | Strategy, Observer, Command, State, Template Method             |


# Important points about singleton design pattern

```java
public class DatabaseConnectionPool {
    
    // Notice the new 'volatile' keyword here! (I will explain this below)
    private static volatile DatabaseConnectionPool instance;

    private DatabaseConnectionPool() {
        System.out.println("Establishing 10 heavy database connections...");
    }

    public static DatabaseConnectionPool getInstance() {
        // Check 1: We check WITHOUT locking. 
        // 99.9% of the time, this is false, and threads skip the lock entirely!
        if (instance == null) {
            
            // If it is null, we finally acquire the lock
            synchronized (DatabaseConnectionPool.class) {
                
                // Check 2: We check AGAIN inside the lock. 
                // Why? Because Thread B might have been waiting right here 
                // while Thread A was creating the object.
                if (instance == null) {
                    instance = new DatabaseConnectionPool();
                }
            }
        }
        return instance;
    }
}
```

### Complete Explanation of the above code

#### What is Instance ? 
- It is a  reference variable that can point to DataBAseConnectionPool Object
- This new DatabaseConnectionPool() creates a new object in the memory

#### What does the constructor do?
- Whenever you do new DatabaseConnectionPool() it executes the constructor 
- Roughly below is the flow :
1. Allocate memory for DatabaseConnectionPool
2. Initialize the object
3. Execute constructor
4. Get reference to that object
5. Store that reference in instance

#### Why is the instance static ?
- This shows there is a single instance variable associated with the class, rather than one variable for every object of the class.

// Look at this chat link for entire proper explanation
https://chatgpt.com/c/6a7b3f76-e360-83ee-b27a-47e9492c9e35

# Observer Design pattern
- The observer design pattern changes the system from Push to Pull model
- It makes server to push the update to the clients as the update occurs instead of clients continuosly asking for updates 

### There are two components of observer design pattern

1. Subject(Publisher) : The server. It holds the details about the valuable data and is subject to everyone's attention
2. Observer(Subscriber) : It observes the subject and wait for the updates
3. They collectively are called as Pub/Sub

