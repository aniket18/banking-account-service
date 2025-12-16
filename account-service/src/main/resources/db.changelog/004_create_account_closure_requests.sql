-- Create account_closure_requests table
CREATE TABLE IF NOT EXISTS account_service.account_closure_requests (
    request_id SERIAL PRIMARY KEY,
    account_id INTEGER NOT NULL,
    customer_id INTEGER NOT NULL,
    reason VARCHAR(255),
    request_status VARCHAR(20) DEFAULT 'PENDING' CHECK (request_status IN ('PENDING', 'APPROVED', 'REJECTED', 'COMPLETED')),
    requested_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    processed_at TIMESTAMP,
    processed_by INTEGER,
    remarks VARCHAR(255),

    CONSTRAINT fk_closure_account
        FOREIGN KEY (account_id)
        REFERENCES account_service.accounts(account_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_closure_customer
        FOREIGN KEY (customer_id)
        REFERENCES onboarding.customer(customer_id)
        ON DELETE CASCADE
);

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_closure_account_id ON account_service.account_closure_requests(account_id);
CREATE INDEX IF NOT EXISTS idx_closure_customer_id ON account_service.account_closure_requests(customer_id);
CREATE INDEX IF NOT EXISTS idx_closure_status ON account_service.account_closure_requests(request_status);

-- Add table comment
COMMENT ON TABLE account_service.account_closure_requests IS 'Workflow for account closure approvals';