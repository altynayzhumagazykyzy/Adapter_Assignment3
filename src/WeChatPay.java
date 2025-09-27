public class WeChatPay implements ChinesePayment{
    @Override
    public void payInYuan(double amount) {
        System.out.println("Payment via WeChat Pay: " + amount + " ¥");
    }
}
