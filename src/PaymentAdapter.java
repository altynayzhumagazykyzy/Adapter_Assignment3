public class PaymentAdapter implements LocalPayment{
    private final ChinesePayment chinesePayment;
    private static final double rateTengePerYuan  = 60; // курс обмена

    public PaymentAdapter(ChinesePayment chinesePayment) {
        this.chinesePayment = chinesePayment;
    }

    @Override
    public void payInTenge(double tengeAmount) {
        double yuanAmount = convertToYuan(tengeAmount);
        System.out.println("Converting " + tengeAmount + " ₸ to  " + yuanAmount + " ¥");
        chinesePayment.payInYuan(yuanAmount);
    }

    private double convertToYuan(double tengeAmount) {
        return tengeAmount / rateTengePerYuan ;
    }
}
