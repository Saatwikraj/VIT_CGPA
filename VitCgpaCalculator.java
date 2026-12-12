import java.util.*;

public class VitCgpaCalculator {

  public static void calculateCGPA(Scanner sc) {

    System.out.print("Enter your current CGPA till now: ");
    double currentCGPA = sc.nextDouble();
    System.out.print("Enter total credits completed till now: ");
    double currentCredits = sc.nextDouble();

    System.out.print("Enter estimated GPA for this semester: ");
    double estimateGPA = sc.nextDouble();
    System.out.print("Enter credits for this semester: ");
    double creditsThisSem = sc.nextDouble();
    sc.nextLine();

    if (currentCredits < 0 || creditsThisSem <= 0 || (currentCredits + creditsThisSem) == 0) {
      System.out.println("Error: Credits must be valid positive numbers.");
      return;
    }

    System.out.printf("Your updated CGPA: %.2f%n",
        ((currentCGPA * currentCredits) + (estimateGPA * creditsThisSem)) / (currentCredits + creditsThisSem));
  }

  public static double getMarks(Scanner sc, String examName, double weight) {
    System.out.print(examName + " done? (Y/N): ");
    if (sc.nextLine().trim().equalsIgnoreCase("Y")) {
      System.out.print("Enter your " + examName + " marks: ");
      double marks = sc.nextDouble();
      System.out.print("Enter class average for " + examName + ": ");
      double avg = sc.nextDouble();
      sc.nextLine();
      System.out.println();
      return (marks - avg) * weight;
    }
    System.out.println();
    return 0.0;
  }

  public static void estimateAvg(Scanner sc) {

    System.out.print("For your ETH course, enter theory composition (e.g., 75): ");
    int th = sc.nextInt();
    System.out.print("For your ETH course, enter lab composition (e.g., 25): ");
    int lab = sc.nextInt();
    sc.nextLine();

    if (th < 0 || lab < 0 || (th + lab) == 0) {
      System.out.println("Error: Theory and lab composition cannot both be zero or negative.");
      return;
    }

    double thw = (double) th / (th + lab);
    double aboveavg = 0.0;
    System.out.println();

    aboveavg += getMarks(sc, "CAT1", 0.3);
    aboveavg += getMarks(sc, "CAT2", 0.3);
    aboveavg += getMarks(sc, "Quiz1", 1.0);
    aboveavg += getMarks(sc, "Quiz2", 1.0);
    aboveavg += getMarks(sc, "Quiz3", 1.0);
    aboveavg += getMarks(sc, "FAT", 0.4);

    System.out.printf("Your weighted marks relative to class average = %+.2f%n", aboveavg * thw);
  }

  public static void GPAFromGrades(Scanner sc) {
    double totalval = 0.0;
    double totalcreds = 0.0;
    int subjectNum = 1;

    System.out.println("Keep adding your subjects below. Type 'done' when finished.");
    System.out.println();

    while (true) {
      System.out.print("Enter credits for subject " + subjectNum + " (or type 'done' to calculate GPA): ");
      String input = sc.nextLine().trim();

      if (input.equalsIgnoreCase("done")) {
        break;
      }

      double creds;
      try {
        creds = Double.parseDouble(input);
        if (creds <= 0) {
          System.out.println("Credits must be greater than 0. Please try again.\n");
          continue;
        }
      } catch (NumberFormatException e) {
        System.out.println("Invalid input! Enter a valid number of credits or type 'done'.\n");
        continue;
      }

      System.out.print("Enter grade for subject " + subjectNum + " (S/A/B/C/D/E/F/N): ");
      String currgrade = sc.nextLine().trim().toUpperCase();
      System.out.println();

      if (currgrade.equals("S")) {
        totalval += creds * 10.0;
        totalcreds += creds;
      } else if (currgrade.equals("A")) {
        totalval += creds * 9.0;
        totalcreds += creds;
      } else if (currgrade.equals("B")) {
        totalval += creds * 8.0;
        totalcreds += creds;
      } else if (currgrade.equals("C")) {
        totalval += creds * 7.0;
        totalcreds += creds;
      } else if (currgrade.equals("D")) {
        totalval += creds * 6.0;
        totalcreds += creds;
      } else if (currgrade.equals("E")) {
        totalval += creds * 5.0;
        totalcreds += creds;
      } else if (currgrade.equals("F") || currgrade.equals("N")) {
        totalval += 0.0;
        totalcreds += creds;
      } else {
        System.out.println("Invalid grade! Please re-enter this subject with a valid grade (S, A, B, C, D, E, F, N).\n");
        continue;
      }

      subjectNum++;
    }

    if (totalcreds == 0) {
      System.out.println("No subjects were entered.");
      return;
    }

    System.out.printf("Total Subjects: %d | Total Credits: %.1f%n", subjectNum - 1, totalcreds);
    System.out.printf("Your Semester GPA based on your grades = %.2f%n", totalval / totalcreds);
  }

