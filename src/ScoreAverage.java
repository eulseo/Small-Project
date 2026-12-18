public class ScoreAverage {

    public static void main(String[] args) {
        int[] score = {60, 70, 80, 90};

        int sum = sum(score);
        double average = average(sum,score);

        System.out.println("sum = " + sum);
        System.out.println("average = " + average);
    }

    public static int sum(int[] score){
        int sum = 0;
        for (int i = 0; i < score.length; i++) {
            System.out.println(score[i]);
            sum += score[i];
        }
        return sum;
    }

    public static double average(int sum, int[] score){
        return (double) sum / score.length;
    }
}
