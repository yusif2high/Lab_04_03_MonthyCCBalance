public class Main {
    public static void main(String[] args) {
        double CreditCardBalance = 5000;
        double InterestRate;
              double MonthlyRate1 = 0;
        double MonthlyRate2 = 0;
        double BalanceMonth1;

MonthlyRate1 = 5000 * 0.17;
BalanceMonth1 = CreditCardBalance + MonthlyRate1;
MonthlyRate2 = BalanceMonth1 * 0.17;

System.out.println("The interest due the first month is " + MonthlyRate1);
System.out.println("The interest due the second month is " + MonthlyRate2);

    }
}

