package ma.project.grpc.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Account {
    @Id
    private String id;
    private float balance;
    private String creationDate;
    private String type;

    public Account() {
    }

    public Account(String id, float balance, String creationDate, String type) {
        this.id = id;
        this.balance = balance;
        this.creationDate = creationDate;
        this.type = type;
    }

    public static AccountBuilder builder() {
        return new AccountBuilder();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public static class AccountBuilder {
        private String id;
        private float balance;
        private String creationDate;
        private String type;

        public AccountBuilder id(String id) {
            this.id = id;
            return this;
        }

        public AccountBuilder balance(float balance) {
            this.balance = balance;
            return this;
        }

        public AccountBuilder creationDate(String creationDate) {
            this.creationDate = creationDate;
            return this;
        }

        public AccountBuilder type(String type) {
            this.type = type;
            return this;
        }

        public Account build() {
            return new Account(id, balance, creationDate, type);
        }
    }
}
