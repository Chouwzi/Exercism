class DifferenceOfSquaresCalculator {

    int computeSquareOfSumTo(int input) {
        int sum = ((1 + input) * input) / (2);
        return (int) Math.pow(sum, 2);
    } 

    int computeSumOfSquaresTo(int input) {
        int result = 1;
        for (int i = 2; i <= input; i++) {
            result += Math.pow(i, 2);
        }
        return result;
    }

    int computeDifferenceOfSquares(int input) {
        return computeSquareOfSumTo(input) - computeSumOfSquaresTo(input);
    }

}
