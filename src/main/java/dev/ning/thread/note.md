# How to create a thread in Java

1, A class extend the Thread class
2, new Thread with lambda expression
3, An instance of a class which implements Runnable interface

# Daemon thread vs non-daemon thread in Java
```jsunicoderegexp
By default the new Thread(() -> {}) creates a non-daemon thread 

RabbitMQ listeners are a pool of non-daemon thread
```
## 🔹Apply This to Spring RabbitMQ
```jsunicoderegexp
Your main() (SpringApplication.run(...)) finishes setting up the app.

Spring creates non-daemon consumer threads to listen for RabbitMQ messages.

Even though main() is done, those threads keep running → JVM stays alive until you shut down Spring.

                 ┌───────────────────────────────┐
                 │        JVM Process             │
                 │                               │
                 │  Non-Daemon Threads keep JVM  │
                 │  alive until they finish      │
                 └─────────────┬─────────────────┘
                               │
         ┌─────────────────────┴─────────────────────┐
         │                                           │
 ┌───────▼────────┐                         ┌────────▼────────┐
 │   Main Thread  │                         │ Embedded Web    │
 │ (SpringApplication.run())                │ Server Threads  │
 │ Executes app startup                      │ (Tomcat/Jetty) │
 │ Finishes quickly                          │ Non-daemon      │
 │                                           │ Accepts &       │
 │                                           │ Processes HTTP  │
 │                                           │ Requests        │
 └────────────────┬───────────┘             └────────┬────────┘
                  │                                      │
                  │                                      │
        ┌─────────▼─────────┐                   ┌────────▼────────┐
        │ Listener Threads  │                   │ Worker Threads │
        │ (RabbitMQ, Kafka) │                   │ Handle requests │
        │ Non-daemon        │                   │                 │
        │ Block on queue    │                   │                 │
        └───────────────────┘                   └────────────────┘

```

## Concurrency problems:
- Race condition
- Visibility problem

## Concurrency solutions:
- confinement 
- immutable object
- synchronized
- atomic objects
- concurent collection