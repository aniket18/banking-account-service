-- Create account_type_config table
CREATE TABLE IF NOT EXISTS account_service.account_type_config (
    config_id SERIAL PRIMARY KEY,
    account_type VARCHAR(50) UNIQUE NOT NULL,
    minimum_balance DECIMAL(15, 2) DEFAULT 0.00,
    interest_rate DECIMAL(5, 2) DEFAULT 0.00,
    monthly_maintenance_fee DECIMAL(10, 2) DEFAULT 0.00,
    max_withdrawals_per_month INTEGER DEFAULT 0,
    overdraft_allowed BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create index
CREATE INDEX IF NOT EXISTS idx_config_account_type ON account_service.account_type_config(account_type);

-- Add table comment
COMMENT ON TABLE account_service.account_type_config IS 'Configuration for different account types';