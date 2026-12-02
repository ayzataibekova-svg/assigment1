import java.util.Scanner;
public class Ayzat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = 0;
        double expenses = 0;
        int warnings = 0;

        System.out.println("Enter transactions (STOP to finish):");

        while (true) {
            String line = sc.nextLine();
            if (line.equalsIgnoreCase("STOP")) {
                break;
            }

            double amount = -1;
            String[] words = line.split(" ");

            for (int i = 0; i < words.length; i++) {
                amount = findAmount(words[i]);
                if (amount != -1) {
                    break;
                }
            }

            String currency = findCurrency(line);
            String type = findType(line);
            String description = findDescription(line);

            if (amount == -1 || currency.equals("") || type.equals("Unknown")) {
                System.out.println("WARNING: " + line);
                warnings++;
                continue;
            }

            double result = convertToKGS(amount, currency);

            if (type.equals("Income")) {
                income += result;
            } else {
                expenses += result;
            }

            printTransaction(type, amount, currency, result, description);
            checkBigExpense(type, result);
        }

        printSummary(income, expenses, warnings);
        giveAdvice(income, expenses);
        checkSavingsGoal(income - expenses);
        sc.close();
    }

    // 1. Find amount
    public static double findAmount(String word) {
        String number = getNumberPart(word);
        if (isNumber(number)) {
            return Math.abs(Double.parseDouble(number.replace(",", ".")));
        }
        return -1;
    }

    // 2. Get number from word
    public static String getNumberPart(String word) {
        String number = "";
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (Character.isDigit(c) || c == '.' || c == ',') {
                number += c;
            } else if ((c == '+' || c == '-') && number.equals("")) {
                number += c;
            }
        }
        return number;
    }

    // 3. Check number
    public static boolean isNumber(String number) {
        if (number.equals("")) {
            return false;
        }
        int dots = 0;
        int digits = 0;
        for (int i = 0; i < number.length(); i++) {
            char c = number.charAt(i);
            if (Character.isDigit(c)) {
                digits++;
            } else if (c == '.' || c == ',') {
                dots++;
            } else if ((c == '+' || c == '-') && i == 0) {
            } else {
                return false;
            }
        }
        return digits > 0 && dots <= 1;
    }

    // 4. Find currency
    public static String findCurrency(String line) {
        String text = line.toLowerCase();
        if (text.contains("usd") || text.contains("$")) {
            return "USD";
        }
        if (text.contains("eur") || text.contains("€")) {
            return "EUR";
        }
        if (text.contains("kgs") || text.contains("som") || text.contains("сом") || text.contains("с.")) {
            return "KGS";
        }
        if (text.contains("rub") || text.contains("₽")) {
            return "RUB";
        }
        return "";
    }

    // 5. Find transaction type
    public static String findType(String line) {
        String text = line.toLowerCase();
        String number = findFirstNumber(line);
        if (number.startsWith("+")) {
            return "Income";
        }
        if (number.startsWith("-")) {
            return "Expense";
        }
        if (text.contains("received") || text.contains("salary") || text.contains("bonus") || text.contains("payment")) {
            return "Income";
        }
        if (text.contains("paid") || text.contains("spent") || text.contains("coffee") || text.contains("bought")) {
            return "Expense";
        }
        return "Unknown";
    }

    // 6. Find first number
    public static String findFirstNumber(String line) {
        String[] words = line.split(" ");
        for (int i = 0; i < words.length; i++) {
            String number = getNumberPart(words[i]);
            if (isNumber(number)) {
                return number;
            }
        }
        return "";
    }

    // 7. Find description
    public static String findDescription(String line) {
        String[] words = line.split(" ");
        String description = "";
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String text = word.toLowerCase();
            if (isNumber(getNumberPart(word))) {
                continue;
            }
            if (isCurrencyWord(text) || isTransactionWord(text)) {
                continue;
            }
            description += word + " ";
        }
        return description.trim();
    }

    // 8. Check currency word
    public static boolean isCurrencyWord(String word) {
        return word.equals("usd") || word.equals("eur") || word.equals("kgs") ||
                word.equals("rub") || word.equals("som") || word.equals("сом") ||
                word.equals("с.") || word.equals("$") || word.equals("€") ||
                word.equals("₽");
    }

    // 9. Check transaction word
    public static boolean isTransactionWord(String word) {
        return word.equals("received") || word.equals("paid") ||
                word.equals("spent") || word.equals("bought") ||
                word.equals("for");
    }

    // 10. Get exchange rate
    public static double getRate(String currency) {
        if (currency.equals("USD")) {
            return 87;
        }
        if (currency.equals("EUR")) {
            return 95;
        }
        if (currency.equals("RUB")) {
            return 0.90;
        }
        return 1;
    }

    // 11. Convert money to KGS
    public static double convertToKGS(double amount, String currency) {
        return amount * getRate(currency);
    }

    // 12. Print transaction
    public static void printTransaction(String type, double amount, String currency, double result, String description) {
        System.out.println(type + ": " + amount + " " + currency + " = " + result + " KGS");
        System.out.println("Description: " + description);
        System.out.println();
    }

    // 13. Print summary
    public static void printSummary(double income, double expenses, int warnings) {
        System.out.println("Total income: " + income + " KGS");
        System.out.println("Total expenses: " + expenses + " KGS");
        System.out.println("Balance: " + (income - expenses) + " KGS");
        System.out.println("Warnings: " + warnings);
    }

    // 14. Give savings advice
    public static void giveAdvice(double income, double expenses) {
        double balance = income - expenses;
        if (balance > 0) {
            System.out.println("Good job! You saved " + balance + " KGS.");
            System.out.println("Try to save 20% of your income!");
        } else if (balance < 0) {
            System.out.println("Warning! You spent more than you earned.");
            System.out.println("Try to reduce your expenses.");
        } else {
            System.out.println("You spent all your income.");
        }
    }

    // 15. Check big expenses
    public static void checkBigExpense(String type, double amount) {
        if (type.equals("Expense") && amount > 5000) {
            System.out.println("WARNING: This is a big expense!");
            System.out.println("Think before spending more money.");
        }
    }

    // 16. Check savings goal
    public static void checkSavingsGoal(double balance) {
        double goal = 10000;
        if (balance >= goal) {
            System.out.println("Congratulations! You reached your savings goal!");
        } else {
            System.out.println("You need " + (goal - balance) + " KGS more to reach your savings goal.");
        }
    }
}
