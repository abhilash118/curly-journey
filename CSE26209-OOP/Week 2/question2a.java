import java.util.Scanner;
class question2a {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("Enter restaurant name: ");
        String restaurantName = input.nextLine();
        System.out.print("Enter bil amount: ");
        double billAmount = input.nextDouble();
        System.out.print("Enter tip percentage: ");
        double tipPercentage = input.nextDouble();
        System.out.print("Enter number of people: ");
        int numberOfPeople = input.nextInt();
        double tipAmount = billAmount * (tipPercentage / 100);
        double totalAmount = billAmount + tipAmount;
        double amountPerPerson = totalAmount / numberOfPeople;
        System.out.println("Restaurant Name: " + restaurantName);
        System.out.printf("Bill Amount: %.2f\n", billAmount);
        System.out.printf("Tip Amount: %.2f\n", tipAmount);
        System.out.printf("Total Amount: %.2f\n", totalAmount);
        System.out.printf("Amount Per Person: %.2f\n", amountPerPerson);
        input.close();
    }
}