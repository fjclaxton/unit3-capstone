# Design explanation

**Why is this topic personal or humorous to you?**
I choose to write my class structure related to comic books because it's a hobby I have recently enjoyed.
Currently I am the president the of the comic book club at Ballard.
**What does each class represent and why does the primary class contain an object of the second class?**
I thought that the primary represents a total overview of a collection, and the secondary class represents a single comic book.
I choose to have the primary class contain an object of the second class because every collector has a favorite book in their collection.
**What defaults does your no-argument constructor use, and why?**
I decided to create a basic collection with just the owner, total value, amount of comics, and is insured because it is the bare minimum needed to know about a collection.
**What is the purpose of your third constructor? Which arguments does it accept?**
My third constructor uses all the same of the previous contructor, but it adds the favorite comic because all good collectors have a favorite comic.
**How do you ensure the creation counter increases exactly once per object?**
I had it only increase on the first constructor because when the constructor overload happens, the first ones always run before the last ones.
**What does your tester demonstrate?**
It creates two classes, and it prints out the name, favorite comic, and amount of comics for each collection.
