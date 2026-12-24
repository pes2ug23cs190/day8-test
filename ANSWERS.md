# Day 8 test: Favaz Ahmed Alam

## Q1
Prediction:
true
false
true
Reason: s1 and s2 are string literals so Java puts them in the string pool and both point to the same object (s1 == s2 is true). s3 uses new String("java"), creating a separate object on the heap (s1 == s3 is false). equals() compares the actual text inside the strings, not memory references, so s1.equals(s3) is true.
Actual output:
true
false
true
Right, because == compares references while equals() compares string content.

## Q2
Prediction:
3.0
Reason: Both total and count are int, so total / count does integer division first (7 / 2 = 3), dropping the .5 before assigning to double.
Fix: double average = (double) total / count;
Actual output:
3.0 (before fix) / 3.5 (after fix)
Right, because integer division truncates the decimal part before converting to double.

## Q3
Prediction:
500
500
Reason: Account y = x makes both x and y point to the same object, so y.balance = 500 changes that shared object and x.balance prints 500. Then y = new Account() makes y point to a brand-new object without affecting x, so x.balance is still 500.
Actual output:
500
500
Right, because assigning an object copies the reference, not the object itself.

## Q4
Prediction:
A
C
1
Reason: The try block prints "A" and prepares to return 1, but Java runs the finally block before exiting the method. So "C" prints next, and only then does check() return 1 to main, which prints 1.
Actual output:
A
C
1
Right, because finally always executes before the method actually returns.

## Q5
Prediction:
L2 start
L3 start
Caught in main
Done
Reason: 5 / 0 throws an ArithmeticException inside level3(), immediately stopping it. Since level2() has no try/catch, the exception climbs straight up to main().
Skipped lines & why: "L3 end" and "L2 end" are skipped because execution jumps straight to the matching catch block in main().
If level2 had its own try/catch around level3(): level2() would catch the exception, "L3 end" would still be skipped, "L2 end" would run, and the catch block in main() would not run.
Actual output:
L2 start
L3 start
Caught in main
Done
Right, because the exception unwinds the call stack until a matching catch block is found.

## Q6
- a) The railway's booking server doesn't respond: Checked — External network failure outside the programmer's control that the caller should explicitly handle (e.g., retry or show an error).
- b) A programmer passes null as the passenger name: Unchecked — Programming bug / invalid argument (IllegalArgumentException or NullPointerException) that should be fixed in code.
- c) The train is full when the user tries to book: Checked — Expected business condition during booking that the calling code must explicitly handle and report to the user.
- d) Code tries to read seat number 120 from an array of 100 seats: Unchecked — ArrayIndexOutOfBoundsException caused by a logic bug in the code.

## Q7
Compiles? No.
Which line fails & why: a.fetch(); fails to compile because the compiler checks methods using the reference type (Animal), and Animal does not have a fetch() method.
If deleted, what prints & why: a.sound() prints Woof because of runtime polymorphism—Java calls the overridden method on the actual object (Dog) at runtime.
Safe way to call fetch():
if (a instanceof Dog d) {
d.fetch();
}
Actual output:
Does not compile on a.fetch(); (Woof if that line is removed).
Right, because reference type controls what compiles, while actual object type controls which overridden method runs.


## Part 2 — A1 Questions
- Why not multiply 350 by 4.50 / how code avoids double-charging: Slab billing charges different rates for different ranges of units; the code adds the fixed cost of completed lower slabs and only multiplies the remaining units above each threshold (e.g., `units - 200` for the 201–400 slab).
- Situation where returning instead of printing is more useful: When the caller needs to use the bill amount in further calculations, like summing monthly bills for multiple houses, applying a late fee, or saving it to a database.

## Part 2 — A2 Questions
- Likely mistake for 66.00: Integer division (`sum / marks.length`) was done before assigning to `double`, which truncated `66.857...` to `66` before formatting.
- Behavior on {91, 91, 60} (91 vs 60) & defense: Because of `m != max`, my logic returns `60`. That makes sense when asking for the second-highest *distinct* score (the runner-up value below the top score of 91).
- Why reverse loop stops at middle / what happens if it goes to end: Each iteration swaps a pair from the front and back; stopping at `length / 2` swaps every pair once. If it ran to the end, it would swap every pair back and leave the array unchanged.