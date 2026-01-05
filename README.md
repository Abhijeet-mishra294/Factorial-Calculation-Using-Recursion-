# Factorial-Calculation-Using-Recursion-

A simple program that demonstrates the concept of Recursion by calculating the factorial of a non-negative integer. 
This project is useful for understanding how functions call themselves to solve smaller instances of a problem.

🧮 Mathematical Concept

The factorial of a non-negative integer $n$, denoted by $n!$, is the product of all positive integers less than or equal to n.
The formal definition is

                            n!=n*(n-1)*(n-2)*...*1

Special Case
By definition, the factorial of zero is:

                                            0!=1

⚙️ How It Works (Recursion Logic)
This program solves the problem using two main components of recursion:

1. The Base Case: The condition that stops the recursion.
   - If n=0 or n=1, return 1.
 
2. The Recursive Step: The function calls itself with a modified parameter
   - Return n * factorial(n-1).

Visualization
If we calculate factorial(5), the execution flow looks like this:

    Plaintext
    
                       factorial(5)
                          └── 5 * factorial(4)
                                └── 4 * factorial(3)
                                      └── 3 * factorial(2)
                                            └── 2 * factorial(1)
                                                  └── 1 (Base Case Reached)
                        ---------------------------------------------------
                        Result propagates up: 1 * 2 * 3 * 4 * 5 = 120

🚀 Getting Started
Prerequisites
 -  A code editor (VS Code, IntelliJ, Eclipse, etc.)

 -  [Insert Language, e.g., Java/Python/C++] installed on your machine.

How to Run
 1. Clone the repository:

        Bash
        git clone https://github.com/your-username/factorial-recursion.git

 2. Navigate to the directory:

         Bash
         cd factorial-recursion

 3. Compile/Run:

- For Java: javac Factorial.java then java Factorial

- For Python: python factorial.py

- For C++: g++ main.cpp -o main then ./main   


💻 Usage Example

          Plaintext

          --- Factorial Calculator ---
          Enter a number: 5

          Calculation: 5!
          Result: 120


⚠️ Limitations
- Stack Overflow: For extremely large numbers, the recursion depth may exceed the stack limit,      causing a crash.

- Integer Overflow: Factorials grow very rapidly. In standard integer types, inputting a number     larger than 12 (for 32-bit int) or 20 (for 64-bit long) may result in incorrect values due to    overflow.


🤝 Contributing
Feel free to fork this project and add features like:

- Iterative approach comparison.

- Handling large numbers (using BigInteger).

- Memoization to optimize performance.          
