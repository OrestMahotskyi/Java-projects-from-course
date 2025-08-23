public class MinMaxFinder {
    public void printMaxNumber(int[] numbers) {
        if (numbers == null || numbers.length == 0){
            return;
        }
        int maxNumber = numbers[0];

        for(int currentNumber : numbers) {
            if(currentNumber > maxNumber) {
                maxNumber = currentNumber;
            }
        }
        System.out.println("Max number is:" + maxNumber);
    }
    public void printMinNumbers(int[] numbers) {
        if(numbers == null || numbers.length == 0) {
            return;
        }
        int minNumber = numbers[0];
        for(int current : numbers) {
            if(current <= minNumber) {
                minNumber = current;
            }
        }
        System.out.println("Min number is:" + minNumber);
    }

    public static void main(String[] args) {
        MinMaxFinder minMaxFinder = new MinMaxFinder();

        int[] numbers = {10, 4, 8, 1, 29, 32, 4, 11, 9};
        minMaxFinder.printMaxNumber(numbers);
        minMaxFinder.printMinNumbers(numbers);
    }
}
