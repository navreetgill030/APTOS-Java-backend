

package lib;

import java.sql.Timestamp;

public class CreditTransaction {

    private int id;
    private int userId;
    private int amount;
    private String transactionType;
    private String description;
    private Timestamp createdAt;

    public CreditTransaction(int id, int userId, int amount,
                             String transactionType,
                             String description,
                             Timestamp createdAt) {

        this.id = id;
        this.userId = userId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.description = description;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public int getAmount() {
        return amount;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public String getDescription() {
        return description;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }
}
