package util;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Utility {

    public class NameGenerator {

        public static String generateRandomName() {
            String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
            Random random = new Random();

            // Random length between 20 and 30
            int nameLength = 20 + random.nextInt(11); // 20 to 30

            StringBuilder name = new StringBuilder();

            for (int i = 0; i < nameLength; i++) {
                int index = random.nextInt(characters.length());
                name.append(characters.charAt(index));
            }

            return name.toString();
        }

    }

    public static class EmailGenerator {

        public static String generateRandomEmail() {
            String characters = "abcdefghijklmnopqrstuvwxyz0123456789";
            Random random = new Random();

            int length = 10 + random.nextInt(11); //

            StringBuilder localPart = new StringBuilder();
            for (int i = 0; i < length; i++) {
                localPart.append(characters.charAt(random.nextInt(characters.length())));
            }

            // دومينات ممكنة
            String[] domains = {"example.com", "testmail.com", "demo.org", "mail.net"};
            String domain = domains[random.nextInt(domains.length)];

            return localPart.toString() + "@" + domain;
        }
    }
        public static String generateRandomPhoneNumber() {
        String prefix = "012";
        Random random = new Random();

        StringBuilder number = new StringBuilder(prefix);

        for (int i = 0; i < 8; i++) {
            int digit = random.nextInt(10); // من 0 إلى 9
            number.append(digit);
        }

        return number.toString();
    }

    public static class PasswordGenerator {

        public static String generateRandomPassword(int length) {
            String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
            String lower = "abcdefghijklmnopqrstuvwxyz";
            String digits = "0123456789";
            String symbols = "!@#$%^&*()-_=+[]{}<>?/";

            String allChars = upper + lower + digits + symbols;

            SecureRandom random = new SecureRandom();
            StringBuilder password = new StringBuilder();

            for (int i = 0; i < length; i++) {
                int index = random.nextInt(allChars.length());
                password.append(allChars.charAt(index));
            }
            return password.toString();
        }

    }
    public class ElementUtils {

        public static void selectRandomOption(WebElement dropdownElement) {
            Select select = new Select(dropdownElement);
            List<WebElement> options = select.getOptions();


            List<WebElement> validOptions = options.stream()
                    .filter(option -> option.getText() != null && !option.getText().trim().isEmpty())
                    .toList();

            if (validOptions.size() <= 1) {
                throw new IllegalArgumentException("No valid options available to select.");
            }

            int randomIndex = ThreadLocalRandom.current().nextInt(4, validOptions.size());
            select.selectByVisibleText(validOptions.get(randomIndex).getText());
        }
    }

}

