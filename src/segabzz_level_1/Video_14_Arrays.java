package segabzz_level_1;

public class Video_14_Arrays {
    public static void main(String[] args){

        /* ARRAYS */

        //The old and firm way of writing a list of questions
        String question1 = "Your wife loves you?";
        String question2 = "Does your wife take care of you?";
        String question3 = "Does your wife hugs you?";

        String answer1 = "Of course, but I lever her even more";
        String answer2 = "Of course, because I'm just a little baby";
        String answer3 = "Of course, lots a lots of hugs";

        // Array way
        String[] questions = new String[3]; // Array is a "List" of things, this things can be like the code, questions, names, answers, etc.

        questions[0] = "Your wife loves you?";
        questions[1] = "Does your wife take care of you?";
        questions[2] = "Does your wife hugs you?";

        String[] answers = new String[3]; // You can do a lot of arrays if you want, it doesn't matter :D

        answers[0] = "Of course, but I lover her even more";
        answers[1] = "Of course, because I'm just a little baby";
        answers[2] = "Of course, lots and lots of hugs";

        // Normal for loop
        for (int i = 0; i < questions.length; i++){ // Will print in this case "questions" and "answers" from the Arrays
            int numberList = i + 1;
            System.out.println("\nQuestion "+ numberList + ": "+ questions[i] + " \nAnswers: "+ numberList + ": " + answers[i]);
        }

        // For Each Loop
        for(String question : questions) { // Will ONLY print in this case the "questions" from the Arrays
            System.out.println("\n"+question);
        }
    }
}
