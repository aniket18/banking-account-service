-- Insert sample branch data
INSERT INTO account_service.branches
(branch_code, branch_name, ifsc_code, address_line1, address_line2, city, state, postal_code, country, phone_number, email)
VALUES
('BR001', 'Main Branch Mumbai', 'SBIN0000001', '123 MG Road', NULL, 'Mumbai', 'Maharashtra', '400001', 'India', '022-12345678', 'main@bank.com'),
('BR002', 'Pune FC Road Branch', 'SBIN0000002', '456 FC Road', NULL, 'Pune', 'Maharashtra', '411001', 'India', '020-87654321', 'pune@bank.com'),
('BR003', 'Delhi CP Branch', 'SBIN0000003', '789 Connaught Place', NULL, 'New Delhi', 'Delhi', '110001', 'India', '011-11223344', 'delhi@bank.com'),
('BR004', 'Bangalore MG Road', 'SBIN0000004', '101 MG Road', NULL, 'Bangalore', 'Karnataka', '560001', 'India', '080-99887766', 'bangalore@bank.com'),
('BR005', 'Hyderabad Banjara Hills', 'SBIN0000005', '202 Road No 12', 'Banjara Hills', 'Hyderabad', 'Telangana', '500034', 'India', '040-55667788', 'hyderabad@bank.com'),
('BR006', 'Chennai Anna Salai', 'SBIN0000006', '303 Anna Salai', NULL, 'Chennai', 'Tamil Nadu', '600002', 'India', '044-33445566', 'chennai@bank.com'),
('BR007', 'Kolkata Park Street', 'SBIN0000007', '404 Park Street', NULL, 'Kolkata', 'West Bengal', '700016', 'India', '033-22334455', 'kolkata@bank.com'),
('BR008', 'Ahmedabad SG Highway', 'SBIN0000008', '505 SG Highway', NULL, 'Ahmedabad', 'Gujarat', '380015', 'India', '079-66778899', 'ahmedabad@bank.com')
ON CONFLICT (branch_code) DO NOTHING;