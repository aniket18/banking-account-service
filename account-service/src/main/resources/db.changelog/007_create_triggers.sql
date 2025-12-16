--liquibase formatted sql

--changeset aniket:007-1-create-function splitStatements:false
CREATE OR REPLACE FUNCTION account_service.update_updated_at_column()
RETURNS TRIGGER AS $BODY$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$BODY$ LANGUAGE plpgsql;

--changeset aniket:007-2-create-accounts-trigger
DROP TRIGGER IF EXISTS trg_accounts_updated_at ON account_service.accounts;
CREATE TRIGGER trg_accounts_updated_at
    BEFORE UPDATE ON account_service.accounts
    FOR EACH ROW
    EXECUTE FUNCTION account_service.update_updated_at_column();

--changeset aniket:007-3-create-config-trigger
DROP TRIGGER IF EXISTS trg_config_updated_at ON account_service.account_type_config;
CREATE TRIGGER trg_config_updated_at
    BEFORE UPDATE ON account_service.account_type_config
    FOR EACH ROW
    EXECUTE FUNCTION account_service.update_updated_at_column();