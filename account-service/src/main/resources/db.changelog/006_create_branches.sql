-- Create branches table
CREATE TABLE IF NOT EXISTS account_service.branches (
    branch_id SERIAL PRIMARY KEY,
    branch_code VARCHAR(20) UNIQUE NOT NULL,
    branch_name VARCHAR(100) NOT NULL,
    ifsc_code VARCHAR(11) UNIQUE NOT NULL,
    address_line1 VARCHAR(255) NOT NULL,
    address_line2 VARCHAR(255),
    city VARCHAR(100) NOT NULL,
    state VARCHAR(100) NOT NULL,
    postal_code VARCHAR(20) NOT NULL,
    country VARCHAR(100) NOT NULL,
    phone_number VARCHAR(15),
    email VARCHAR(100),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_branch_code ON account_service.branches(branch_code);
CREATE INDEX IF NOT EXISTS idx_branch_ifsc ON account_service.branches(ifsc_code);
CREATE INDEX IF NOT EXISTS idx_branch_city ON account_service.branches(city);

-- Add table comment
COMMENT ON TABLE account_service.branches IS 'Master data for bank branches';