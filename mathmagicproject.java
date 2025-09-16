public class MathMagic {
    public static void main(String[] args) {

        // Step 1: Choose any integer other than 0
        int myNumber = 5; // Original number

        // Step 2: Multiply the original number by itself
        int stepOne = myNumber * myNumber;

        // Step 3: Add the original number to the result
        int stepTwo = stepOne + myNumber;

        // Step 4: Divide the result by the original number
        int stepThree = stepTwo / myNumber;

        // Step 5: Add 17 to the result
        int stepFour = stepThree + 17;

        // Step 6: Subtract the original number
        int stepFive = stepFour - myNumber;

        // Step 7: Divide by 6
        int stepSix = stepFive / 6;

        // Step 8: Print the final result
        System.out.println("The magic number is: " + stepSix);
    }
}
