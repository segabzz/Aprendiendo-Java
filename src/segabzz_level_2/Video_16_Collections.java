package segabzz_level_2;

import java.util.*;

public class Video_16_Collections {
    public static void main(String[] args){

        /* COLLECTIONS */

        // Array
        String[] questions = new String[3];

        questions[0] = "Your wife loves you?";
        questions[1] = "Does your wife take care of you?";
        questions[2] = "Does your wife hugs you?";

        String[] answers = new String[3];

        answers[0] = "Of course, but I lover her even more";
        answers[1] = "Of course, because I'm just a little baby";
        answers[2] = "Of course, lots and lots of hugs";

        // List
        List<String> moreQuestions = new ArrayList<>(); // I's dynamic you don't need to put a specific number of items in that list
        moreQuestions.add("How old are you?");
        moreQuestions.add("What's your name?"); //You need to put .add to put in this case the String

        System.out.println(moreQuestions);

        List<Integer> pointsOnTest = new ArrayList<>(); // You can't put 'int' because it's a primitive type, it's 'Integer'
        pointsOnTest.add(28);
        pointsOnTest.add(56);
        pointsOnTest.add(84);

        System.out.println(pointsOnTest);

        // Set
        Set<String> countriesToVisit = new HashSet<>(); // You can put duplicate things in this type of collection
        countriesToVisit.add("France");
        countriesToVisit.add("London");
        countriesToVisit.add("Mexico");
        countriesToVisit.add("Japan");
        countriesToVisit.add("Japan"); // But only one 'Japan' will print in this case

        System.out.println(countriesToVisit);

        Map<String, Integer> countryToPopulationMap = new HashMap<>();
        int x = 0;
        int y = 1;
        countryToPopulationMap.put("USA", x + y);
        countryToPopulationMap.put("MEXICO", 28000);
        countryToPopulationMap.put("JAPAN", 280002828);
        countryToPopulationMap.put("AUSTRALIA", 282828280);

        System.out.println(countryToPopulationMap.get("USA"));
        System.out.println(countryToPopulationMap);

        for(int i = 0; i< moreQuestions.size(); i++){
            System.out.println(moreQuestions.get(i));
        }

        for (Map.Entry<String, Integer> entry : countryToPopulationMap.entrySet()){
            System.out.println("Key = " + entry.getKey() + " | Value = " + entry.getValue());
        }



    }
}
