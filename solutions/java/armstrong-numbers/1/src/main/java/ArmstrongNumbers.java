class ArmstrongNumbers {

    boolean isArmstrongNumber(int numberToCheck) {
        int pow = (int) Math.floor(Math.log10(numberToCheck));
        if (pow == 1) {
            return true; // 9^1 = 9
        }
        int tempNumber = numberToCheck;
        int result = 0;
        while (tempNumber > 0) {
            result += (int) Math.pow(tempNumber % 10, pow);
        }
        return result == numberToCheck;
    }

}
