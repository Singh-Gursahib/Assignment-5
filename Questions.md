# Part 2 – Programming Questions [20 Marks]

## Question 4: Decision Tree (ID3) [10 Marks]

**Problem Statement**
Write a Java program to create a decision tree using the **ID3 algorithm**. Use entropy and information gain calculation to create subtrees.

**Dataset Description**
The dataset is used to predict a student’s grade in a first-year computer science programming course based on their records in Math, Statistics, Science, and English in high school. The program should read the dataset from a text file (CSV format) and print out the tree structure.

**Training Data**

| Math | Statistics | Science | English | (A+) grade in programming? |
| :--- | :--- | :--- | :--- | :--- |
| A | B | A- | A | No |
| A | B | A- | A+ | No |
| A+ | B | A- | A | Yes |
| B | B+ | A- | A | Yes |
| B | A | A | A | Yes |
| B | A | A | A+ | No |
| A+ | A | A | A+ | Yes |
| A | B+ | A- | A | No |
| A | A | A | A | Yes |
| B | B+ | A | A | Yes |
| A | B+ | A | A+ | Yes |
| A+ | B+ | A- | A+ | Yes |
| A+ | B | A | A | Yes |
| B | B+ | A- | A+ | No |

**Marking Criteria**
*   **[1 Mark]** Accepting CSV file and reading the training set correctly.
*   **[1 Mark]** Writing the code that calculates the entropy and information gain correctly.
*   **[1 Mark]** Writing the loop condition that checks if a solution is found.
*   **[6 Marks]** Writing the core of the ID3 search, including recursive functions to build the subtrees and exclude visited nodes.
*   **[1 Mark]** Writing the code that prints out the solution correctly.

*(Note: Submit both the input data (CSV) file and the screenshots showing the outputs of your program)*

---

## Question 5: Simple Perceptron [10 Marks]

**Problem Statement**
Write a Java code to implement the main functions of a simple perceptron. The target perceptron has three inputs and one output.

**Dataset Description**
This perceptron is used to analyze data from sensor inputs and, based on the analysis, classifies alarms as true or fake.

| Instances | Sensor 1 | Sensor 2 | Sensor 3 | Alarm |
| :--- | :--- | :--- | :--- | :--- |
| Instance 1 | Off | Off | On | Fake |
| Instance 2 | On | On | On | Real |
| Instance 3 | On | Off | On | Real |
| Instance 4 | Off | On | On | Fake |

**Implementation Requirements**
Write the Java code for the following two public classes:

### 1. Class: `Forward_Propagation`
This class implements the forward propagation flow. The class does the following:

1.  Defines the inputs and outputs as double arrays in the code:
    ```java
    double[][] inputs = new double[][]{
        {0, 0, 1},
        {1, 1, 1},
        {1, 0, 1},
        {0, 1, 1}
    };

    double[][] outputs = new double[][]{
        {0},
        {1},
        {1},
        {0}
    };
    ```
2.  Generates the initial weights and bias using `Math.random()`.
3.  Calculates the outputs of a given input set.

### 2. Class: `Train_Test`
This class runs the training loop **1000 times**. Note that the training phase includes calculating the output and then updating the bias and weights accordingly.

After completing the training, it will test the following instance to see if the alarm is real or fake and prints the output on the screen:

**Test Instance:**
| Instance | Sensor 1 | Sensor 2 | Sensor 3 |
| :--- | :--- | :--- | :--- |
| Instance 5 | Off | Off | Off |

**Instructions**
After writing the function, create a main program and call the two methods in the main program. Students can import an external library and use built-in methods to calculate the sigmoid function and its derivative.

**Marking Criteria**
*   **[1 Mark]** Correct implementation of the main program and calls to the two methods.
*   **[2 Marks]** Calculating the sigmoid and its derivative correctly. Students can import external library and use a built-in method to do this task.
*   **[2 Marks]** Adjust weights correctly.
*   **[2 Marks]** Correct implementation of the `Train_Test` method (including the loop and output calculations).
*   **[1 Mark]** Correct prediction of the test instance.
*   **[2 Marks]** Correct code integration and printing out the test results at the terminal.

*(Note: Submit also the screenshots showing the outputs of your program)*