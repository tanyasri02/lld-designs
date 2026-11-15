*** Deadlock ***

- so handling multithreading can make the code in the deadlock state

*** Runnable/Executable ***

both are functional interface - (definition of interface that contains only one abstract class)

They represent a task

Runnable is async and you do not want to get the results
But Callable is also async but it have results

*** 
Executor Service

- Way to create the thread
- Thread takes up memory so we need to create Exceutor service we can not keep creating thread and Threads are limited in the JVM.
- managing the thread is difficult
- Execute does not return anything, so we cannot directly track whether the task has completed or waiting for its execution. ---> So we use submit


Future Object 

Limitation of future that comparable solves

- future does not have a callback services
- Multiple future can not be combined together

CompletableFuture

- to solve number 1 --->
  CompletableFuture.supplyAsync(() -> {
  System.out.println("Fetching the name");
  return "Shivam";
  }).thenAccept((String name) -> {
  System.out.println("Sending welcome email to " + name);
  });
  
  Completable future gets its thread from the frockjoinpool.common pool by default.


CompletableFuture 

Defination -> is class used for multithreading. It's a modern way to create multiple threads and run asynchronous task.

But we can do same with ExcutorService which has newFixedThreadPool connection so why do i need 
ExecutorServices uses Future for return but it has limitation which is solved by CompletableFuture

1. Future does not have callback function -> supplyAsync(() -> task) it is same as submit method in the future variable
![img.png](img.png)

2. Multiple Future can not be combined together - CompletableFuture provide thenCombine ---> var1.thenCombine(var2, (a,b) -> a+b).thenAccept((res) -> system.out.println(res));
   
3. Future can not be chained together - you can supply the result of one future to another future variables
   
![img_1.png](img_1.png)

thenApply and thenAccept - difference
thenApply can take input and can also take output
thenAccept can take input only no output

4. Future has poor exception handling
![img_2.png](img_2.png)

Benefit of CompletableFuture

1. Non-blocking callbacks: Unlike Future, we don't need to call get() to wait for results. We can use thenAccept() to execute callbacks when the task completes.

2. Combining multiple Futures: Using thenCombine(), we can combine results of two independent asynchronous tasks.

3. Chaining Futures: Using thenApply() and thenCompose(), we can pass the result of one asynchronous operation to another.

4. Better exception handling: Provides exceptionally(), handle() and whenComplete() to handle exceptions and failures.

5. Executing multiple tasks together: Using allOf() and anyOf(), we can execute multiple asynchronous tasks and wait for all or the first to complete.

