# Day 8 test: Favaz Ahmed Alam

## Q1
Prediction:
true
false
true
Reason: s1 and s2 are literals so they share the same string pool object. s3 uses new String so it makes a separate object, which is why == is false. equals() checks the actual text so it returns true.
Actual output:
true
false
true
Right, because == checks reference and equals checks the word itself.

## Q2
Prediction:
3.0
Reason: total and count are both ints, so 7 / 2 gives 3 first and only after that it gets stored in a double.
Fix: double average = (double) total / count;
Actual output:
3.0 before fix, 3.5 after fix
Right, integer division drops the .5.

## Q3
Prediction:
500
500
Reason: y = x makes both point to the same Account object, so changing y.balance updates x.balance too. Then y = new Account() gives y a new object, so x is unaffected and stays 500.
Actual output:
500
500
Right, both references pointed to the same object initially.

## Q4
Prediction:
A
C
1
Reason: try prints A and hits return 1, but finally still runs before the method exits, so C prints first and then 1 is returned to main.
Actual output:
A
C
1
Right, finally runs before returning.

## Q5
Prediction:
L2 start
L3 start
Caught in main
Done
Reason: 5 / 0 throws ArithmeticException in level3 and stops it there. level2 doesn't catch it so it goes up to main.
Skipped lines: "L3 end" and "L2 end" get skipped because it jumps straight to catch in main.
If level2 had try/catch around level3: level2 would catch it, so L3 end is still skipped, L2 end would print, and main's catch wouldn't run.
Actual output:
L2 start
L3 start
Caught in main
Done
Right, exception bubbles up until caught.

## Q6
a) Checked - server timeout is outside our control so the code should handle it (retry or show message).
b) Unchecked - passing null is a coding mistake, should be fixed instead of catching everywhere.
c) Checked - train being full is a normal case during booking that we need to handle and tell the user.
d) Unchecked - accessing seat 120 in a 100-seat array is an index bug in the code.

## Q7
Compiles? No.
Which line fails & why: a.fetch() fails because the reference type is Animal, and Animal doesn't have a fetch() method.
If deleted: a.sound() prints Woof since the actual object at runtime is Dog.
Safe way to call fetch(): check with instanceof first, then cast:
if (a instanceof Dog d) {
d.fetch();
}
Actual output:
Compile error on a.fetch(); prints Woof without that line.
Right, reference type decides what compiles and object type decides which overridden method runs.

## Part 2 — A1 Questions
- Why not multiply 350 by 4.50: it's slab-based pricing, so the first 100 are free and next 100 are Rs 2.25. My code adds the fixed amounts for earlier slabs and only multiplies the extra units above each limit.
- Why return instead of print: useful if you want to reuse the number later, like adding bills together or storing it somewhere.

## Part 2 — A2 Questions
- Likely mistake for 66.00: they did integer division (sum / marks.length) before storing in a double, so 66.857 became 66.
- {91, 91, 60}: my code gives 60 because of m != max. Makes sense if we want the second-highest distinct mark.
- Why stop at middle when reversing: each loop swaps a pair from both ends, so going past the middle would just swap them back to the original order.

## Part 3 — Booking Questions
- Why no setter for phone: phone is used to identify the customer in equals and hashCode. If it changed after booking, lookups would break.
- Why ticketsFor counts 2: ticketsFor uses equals() which compares phone numbers, not memory addresses. If it used == it would only count 1.
- Why equals and hashCode together: HashSet/HashMap check hashCode first to find the bucket before calling equals. Without hashCode, equal objects might not be found.
- Why Ticket is abstract: a plain Ticket doesn't have a real type or price, so creating new Ticket() wouldn't make sense.
- Checked vs unchecked: seat already booked is a normal booking issue the caller should handle (checked). Seat 15 out of 10 is an invalid input bug (unchecked).
- Regular raised to 180: only 1 class (RegularTicket) needs to change. StudentTicket uses super.price() so it automatically becomes 144.0.

## Part 4 — Git Questions
- Why use a branch instead of main: keeps main stable so teammates don't get broken or half-done code before it's reviewed.
- git log --oneline count: 4 commits before this Part 4 commit (5 total after). Only the initial commit (f56f0ad Initial commit: add README) is on main.