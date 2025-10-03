package segabzz_level_2;

import java.util.Scanner;

public class video_15_Methods {
    // MAIN METHOD
    public static void main(String[] args){
        /* METHODS */

        // Going Beyond the main method!
        String[] questions = new String[3];

        questions[0] = "Your wife loves you?";
        questions[1] = "Does your wife take care of you?";
        questions[2] = "Does your wife hugs you?";

        String[] answers = new String[3];

        answers[0] = "Of course, but I lover her even more";
        answers[1] = "Of course, because I'm just a little baby";
        answers[2] = "Of course, lots and lots of hugs";

        // This is created thanks to "Extract" from when you write the same method multiple times
        /*
        * for(int c = 1; c < 1; c++){
        *   questionsAndAnswersXTimes(questions, answers);
        * }
        * for(int c = 2; c < 1; c++){
        *   questionsAndAnswersXTimes(questions, answers);
        * }
        * for(int c = 3; c < 1; c++){
        *   questionsAndAnswersXTimes(questions, answers);
        * }
        * for(int c = 4; c < 1; c++){
        *   questionsAndAnswersXTimes(questions, answers);
        * }
        */
        // From above you get the option to "Extract" after you select one For completed.
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        questionsAndAnswersXTimes(x, questions, answers);
        questionsAndAnswersXTimes(2, questions, answers);
        questionsAndAnswersXTimes(3, questions, answers);
        questionsAndAnswersXTimes(4, questions, answers);

    }

    // The method that you will use X times in the main method above
    public static void questionsAndAnswers (String[] questions, String[] answers){
        for(int i = 0; i < 3; i++){
            System.out.println("Question: " + questions[i] + " Answer " + answers[i]);
        }
        System.out.println("----");
    }

    // This method it's the one that will use the X times method to do the X times more simple in the main method
    private static void questionsAndAnswersXTimes(int x, String[] questions, String[] answers) {
        for (int n = 0; n < x; n++) {
            questionsAndAnswers(questions, answers);
            System.out.println(n);
        }
    }

    public static int sum(int x, int y){
        return x + y; // This is the integer return
    }// You need to return an integer because it's the data type of this method in the beginning



}
