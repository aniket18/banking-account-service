-- View: Active Accounts with Customer Details
CREATE OR REPLACE VIEW account_service.v_active_accounts AS
SELECT
    a.account_id,
    a.account_number,
    a.account_type,
    a.balance,
    a.currency,
    a.account_status,
    a.branch,
    a.ifsc_code,
    a.interest_rate,
    a.created_at as account_created_at,
    c.customer_id,
    c.first_name,
    c.last_name,
    c.email,
    c.phone_number,
    c.city,
    c.state,
    c.is_verified,
    c.is_active as customer_is_active
FROM account_service.accounts a
INNER JOIN onboarding.customer c ON a.customer_id = c.customer_id
WHERE a.account_status = 'ACTIVE' AND c.is_active = TRUE;

COMMENT ON VIEW account_service.v_active_accounts IS 'View showing active accounts with customer details';

-- View: Account Summary by Customer
CREATE OR REPLACE VIEW account_service.v_customer_account_summary AS
SELECT
    c.customer_id,
    c.first_name,
    c.last_name,
    c.email,
    c.phone_number,
    c.is_active,
    c.is_verified,
    COUNT(a.account_id) as total_accounts,
    SUM(CASE WHEN a.account_status = 'ACTIVE' THEN 1 ELSE 0 END) as active_accounts,
    SUM(CASE WHEN a.account_status = 'INACTIVE' THEN 1 ELSE 0 END) as inactive_accounts,
    SUM(CASE WHEN a.account_status = 'CLOSED' THEN 1 ELSE 0 END) as closed_accounts,
    SUM(CASE WHEN a.account_status = 'ACTIVE' THEN a.balance ELSE 0 END) as total_active_balance,
    SUM(a.balance) as total_balance
FROM onboarding.customer c
LEFT JOIN account_service.accounts a ON c.customer_id = a.customer_id
GROUP BY c.customer_id, c.first_name, c.last_name, c.email, c.phone_number, c.is_active, c.is_verified;

COMMENT ON VIEW account_service.v_customer_account_summary IS 'Summary of accounts per customer';

-- View: Account Type Summary
CREATE OR REPLACE VIEW account_service.v_account_type_summary AS
SELECT
    a.account_type,
    COUNT(*) as total_accounts,
    SUM(CASE WHEN a.account_status = 'ACTIVE' THEN 1 ELSE 0 END) as active_accounts,
    SUM(CASE WHEN a.account_status = 'ACTIVE' THEN a.balance ELSE 0 END) as total_balance,
    AVG(CASE WHEN a.account_status = 'ACTIVE' THEN a.balance ELSE NULL END) as average_balance,
    MIN(CASE WHEN a.account_status = 'ACTIVE' THEN a.balance ELSE NULL END) as min_balance,
    MAX(CASE WHEN a.account_status = 'ACTIVE' THEN a.balance ELSE NULL END) as max_balance
FROM account_service.accounts a
GROUP BY a.account_type;

COMMENT ON VIEW account_service.v_account_type_summary IS 'Summary statistics by account type';

-- View: Recent Account Activities (from audit log)
CREATE OR REPLACE VIEW account_service.v_recent_account_activities AS
SELECT
    aa.audit_id,
    aa.account_id,
    a.account_number,
    a.customer_id,
    c.first_name,
    c.last_name,
    aa.action,
    aa.field_name,
    aa.old_value,
    aa.new_value,
    aa.changed_at,
    aa.ip_address
FROM account_service.account_audit aa
INNER JOIN account_service.accounts a ON aa.account_id = a.account_id
INNER JOIN onboarding.customer c ON a.customer_id = c.customer_id
ORDER BY aa.changed_at DESC
LIMIT 100;

COMMENT ON VIEW account_service.v_recent_account_activities IS 'Recent 100 account activities with customer details';