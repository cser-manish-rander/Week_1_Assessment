/**
 * 
 */
package week_1_assessment_task_5;

/**
 * 
 */


public class Subscription {

    double calculateRevenue(String tier) {
        return getBasePrice(tier);
    }

    double calculateRevenue(String tier, String[] addons) {
        double base = getBasePrice(tier);
        double addonTotal = getAddonPrice(addons);
        return base + addonTotal;
    }

    double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double base = getBasePrice(tier);
        double addonTotal = getAddonPrice(addons);
        double subtotal = base + addonTotal;

        double discount = 0;
        if (yearly) {
            discount = subtotal * 0.15;
        }

        double afterDiscount = subtotal - discount;
        double referralBonus = referrals * 500;

        return afterDiscount + referralBonus;
    }

    private double getBasePrice(String tier) {
        if (tier.equals("BASIC"))
            return 3000;
        else if (tier.equals("PRO"))
            return 8000;
        else if (tier.equals("ENTERPRISE"))
            return 20000;
        return 0;
    }

    private double getAddonPrice(String[] addons) {
        double total = 0;

        for (String addon : addons) {
            if (addon.equals("STORAGE"))
                total += 2000;
            else if (addon.equals("SUPPORT"))
                total += 5000;
            else if (addon.equals("AI-MODULE"))
                total += 12000;
        }
        return total;
    }
}
