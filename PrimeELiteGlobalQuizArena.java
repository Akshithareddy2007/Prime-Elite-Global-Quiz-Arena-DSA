import java.util.*;

/**
 * Prime Elite Global Quiz Arena
 * A console-based quiz platform with three distinct arenas.
 */
public class PrimeELiteGlobalQuizArena {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<User> leaderboard = new ArrayList<>();
    private static User currentUser = null;

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("  PRIME ELITE GLOBAL QUIZ ARENA (PEGQA)  ");
        System.out.println("==========================================");
        System.out.println("Where knowledge meets strategy – compete with the brightest minds!");

        // User registration
        System.out.print("\nEnter your name to enter the Arena: ");
        String name = scanner.nextLine().trim();
        currentUser = new User(name);
        leaderboard.add(currentUser);
        System.out.println("Welcome, " + currentUser.getName() + "! Your journey begins now.\n");

        boolean exit = false;
        while (!exit) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ", 1, 4);
            switch (choice) {
                case 1:
                    startQuiz();
                    break;
                case 2:
                    viewLeaderboard();
                    break;
                case 3:
                    viewInstructions();
                    break;
                case 4:
                    exit = true;
                    System.out.println("Thank you for competing in the Arena. Until next time!");
                    break;
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Start Quiz");
        System.out.println("2. View Leaderboard");
        System.out.println("3. View Instructions");
        System.out.println("4. Exit");
    }

    private static void startQuiz() {
        System.out.println("\n--- CHOOSE YOUR ARENA ---");
        System.out.println("1. Esports‑Style League (Fast‑paced, power‑ups)");
        System.out.println("2. Academic Challenge (Expert‑crafted, rigorous)");
        System.out.println("3. Gamified Trivia (Fun, casual, global)");
        int arenaChoice = getIntInput("Select arena: ", 1, 3);

        String arenaName;
        List<Question> questions;
        switch (arenaChoice) {
            case 1:
                arenaName = "Esports‑Style League";
                questions = getEsportsQuestions();
                break;
            case 2:
                arenaName = "Academic Challenge";
                questions = getAcademicQuestions();
                break;
            case 3:
                arenaName = "Gamified Trivia";
                questions = getGamifiedQuestions();
                break;
            default:
                return;
        }

        System.out.println("\nEntering the " + arenaName + "...");
        System.out.println("You will be asked " + questions.size() + " questions. Let's begin!\n");

        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("Q" + (i + 1) + ": " + q.getQuestion());
            String[] options = q.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println("   " + (j + 1) + ". " + options[j]);
            }
            int answer = getIntInput("Your answer (1-" + options.length + "): ", 1, options.length);
            if (answer == q.getCorrectOptionIndex()) {
                score++;
                System.out.println("✅ Correct!\n");
            } else {
                System.out.println("❌ Wrong. The correct answer was: " + options[q.getCorrectOptionIndex() - 1] + "\n");
            }
        }

        currentUser.addScore(score);
        System.out.println("Quiz finished! Your score: " + score + "/" + questions.size());
        System.out.println("Total score: " + currentUser.getTotalScore());
    }

    private static void viewLeaderboard() {
        System.out.println("\n--- LEADERBOARD (Global Elite) ---");
        if (leaderboard.isEmpty()) {
            System.out.println("No contenders yet. Be the first!");
        } else {
            // Sort by total score descending
            leaderboard.sort((u1, u2) -> Integer.compare(u2.getTotalScore(), u1.getTotalScore()));
            System.out.printf("%-20s %s\n", "Name", "Total Score");
            System.out.println("------------------------------");
            for (User user : leaderboard) {
                System.out.printf("%-20s %d\n", user.getName(), user.getTotalScore());
            }
        }
    }

    private static void viewInstructions() {
        System.out.println("\n--- ARENA INSTRUCTIONS ---");
        System.out.println("• Choose your arena: Esports, Academic, or Gamified.");
        System.out.println("• Each arena has 5 multiple‑choice questions.");
        System.out.println("• Enter the number of your answer (1‑4).");
        System.out.println("• Each correct answer gives you 1 point.");
        System.out.println("• Your total score accumulates across all quizzes.");
        System.out.println("• Climb the global leaderboard and prove your intellect!");
    }

    // Helper to get integer input within a range
    private static int getIntInput(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Question banks for each arena
    private static List<Question> getEsportsQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question("Which game is known as the flagship title of the esports organization Fnatic?",
                new String[]{"League of Legends", "Dota 2", "Counter‑Strike", "Overwatch"}, 1));
        list.add(new Question("In esports, what does 'FPS' stand for?",
                new String[]{"First‑Person Shooter", "Frames Per Second", "Fast Player Strategy", "Fighting Play Style"}, 1));
        list.add(new Question("Which country won the first League of Legends World Championship?",
                new String[]{"South Korea", "China", "Europe", "North America"}, 3)); // Europe (Fnatic)
        list.add(new Question("What is the maximum number of players in a standard CS:GO team?",
                new String[]{"4", "5", "6", "7"}, 2));
        list.add(new Question("Which of these is a famous esports award?",
                new String[]{"Oscar", "Emmy", "The Game Awards", "Pulitzer"}, 3));
        return list;
    }

    private static List<Question> getAcademicQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question("What is the chemical symbol for gold?",
                new String[]{"Go", "Gd", "Au", "Ag"}, 3));
        list.add(new Question("Who wrote '1984'?",
                new String[]{"Aldous Huxley", "George Orwell", "Ray Bradbury", "Jules Verne"}, 2));
        list.add(new Question("What is the square root of 144?",
                new String[]{"10", "11", "12", "13"}, 3));
        list.add(new Question("Which planet is known as the Red Planet?",
                new String[]{"Venus", "Mars", "Jupiter", "Saturn"}, 2));
        list.add(new Question("In what year did the Titanic sink?",
                new String[]{"1912", "1905", "1898", "1921"}, 1));
        return list;
    }

    private static List<Question> getGamifiedQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question("Which movie features the quote 'To infinity and beyond!'?",
                new String[]{"Toy Story", "Finding Nemo", "Shrek", "The Incredibles"}, 1));
        list.add(new Question("What is the most popular social media platform as of 2025?",
                new String[]{"TikTok", "Instagram", "Facebook", "X (Twitter)"}, 1)); // just an example
        list.add(new Question("Which band sang 'Bohemian Rhapsody'?",
                new String[]{"The Beatles", "Led Zeppelin", "Queen", "Pink Floyd"}, 3));
        list.add(new Question("What is the highest‑grossing film of all time (unadjusted)?",
                new String[]{"Avatar", "Avengers: Endgame", "Titanic", "Star Wars: The Force Awakens"}, 1)); // Avatar
        list.add(new Question("Which food is traditionally eaten on Thanksgiving in the US?",
                new String[]{"Pizza", "Turkey", "Hamburger", "Sushi"}, 2));
        return list;
    }
}

/**
 * Represents a quiz question with multiple options.
 */
class Question {
    private final String question;
    private final String[] options;
    private final int correctOptionIndex; // 1‑based

    public Question(String question, String[] options, int correctOptionIndex) {
        this.question = question;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }

    public String getQuestion() { return question; }
    public String[] getOptions() { return options; }
    public int getCorrectOptionIndex() { return correctOptionIndex; }
}

/**
 * Represents a user (player) with name and total score.
 */
class User {
    private final String name;
    private int totalScore;

    public User(String name) {
        this.name = name;
        this.totalScore = 0;
    }

    public String getName() { return name; }
    public int getTotalScore() { return totalScore; }
    public void addScore(int score) { this.totalScore += score; }
}