  public static void targetCGPA(Scanner sc) {
    System.out.print("Enter your current CGPA: ");
    double currentCGPA = sc.nextDouble();
    System.out.print("Enter total credits completed so far: ");
    double currentCredits = sc.nextDouble();
    System.out.println();
    System.out.print("Enter your target CGPA: ");
    double target = sc.nextDouble();

    if (target <= currentCGPA) {
      sc.nextLine();
      System.out.println("Choose a target higher than your current CGPA.");
      return;
    }

    System.out.print("Enter next semester credits: ");
    double nextsemcredits = sc.nextDouble();
    sc.nextLine();

    if (nextsemcredits <= 0) {
      System.out.println("Error: Next semester credits must be greater than 0.");
      return;
    }

    double fullval = target * (nextsemcredits + currentCredits);
    double requiredgpa = (fullval - (currentCGPA * currentCredits)) / nextsemcredits;

    if (requiredgpa <= 10.0) {
      System.out.printf("Your required GPA for next semester should be: %.2f%n", requiredgpa);
    } else {
      System.out.printf("This target is mathematically impossible in one semester (requires %.2f GPA).%n", requiredgpa);
    }
  }

  public static void choose_fn(Scanner sc) {
    while (true) {
      System.out.println("1) Calculate CGPA");
      System.out.println("2) Estimate Marks Above Class Average");
      System.out.println("3) Calculate Semester GPA from Grades");
      System.out.println("4) Calculate Target GPA for Next Semester");
      System.out.println("5) Quit program");
      System.out.println();
      System.out.print("Choose your option: ");

      int choice;
      try {
        choice = sc.nextInt();
        sc.nextLine();
      } catch (InputMismatchException e) {
        sc.nextLine();
        System.out.println("\nInvalid input! Please enter a number between 1 and 5.\n");
        continue;
      }
      System.out.println();

      try {
        if (choice == 1) {
          calculateCGPA(sc);
        } else if (choice == 2) {
          estimateAvg(sc);
        } else if (choice == 3) {
          GPAFromGrades(sc);
        } else if (choice == 4) {
          targetCGPA(sc);
        } else if (choice == 5) {
          System.out.println("Thanks! Hope to see you again!");
          return;
        } else {
          System.out.println("Enter a valid choice (1-5).\n");
          continue;
        }
      } catch (InputMismatchException e) {
        sc.nextLine();
        System.out.println("\nInvalid input! Please enter numeric values only.");
      }

      System.out.println();
      System.out.print("Would you like to continue with the program? (Y/N): ");
      String inp = sc.nextLine().trim().toUpperCase();
      if (!inp.equals("Y")) {
        System.out.println("Hope to see you again!");
        return;
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Hello user! Welcome to the VIT CGPA Calculator.");
    System.out.println();
    choose_fn(sc);
    sc.close();
  }
}