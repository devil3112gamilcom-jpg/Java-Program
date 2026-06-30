class OnlineBanking {

    static class InsufficientFundsException extends Exception {
        private static final long serialVersionUID = 1L;
        public InsufficientFundsException(String message) {
            super(message);
        }
    }

    static class InvalidAmountException extends Exception {
        private static final long serialVersionUID = 1L;
        public InvalidAmountException(String message) {
            super(message);
        }
    }

    static class InvalidAccountException extends Exception {
        private static final long serialVersionUID = 1L;
        public InvalidAccountException(String message) {
            super(message);
        }
    }

    static class TransferLimitExceededException extends Exception {
        private static final long serialVersionUID = 1L;
        public TransferLimitExceededException(String message) {
            super(message);
        }
    }

    static class Account {
        private String accountNumber;
        private double balance;

        public Account(String accountNumber, double initialBalance) {
            this.accountNumber = accountNumber;
            this.balance = initialBalance;
        }

        public String getAccountNumber() { 
            return accountNumber; 
        }
        
        public double getBalance() { 
            return balance; 
        }

        public void withdraw(double amount) throws InsufficientFundsException {
            if (amount > balance) {
                throw new InsufficientFundsException("Insufficient funds in account " + accountNumber + ". Available: $" + balance);
            }
            balance -= amount;
        }

        public void deposit(double amount) {
            balance += amount;
        }
    }

    static class BankingSystem {
        private static final double DAILY_TRANSFER_LIMIT = 10000.0;
        
        public void transfer(Account from, Account to, double amount) 
                throws InsufficientFundsException, InvalidAmountException, 
                       InvalidAccountException, TransferLimitExceededException {
            
            System.out.println("Processing transfer of $" + amount + " from " + 
                              (from != null ? from.getAccountNumber() : "null") + " to " + 
                              (to != null ? to.getAccountNumber() : "null"));
            
            if (from == null || to == null) {
                throw new InvalidAccountException("One or both accounts are invalid (null).");
            }
            
            if (from.getAccountNumber().equals(to.getAccountNumber())) {
                throw new InvalidAccountException("Cannot transfer money to the same account.");
            }
            
            if (amount <= 0) {
                throw new InvalidAmountException("Transfer amount must be greater than zero.");
            }
            
            if (amount > DAILY_TRANSFER_LIMIT) {
                throw new TransferLimitExceededException("Transfer amount exceeds the daily limit of $" + DAILY_TRANSFER_LIMIT);
            }
            
            // Deduct from sender
            from.withdraw(amount);
            
            // Add to receiver
            to.deposit(amount);
            
            System.out.println("Transfer successful! New balance of " + from.getAccountNumber() + ": $" + from.getBalance());
        }
    }

    public static void main(String[] args) {
        BankingSystem bank = new BankingSystem();
        
        Account acc1 = new Account("ACC001", 5000.0);
        Account acc2 = new Account("ACC002", 2000.0);
        
        System.out.println("--- Online Banking System ---");
        System.out.println("Initial Balances:");
        System.out.println("ACC001: $" + acc1.getBalance());
        System.out.println("ACC002: $" + acc2.getBalance());
        System.out.println("-----------------------------\n");
        
        // Scenario 1: Successful Transfer
        try {
            bank.transfer(acc1, acc2, 1000.0);
        } catch (Exception e) {
            System.err.println("Transaction Failed: " + e.getMessage());
        }
        System.out.println();
        
        // Scenario 2: Exception - Insufficient Funds
        try {
            bank.transfer(acc1, acc2, 6000.0);
        } catch (Exception e) {
            System.err.println("Transaction Failed: " + e.getMessage());
        }
        System.out.println();
        
        // Scenario 3: Exception - Invalid Amount (Negative)
        try {
            bank.transfer(acc1, acc2, -500.0);
        } catch (Exception e) {
            System.err.println("Transaction Failed: " + e.getMessage());
        }
        System.out.println();
        
        // Scenario 4: Exception - Transfer Limit Exceeded
        try {
            bank.transfer(acc1, acc2, 15000.0);
        } catch (Exception e) {
            System.err.println("Transaction Failed: " + e.getMessage());
        }
        System.out.println();
        
        // Scenario 5: Exception - Same Account Transfer
        try {
            bank.transfer(acc1, acc1, 500.0);
        } catch (Exception e) {
            System.err.println("Transaction Failed: " + e.getMessage());
        }
    }
}