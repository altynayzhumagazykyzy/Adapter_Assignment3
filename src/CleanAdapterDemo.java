public class CleanAdapterDemo {
    public static void main(String[] args) {
        LocalPayment payment = new PaymentAdapter(new WeChatPay());
        payment.payInTenge(111000);
    }
}