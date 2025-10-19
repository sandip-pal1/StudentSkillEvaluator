import java.util.Scanner;

public class StudentSkillEvaluator {

    // Method to calculate grade based on average score
    public static String calculateGrade(double avg) {
        if (avg >= 90) return "A (Excellent)";
        else if (avg >= 75) return "B (Good)";
        else if (avg >= 60) return "C (Average)";
        else if (avg >= 40) return "D (Needs Improvement)";
        else return "F (Fail)";
    }

    // Method to generate personalized feedback
    public static String feedback(String grade) {
        if (grade.startsWith("A")) return "Outstanding performance! Keep it up 👏";
        else if (grade.startsWith("B")) return "Good job! You’re doing great 👍";
        else if (grade.startsWith("C")) return "Satisfactory work. Focus on improvement 💪";
        else if (grade.startsWith("D")) return "Needs attention. Work on your weak areas 🧠";
        else return "Don’t lose hope! Study harder and you’ll improve next time 💫";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("🎓 Welcome to Student Skill Evaluator!");
        System.out.println("This program assesses student performance based on skill marks.\n");

        // Take basic student details
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        // Define skill areas
        String[] skills = {"Programming", "Communication", "Problem Solving", "Teamwork", "Creativity"};
        double[] marks = new double[skills.length];
        double total = 0;

        // Take marks for each skill
        for (int i = 0; i < skills.length; i++) {
            while (true) {
                System.out.print("Enter marks for " + skills[i] + " (0–100): ");
                try {
                    double score = Double.parseDouble(scanner.nextLine());
                    if (score < 0 || score > 100) {
                        System.out.println("⚠️ Invalid input! Please enter a number between 0 and 100.");
                    } else {
                        marks[i] = score;
                        total += score;
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ Please enter a valid numeric value!");
                }
            }
        }

        // Calculate average and grade
        double average = total / skills.length;
        String grade = calculateGrade(average);
        String feedback = feedback(grade);

        // Display results
        System.out.println("\n==================== STUDENT REPORT ====================");
        System.out.printf("👤 Name: %s%n", name);
        System.out.printf("🆔 ID: %s%n", id);
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < skills.length; i++) {
            System.out.printf("%-20s : %.2f%n", skills[i], marks[i]);
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("Total Marks         : %.2f%n", total);
        System.out.printf("Average Score       : %.2f%n", average);
        System.out.printf("Grade               : %s%n", grade);
        System.out.println("--------------------------------------------------------");
        System.out.println("💬 Feedback: " + feedback);
        System.out.println("========================================================");

        System.out.println("\n✅ Evaluation complete. Thank you!");
        scanner.close();
    }
}

