package io.kliqapp.qa.utils;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class RandomData {
    
    private static final String[] CREATOR_NAMES = {
        "Ahmed Creator", "Sara Content", "Mohammed Artist", "Fatima Designer", 
        "Omar Influencer", "Aisha Blogger", "Khalid Photographer", "Layla Creator",
        "Yousef Creator", "Nour Content", "Ali Artist", "Mona Designer"
    };
    
    private static final String[] SOCIAL_TYPES = {"facebook", "instagram", "twitter", "tiktok", "youtube"};
    
    private static final Random random = new Random();
    
    /**
     * Generate random creator name
     */
    public static String generateCreatorName() {
        return CREATOR_NAMES[random.nextInt(CREATOR_NAMES.length)];
    }
    
    /**
     * Generate random email for creator
     */
    public static String generateCreatorEmail() {
        int randomNum = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "creator_test" + randomNum + "@test.com";
    }
    
    /**
     * Generate random Saudi phone number
     */
    public static String generatePhoneNumber() {
        int randomNum = ThreadLocalRandom.current().nextInt(100000000, 999999999);
        return "+9665" + randomNum;
    }
    
    /**
     * Generate random social account type
     */
    public static String generateSocialAccountType() {
        return SOCIAL_TYPES[random.nextInt(SOCIAL_TYPES.length)];
    }
    
    /**
     * Generate random social account URL
     */
    public static String generateSocialAccountUrl(String socialType) {
        int randomNum = ThreadLocalRandom.current().nextInt(1000, 9999);
        return "https://www." + socialType + ".com/user_" + randomNum;
    }
    
    /**
     * Default password for testing
     */
    public static String getDefaultPassword() {
        return "P@ssw0rd1213";
    }
    //print random data
    public static void printRandomData() {
        System.out.println("Random Data:");
        System.out.println("Creator Name: " + generateCreatorName());
        System.out.println("Creator Email: " + generateCreatorEmail());
        System.out.println("Creator Phone: " + generatePhoneNumber());
        System.out.println("Creator Social Account Type: " + generateSocialAccountType());
        System.out.println("Creator Social Account URL: " + generateSocialAccountUrl(generateSocialAccountType()));
    }
    
    /* main method to print random data
    public static void main(String[] args) {
        printRandomData();
    }*/
}
