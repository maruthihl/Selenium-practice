package com.example.workonPrograms;

public class StringAllign
 {
    public static void main(String[] args) {
        String input = "$442Maruthi2--1 is1 a car2";

        StringBuilder digits = new StringBuilder();
        StringBuilder letters = new StringBuilder();

        for (char ch : input.toCharArray()) 
        {
            if (Character.isDigit(ch)) 
            {
                digits.append(ch);
            } else if 
            (Character.isLetter(ch))
             {
                letters.append(ch);
            }
        }

        String result = digits.toString() + "$--" + letters.toString();
        System.out.println(result);
    }
}
