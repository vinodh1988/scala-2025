Scala is a functional Programming language

Oop   vs fuctional programming

Functional programming - functions are objects and functions are assignable 
to variables


------------------------------------------------------------------


Blocking vs non blocking style. ( synchronous vs asynchronous way)
-------------------------------

Blocking Style (synchronous)
---------------
{
   
   line1
   line2
   line3. (resource - wait?) --- wait ---
   line4
   line5

}

Threads (multi threading)
if multiple threads uses same resources - (synchronization issues)

inter thread communication - thread syncronization - mechanism
----------------------------------------------------------------------------------------


Non blocking mechanism - Asynchronous programming
---------------------------------------------------


Single threaded in nature
--------------------

line1
line2
line3 ( resources - time consumming) - gives room to line4 and waits in the background
line4 (if not dependent on line3)
line5 (if not depenent on line3)

whenever the data is received for line3
and event is generated and the result of 
the event is store in a event loop after
all the instructions are executed when nothing
is there to execute instructions in the event loop will run


f1{
     l1
     l2 -- resource -l21,l22,l23
     l3

}

f2{
      fl1
      fl2 - resource -fl21, fl22, fl23
      fl3

}
f3 {
     f31 - resource -f311 pending
     f32
     f33
}

main()
f1
f2
f3

l1
l2 - (l2 result is pending)
l3
fl1
lf2 -(result is pending)
fl3
f31- (f32 result is pending)
f32
f33

Eventloop ----> lf2(fl21,fl22,fl23)
                g31(f311)
                l2(l21,l22,l23)


Asynchronous programming
---------------------------

Scala 

     Functional Programmming
     Does it support oop - YES
     Scala is blocking -multi threaded - priority -NO
     Asynchronous programming -(Reactive Programming)-- AKka Framework


     t1, t2,t3,t4 - multithreading

     x1,x2,x3,x4 - running in any random order
     but any instance on of them is running

     even play framework - most workflows are asynchronous
     based


     MVC


     requet --> Controller --> (MOdel)->Controller ---> View
                                    (Data-asynchronous)

    SCALA Prioritizes -(complete priority) -- immutability
          Problems solved in
          scala are data oriented, asynchronous, concurrent 
          and parallelism - to avoid data synchronization
          issues
          SCALA prioritizes - immutability


There are two keywords in scala to create variables

val -  to create immutable variables
var -  to create mutable variables (less priority - rarely we use)

