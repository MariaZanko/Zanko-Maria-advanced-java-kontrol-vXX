// абстрактний клас

package ua.university.processing;


import ua.university.domain.order;
import ua.university.exceptions.AppException;
import ua.university.exceptions.CategoryMixException;
import java.util.logging.Logger;

public abstract class OrderProcessorTemplate {
    protected static final Logger logger = Logger.getLogger(OrderProcessorTemplate.class.getName());

    //  метод
    public final void process(order order) throws AppException {
        try {

            logger.info("Початок обробки замовлення " + order.getId());

            validate(order);
            validateCategoryMix(order);

            double price = calculatePrice(order);
            pay(order, price);

            order.setStatus("PAID");
            logger.info("Замовлення успішно оплачено");
        } catch (AppException e) {
            logger.warning("помилка: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            logger.severe("Системний збій");
            throw new AppException("Помилка інфраструктури", e); // Chaining
        }
    }

    protected abstract void validate(order order) throws AppException;
    protected abstract void validateCategoryMix(order order) throws CategoryMixException;
    protected abstract double calculatePrice(order order);
    protected abstract void pay(order order, double amount) throws AppException;
}