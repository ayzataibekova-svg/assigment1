# Project: Personal Finance Tracker
##Screenshot
![My project](images/%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-12-04%20%D0%B2%2023.00.27.png)


## Prepared By:
Ayzat

## Presentation Link

[present](https://canva.link/31eq9m57hr288s2https://canva.link/31eq9m57hr288s2)

## Video Link

[video](https://github.com/ayzataibekova-svg/assigment1/blob/ed96aa5356304f8b55e608516f742e3c6d622695/video1021845019.mp4)

## Description

This **project** is about a **income** **and** **expense**.

This program helps users manage their money by tracking income and expenses.

Users can enter transactions in different currencies, such as USD, EUR, RUB, and KGS. The program converts all amounts into Kyrgyz Som (KGS) and calculates the total income, expenses, and balance.

## Features

- Add income and expenses.
- Detect transaction amounts.
- Identify different currencies.
- Convert money into KGS.
- Calculate total income and expenses.
- Show the remaining balance.
- Warn users about large expenses.
- Give simple savings advice.
- Check savings goals.
- Count invalid transactions.

## Functions

The project uses 16 functions:

1. `findAmount()` – finds the transaction amount.
2. `getNumberPart()` – extracts numbers from words.
3. `isNumber()` – checks if a value is a valid number.
4. `findCurrency()` – detects the currency.
5. `findType()` – identifies income or expense.
6. `findFirstNumber()` – finds the first number in a transaction.
7. `findDescription()` – finds the transaction description.
8. `isCurrencyWord()` – checks currency names.
9. `isTransactionWord()` – checks transaction words.
10. `getRate()` – returns the exchange rate.
11. `convertToKGS()` – converts money into KGS.
12. `printTransaction()` – displays transaction information.
13. `printSummary()` – displays the final financial summary.
14. `giveAdvice()` – gives savings advice.
15. `checkBigExpense()` – warns about large expenses.
16. `checkSavingsGoal()` – checks the savings goal.

## Algorithms

The program uses several basic Java concepts:

- `while` loop to enter multiple transactions.
- `for` loop to search through words.
- `if-else` statements to check conditions.
- Methods to organize the code.
- String methods to process user input.
- Mathematical operations to calculate money.
- Arrays to store words from transactions.

## This is the code I learned

**1. Finding a number:**

```java
public static double findAmount(String word) {
    String number = getNumberPart(word);
    if (isNumber(number)) {
        return Math.abs(Double.parseDouble(number.replace(",", ".")));
    }
    return -1;
}
```

**2. Converting currency:**

```java
public static double convertToKGS(double amount, String currency) {
    return amount * getRate(currency);
}
```

## Screenshots

Add screenshots of your program here.

Example:

- Main program input
- Transaction results
- Financial summary
- Savings advice
- Big expense warning

## Tests

![My project](images/%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-12-05%20%D0%B2%2014.14.03.png)
![screen](images/%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-12-06%20%D0%B2%2021.12.48.png)
## Conclusion

During this project, I learned how to use Java methods, loops, conditions, arrays, and String methods.

I also learned how to work with user input, process transactions, and perform mathematical calculations.

This project helped me understand how programming can be used in everyday life and how to manage personal finances.
