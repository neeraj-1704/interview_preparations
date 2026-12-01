# Thread life cycle in the java 

![img.png](img.png)



# What is the deadlock , starvation , 

1.      Mutual Exclusion
2.       2. Hold and Wait
        3.   No Preemption
   4.       Circular Wait

How to Prevent Deadlock
1. Acquire Locks in the Same Order (Best Practice)
2. Use tryLock()
3. Keep Lock Scope Small
4. Avoid Nested Locks When Possible

How to Detect Deadlocks

    If your application appears to hang:
    Generate a thread dump using jstack <pid> or jcmd <pid> Thread.print.
    The JVM reports deadlocks if it detects them, showing which threads are waiting for which locks.
    You can also inspect thread dumps in tools like VisualVM or Java Mission Control.

# How to apply Locking in the java
    1 interinsic lock
            Synchrnized keyword
    2 externsic lock
            ReentrantLock
            ReentrantReadWriteLock
            lock
            Read
            

