-- Create account_audit table
CREATE TABLE IF NOT EXISTS account_service.account_audit (
    audit_id SERIAL PRIMARY KEY,
    account_id INTEGER NOT NULL,
    action VARCHAR(50) NOT NULL,
    field_name VARCHAR(50),
    old_value TEXT,
    new_value TEXT,
    changed_by INTEGER,
    ip_address VARCHAR(45),
    user_agent VARCHAR(255),
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_audit_account
        FOREIGN KEY (account_id)
        REFERENCES account_service.accounts(account_id)
        ON DELETE CASCADE
);

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_audit_account_id ON account_service.account_audit(account_id);
CREATE INDEX IF NOT EXISTS idx_audit_changed_at ON account_service.account_audit(changed_at);
CREATE INDEX IF NOT EXISTS idx_audit_action ON account_service.account_audit(action);
CREATE INDEX IF NOT EXISTS idx_audit_changed_by ON account_service.account_audit(changed_by);

-- Add table comment
COMMENT ON TABLE account_service.account_audit IS 'Audit trail for all account changes - mandatory for compliance';