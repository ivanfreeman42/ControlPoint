import org.example.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.stream.Stream;

public class TestPayPalPayment {
    @ParameterizedTest
    @MethodSource("provideArgs1")
    public void testPayPalPaymentThrowsPaymentException(long UserBalance, long orderPrice) {
        User user = new User(new Email("email"), new Money(UserBalance, PossibleCurrency.DOLLAR));
        Order order = new Order(new ArrayList<OrderItem>(),new Money(orderPrice, PossibleCurrency.DOLLAR), new Email("email"), "1234");
        PayPalPayment ppp = new PayPalPayment();
        Assertions.assertThrows(PaymentException.class, () -> { ppp.payForOrder(user, order);});
    }
    private static Stream<Arguments> provideArgs1() {
        return Stream.of(Arguments.of(100, 1000), Arguments.of(200, 2000), Arguments.of(300, 3000), Arguments.of(400, 4000), Arguments.of(500, 5000));
    }
    @ParameterizedTest
    @MethodSource("provideArgs2")
    public void testPayPalPaymentThrowsDereferencingException(User user, Order order) {
        PayPalPayment ppp = new PayPalPayment();
        Assertions.assertThrows(DereferencingException.class, () -> { ppp.payForOrder(user, order); });
    }
    private static Stream<Arguments> provideArgs2() {
        return Stream.of(Arguments.of(null, null), Arguments.of(new User(new Email("email"), new Money(100, PossibleCurrency.DOLLAR)), null), Arguments.of(null,  new Order(new ArrayList<OrderItem>(),new Money(100, PossibleCurrency.DOLLAR), new Email("email"), "1234")));
    }
    @Test
    public void testPayPalPaymentSuccess1() {
        User user = new User(new Email("email"), new Money(1000, PossibleCurrency.DOLLAR));
        Order order = new Order(new ArrayList<OrderItem>(),new Money(200, PossibleCurrency.DOLLAR), new Email("email"), "1234");
        PayPalPayment ppp = new PayPalPayment();
        Assertions.assertDoesNotThrow(() -> {ppp.payForOrder(user, order);});
    }
    @Test
    public void testPayPalPaymentSuccess2() {
        User user = new User(new Email("email"), new Money(1000, PossibleCurrency.DOLLAR));
        Order order = new Order(new ArrayList<OrderItem>(),new Money(200, PossibleCurrency.DOLLAR), new Email("email"), "1234");
        PayPalPayment ppp = new PayPalPayment();
        try {
            ppp.payForOrder(user, order);
        }catch (Exception e) {
            e.printStackTrace();
        }
        Assertions.assertEquals(800, user.getBalance().getAmount());
    }
}