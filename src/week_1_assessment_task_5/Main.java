/**
 * 
 */
package week_1_assessment_task_5;

/**
 * 
 */


public class Main {

    public static void main(String[] args) {

        Subscription sub = new Subscription();

        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        double base = sub.calculateRevenue(tier);
        double addonTotal = sub.calculateRevenue(tier, addons) - base;
        double subtotal = base + addonTotal;
        double discount = subtotal * 0.15;
        double afterDiscount = subtotal - discount;
        double referralBonus = referrals * 500;
        double finalRevenue = sub.calculateRevenue(tier, addons, yearly, referrals);

        System.out.println("Base = " + (int) base);
        System.out.println("Addons = 2000 + 12000 = " + (int) addonTotal);
        System.out.println("Subtotal = " + (int) subtotal);
        System.out.println("Yearly discount = " + (int) discount);
        System.out.println("After discount = " + (int) afterDiscount);
        System.out.println("Referrals = +" + (int) referralBonus);
        System.out.println("Final Revenue = " + (int) finalRevenue);
    }
}
