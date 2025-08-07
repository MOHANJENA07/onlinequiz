package com.mohan.quiz;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Question> questions = new ArrayList<>();

        questions.add(new Question("What is 2 + 2?", new String[]{"3", "4", "5", "6"}, 1));
        questions.add(new Question("Which language is this quiz in?", new String[]{"Python", "Java", "C++", "JavaScript"}, 1));
        questions.add(new Question("What is the capital of France?", new String[]{"Berlin", "London", "Paris", "Madrid"}, 2));

        Quiz quiz = new Quiz(questions);

        // Optional: Timer for 30 minutes
        TimerUtil timer = new TimerUtil(30); // 30 minutes
        timer.start();

        System.out.println("Welcome to the MCQ Quiz! You have 30 minutes to complete.");

        Scanner scanner = new Scanner(System.in);
        int currentQuestion = 0;
        while (currentQuestion < questions.size()) {
            if (timer.isTimeUp()) {
                System.out.println("\nTime's up! The quiz will now end.");
                break;
            }

            Question q = questions.get(currentQuestion);
            System.out.println("Q" + (currentQuestion + 1) + ": " + q.getQuestionText());
            String[] opts = q.getOptions();
            for (int j = 0; j < opts.length; j++) {
                System.out.println((j + 1) + ". " + opts[j]);
            }

            System.out.print("Enter your answer (1-" + opts.length + "): ");
            int answer;
            try {
                answer = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Skipping question.\n");
                currentQuestion++;
                continue;
            }

            if (answer - 1 == q.getCorrectOptionIndex()) {
                quiz.incrementScore();
            }

            currentQuestion++;
            System.out.println();
        }
        scanner.close();

        System.out.println("Quiz completed! Your score: " + quiz.getScore() + "/" + questions.size());
    }
}
