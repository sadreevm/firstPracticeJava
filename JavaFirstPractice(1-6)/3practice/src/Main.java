//PRACTICE JAVA 3

//3 practice
//3.1.3

//import java.util.Arrays;
//import java.util.Random;
//
//
//public class test {
//    public static void main(String[] args) {
//        int[] randomArr = new int[4];
//        Random random = new Random();
//        for (int i = 0; i < randomArr.length; i++){
//            randomArr[i] = (random.nextInt(89) + 10);
//        }
//        System.out.println(Arrays.toString(randomArr));
//    }
//}


//3.2.1

//
//public class test{
//    public static void main(String[] args) {
//        Double dValue = Double.valueOf(3.14);
//        System.out.println(dValue);
//
//
//        String str = "3.14";
//        Double dStringValue = Double.parseDouble(str);
//        System.out.println(dStringValue);
//
//
//        float fl = dValue.floatValue();
//        long lo = dValue.longValue();
//        int in = dValue.intValue();
//        short sh = dValue.shortValue();
//        byte by = dValue.byteValue();
//
//
//        System.out.println("Value of double:" + dValue);
//
//        double value = 3.14;
//        String vStr = Double.toString(value);
//        System.out.println("string: " + vStr);
//    }
//}


public class test{
    private static final double USD_TO_RUB = 83.75;
    private static final double RUB_TO_USD = 0.012;

    public static double convert(double amount, String fromCurrency, String toCurrency){
        if (fromCurrency.equals("USD")&& toCurrency.equals("RUB")){
            return amount * USD_TO_RUB;
        } else if (fromCurrency.equals("RUB")&& toCurrency.equals("USD")){
            return amount * RUB_TO_USD;
        } else{
            throw new IllegalArgumentException("Таких валют нет");
        }
    }

    public static void main(String[] args) {
        double money = 1000; // rub
        double convertedMoney = convert(money, "RUB", "USD");
        double convertedMoney2 = convert(money, "USD", "RUB");
        System.out.println(money + " from rub to usd = " + convertedMoney);
        System.out.println(money + " from usd to rub  = " + convertedMoney2);
    }

}
