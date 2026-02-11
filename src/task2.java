public class task2 {
    public class OrderFacade {
        private InventoryService inventory;
        private PaymentService payment;
        private ShippingService shipping;
        private EmailService email;

        public void placeOrder(Long productId, Long userId) {
            if (inventory.checkStock(productId)) {
                payment.process(userId);
                shipping.schedule(productId, userId);
                email.sendConfirmation(userId);
                System.out.println("Замовлення успішно оформлено!");
            }
        }
    }

}
