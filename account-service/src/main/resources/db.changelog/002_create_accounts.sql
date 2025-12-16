-- Create accounts table
CREATE TABLE IF NOT EXISTS account_service.accounts (
    account_id SERIAL PRIMARY KEY,
    account_number VARCHAR(20) UNIQUE NOT NULL,
    customer_id INTEGER NOT NULL,
    account_type VARCHAR(20) NOT NULL CHECK (account_type IN ('SAVINGS', 'CURRENT', 'FIXED_DEPOSIT', 'RECURRING_DEPOSIT', 'SALARY')),
    balance DECIMAL(15, 2) DEFAULT 0.00 NOT NULL CHECK (balance >= 0),
    currency VARCHAR(3) DEFAULT 'INR',
    account_status VARCHAR(20) DEFAULT 'ACTIVE' CHECK (account_status IN ('ACTIVE', 'INACTIVE', 'BLOCKED', 'CLOSED')),
    branch VARCHAR(50) NOT NULL,
    ifsc_code VARCHAR(11) NOT NULL,
    interest_rate DECIMAL(5, 2) DEFAULT 0.00 CHECK (interest_rate >= 0),
    minimum_balance DECIMAL(15, 2) DEFAULT 0.00 CHECK (minimum_balance >= 0),
    overdraft_limit DECIMAL(15, 2) DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_transaction_date TIMESTAMP,

    -- Foreign key to customer table
    CONSTRAINT fk_accounts_customer
        FOREIGN KEY (customer_id)
        REFERENCES onboarding.customer(customer_id)
        ON DELETE RESTRICT
);

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_accounts_customer_id ON account_service.accounts(customer_id);
CREATE INDEX IF NOT EXISTS idx_accounts_account_number ON account_service.accounts(account_number);
CREATE INDEX IF NOT EXISTS idx_accounts_account_status ON account_service.accounts(account_status);
CREATE INDEX IF NOT EXISTS idx_accounts_account_type ON account_service.accounts(account_type);
CREATE INDEX IF NOT EXISTS idx_accounts_created_at ON account_service.accounts(created_at);
CREATE INDEX IF NOT EXISTS idx_accounts_customer_status ON account_service.accounts(customer_id, account_status);

-- Add table comment
COMMENT ON TABLE account_service.accounts IS 'Main table storing all customer accounts';