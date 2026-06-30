package com.bankanalysis.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Immutable модель транзакции (transaction), представляющая финансовую операцию.
 * <p>
 * Считается уникальной по {@link #id}. Две транзакции с одним {@code id} считаются равными,
 * даже если остальные поля (сумма, описание и т.д.) различаются.
 * <p>
 * Поля {@code category}, {@code description}, {@code cashbackAmount} могут быть {@code null},
 * но в этом случае автоматически заменяются на дефолтные значения:
 * <ul>
 *   <li>{@code category} → "Без категории"</li>
 *   <li>{@code description} → "Нет описания"</li>
 *   <li>{@code cashbackAmount} → {@link BigDecimal#ZERO}</li>
 * </ul>
 *
 * @implNote Этот класс потокобезопасен и безопасен для использования в коллекциях ({@link java.util.Set}, {@link java.util.Map}).
 */
public class Transaction {


    private final String id;

    private final LocalDateTime timestamp;
    private final BigDecimal amount;
    private final String currency;

    private final TransactionDirection direction;
    private final TransactionStatus status;
    private final TransactionType type;
    private final String category;

    private final String description;
    private final BigDecimal cashbackAmount;

    public Transaction(String id, LocalDateTime timestamp, BigDecimal amount, String currency, TransactionDirection direction, TransactionStatus status, TransactionType type, String category, String description, BigDecimal cashbackAmount) {
        this.id = Objects.requireNonNull(id, "Transaction ID cannot be null");
        this.timestamp = Objects.requireNonNull(timestamp, "Timestamp cannot be null");
        this.amount = Objects.requireNonNull(amount, "Amount cannot be null");
        this.currency = Objects.requireNonNull(currency, "Currency cannot be null");
        this.direction = Objects.requireNonNull(direction, "Direction cannot be null");
        this.status = Objects.requireNonNull(status, "Status cannot be null");
        this.type = Objects.requireNonNull(type, "Type cannot be null");
        this.category = category != null ? category : "Без категории";
        this.description = description != null ? description : "Нет описания";
        this.cashbackAmount = cashbackAmount != null ? cashbackAmount : BigDecimal.ZERO;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public TransactionDirection getDirection() {
        return direction;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public TransactionType getType() {
        return type;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getCashbackAmount() {
        return cashbackAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", timestamp=" + timestamp +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", direction=" + direction +
                ", status=" + status +
                ", type=" + type +
                ", category='" + category + '\'' +
                ", description='" + description + '\'' +
                ", cashbackAmount=" + cashbackAmount +
                '}';
    }
}
