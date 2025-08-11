package inventory;

public class DiscountCalculator {

    public static class DiscountResult {
        private double discountAmount;
        private String description;

        public DiscountResult(double discountAmount, String description) {
            this.discountAmount = discountAmount;
            this.description = description;
        }

        public double getDiscountAmount() {
            return discountAmount;
        }

        public String getDescription() {
            return description;
        }
    }

    public static DiscountResult calculateDiscount(Product product, int quantity, String discountType) {
        double discountAmount = 0.0;
        String description = "No discount applied";

        switch (discountType.toUpperCase()) {
            case "STUDENT":
                if (isEligibleForStudentDiscount(product)) {
                    discountAmount = product.getPrice() * 0.10 * quantity;
                    description = "Student discount: 10% off books";
                } else {
                    description = "Student discount only applies to books";
                }
                break;

            case "BULK":
                if (isEligibleForBulkDiscount(quantity)) {
                    discountAmount = product.getPrice() * 0.15 * quantity;
                    description = "Bulk discount: 15% off for 5+ items";
                } else {
                    description = "Bulk discount applies only when buying 5 or more items";
                }
                break;

            case "NONE":
            default:
                description = "No discount applied";
                break;
        }

        return new DiscountResult(discountAmount, description);
    }

    private static boolean isEligibleForStudentDiscount(Product product) {
        return "BOOK".equalsIgnoreCase(product.getType());
    }

    private static boolean isEligibleForBulkDiscount(int quantity) {
        return quantity >= 5;
    }
}