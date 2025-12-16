-- Insert default account type configurations
INSERT INTO account_service.account_type_config
(account_type, minimum_balance, interest_rate, monthly_maintenance_fee, max_withdrawals_per_month, overdraft_allowed)
VALUES
('SAVINGS', 1000.00, 3.50, 0.00, 4, FALSE),
('CURRENT', 5000.00, 0.00, 500.00, 0, TRUE),
('FIXED_DEPOSIT', 10000.00, 7.00, 0.00, 0, FALSE),
('RECURRING_DEPOSIT', 500.00, 6.50, 0.00, 0, FALSE),
('SALARY', 0.00, 3.00, 0.00, 0, TRUE)
ON CONFLICT (account_type) DO NOTHING;