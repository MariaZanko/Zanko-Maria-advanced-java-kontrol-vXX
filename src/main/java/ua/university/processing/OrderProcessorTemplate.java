package ua.university.processing;

import ua.university.domain.order; // Тут була маленька 'o'
import ua.university.exceptions.AppException;
import ua.university.exceptions.CategoryMixException;
import java.util.logging.Logger;

public abstract class OrderProcessorTemplate {

    protected static final Logger logger = Logger.getLogger(OrderProcessorTemplate.class.getName());

    public final void process(order order) throws AppException {
        try {
            logger.info(" обробка замовлення: " + order.getId());

            validate(order);
            validateCategoryMix(order);

            double price = calculatePrice(order);
            logger.info("Сума до оплати: " + price);

            pay(order, price);

            order.setStatus("PAID");
            logger.info("Замовлення готове");

        } catch (AppException e) {
            logger.warning("є помилка: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.severe("Критична помилка системи");
            throw new AppException("Інфраструктурна помилка", e);
        }
    }

    protected abstract void validate(order order) throws AppException; //
    protected abstract void validateCategoryMix(order order) throws CategoryMixException; //
    protected abstract double calculatePrice(order order); //
    protected abstract void pay(order order, double amount) throws AppException; //
}