import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        ArrayList<String> words = new ArrayList<>();
        words.add("درخت");
        words.add("کتاب");
        words.add("خانه");
        words.add("ماشین");
        words.add("کامپیوتر");
        words.add("برنامه");
        words.add("جاوا");
        words.add("مدرسه");
        words.add("دانشگاه");
        words.add("خورشید");
        words.add("ستاره");
        words.add("گل");
        words.add("رودخانه");
        words.add("کوه");
        words.add("دریا");

        int score = 0;
        int wordIndex = 0;
        int totalWords = words.size();

        System.out.println("=====================================");
        System.out.println("    بازی حدس حرف گمشده شروع شد! ✏️");
        System.out.println("   هر حدس درست: +10  |  هر حدس اشتباه: -5");
        System.out.println("=====================================\n");

        while (wordIndex < totalWords) {
            String secretWord = words.get(wordIndex);
            int hiddenIndex = random.nextInt(secretWord.length());
            char hiddenChar = secretWord.charAt(hiddenIndex);

            StringBuilder displayed = new StringBuilder();
            for (int i = 0; i < secretWord.length(); i++) {
                displayed.append(i == hiddenIndex ? '-' : secretWord.charAt(i));
            }

            System.out.println("کلمه شماره " + (wordIndex + 1) + " از " + totalWords);
            System.out.println("🔹 امتیاز فعلی شما: " + score + "\n");
            System.out.println("کلمه: " + displayed);



            while (true) {
                System.out.print("حرف گمشده رو حدس بزن: ");
                String input = scanner.next().trim();

                if (input.length() == 0) {
                    System.out.println("⚠️  لطفاً یک حرف وارد کنید!\n");
                    continue;
                }

                char guess = Character.toLowerCase(input.charAt(0));
                char correct = Character.toLowerCase(hiddenChar);

                if (guess == correct) {
                    score += 10;
                    System.out.println("✅ آفرین! درست حدس زدی!");
                    System.out.println("   حرف درست: '" + hiddenChar + "'");
                    System.out.println("   ➕ +10 امتیاز");
                    System.out.println("   🔹 امتیاز جدید: " + score + "\n");
                    break; // کلمه بعدی
                } else {
                    score -= 5;
                    System.out.println("❌ اشتباه بود! دوباره امتحان کن");
                    System.out.println("   ➖ -5 امتیاز");
                    System.out.println("   🔹 امتیاز جدید: " + score + "\n");
                    // کلمه همون قبلی باقی می‌مونه، دوباره نشون می‌دیم
                    System.out.println("کلمه: " + displayed + "\n");
                }
            }

            wordIndex++;
        }

        System.out.println("=====================================");
        System.out.println("         🎉 بازی به پایان رسید! 🎉");
        System.out.println("   شما همه " + totalWords + " کلمه رو حدس زدی");
        System.out.println("   🏆 امتیاز نهایی شما: " + score);

        if (score >= totalWords * 10 - 10) {
            System.out.println("   عملکردت عالی بود! تقریباً بدون اشتباه 🔥");
        } else if (score > 0) {
            System.out.println("   خوب بود! دفعه بعد بهتر می‌شی 💪");
        } else {
            System.out.println("   اشکالی نداره، تمرین کن و دوباره بازی کن 😊");
        }
        System.out.println("=====================================");

        scanner.close();
    }
}