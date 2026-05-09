-- 1. PRE-CHECKS & TRIGGER CLEANUP
DROP TRIGGER IF EXISTS trg_tenant_user_code_insert ON tenant_user;
DROP TRIGGER IF EXISTS trg_alert_code_insert ON alerts;
DROP TRIGGER IF EXISTS trg_case_code_insert ON aml_case;

-- 2. CONSTRAINT REMOVAL
ALTER TABLE tenant_user DROP CONSTRAINT IF EXISTS uq_tenant_user_email;
ALTER TABLE tenant_user DROP CONSTRAINT IF EXISTS uq_tenant_user_code;
ALTER TABLE customer DROP CONSTRAINT IF EXISTS uq_customer_cif;
ALTER TABLE account DROP CONSTRAINT IF EXISTS uq_account_number;
ALTER TABLE financial_transaction DROP CONSTRAINT IF EXISTS uq_txn_no;
ALTER TABLE scenario_param DROP CONSTRAINT IF EXISTS uq_scenario_param_v;
DROP INDEX IF EXISTS uq_tenant_scenario_rule_param_active; 
ALTER TABLE alerts DROP CONSTRAINT IF EXISTS uq_alert_code;
ALTER TABLE aml_case DROP CONSTRAINT IF EXISTS uq_case_code;

-- 3. COLUMN REMOVAL
ALTER TABLE customer DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE account DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE financial_transaction DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE case_alert_mapping DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE alert_audits DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE case_audit DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE aml_case DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE tenant_user DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE scenario_param DROP COLUMN IF EXISTS tenant_id;
ALTER TABLE alerts DROP COLUMN IF EXISTS tenant_id;

-- 4. TABLE REMOVAL
DROP TABLE IF EXISTS country_list CASCADE;

-- 5. RE-ADDING CONSTRAINTS (Without tenant_id)
ALTER TABLE tenant_user ADD CONSTRAINT uq_tenant_user_email UNIQUE (email);
ALTER TABLE tenant_user ADD CONSTRAINT uq_tenant_user_code UNIQUE (user_code);
ALTER TABLE customer ADD CONSTRAINT uq_customer_cif UNIQUE (cif);
ALTER TABLE account ADD CONSTRAINT uq_account_number UNIQUE (account_number);
ALTER TABLE financial_transaction ADD CONSTRAINT uq_txn_no UNIQUE (txn_no);
CREATE UNIQUE INDEX uq_scenario_rule_param_active ON scenario_param (scenario_id, rule_id, param_key) WHERE valid_to IS NULL;
ALTER TABLE alerts ADD CONSTRAINT uq_alert_code UNIQUE (alert_code);
ALTER TABLE aml_case ADD CONSTRAINT uq_case_code UNIQUE (case_code);

-- 5.5 CREATE SCHEMA-LOCAL SEQUENCES
-- These must exist at the top level of the schema before triggers fire.
CREATE SEQUENCE IF NOT EXISTS seq_user_code START 1;
CREATE SEQUENCE IF NOT EXISTS seq_alert_code START 1;
CREATE SEQUENCE IF NOT EXISTS seq_case_code START 1;

-- 6. TRIGGER FUNCTION REFACTORING (Tenant-Agnostic)
CREATE OR REPLACE FUNCTION trg_set_tenant_user_code()
RETURNS TRIGGER LANGUAGE plpgsql AS $$
BEGIN
    IF NEW.user_code IS NULL OR NEW.user_code = '' THEN
        NEW.user_code := 'USR-' || lpad(nextval('seq_user_code')::TEXT, 6, '0');
    END IF;
    RETURN NEW;
END;
$$;

CREATE OR REPLACE FUNCTION trg_set_alert_code()
RETURNS TRIGGER LANGUAGE plpgsql AS $$
BEGIN
    IF NEW.alert_code IS NULL OR NEW.alert_code = '' THEN
        NEW.alert_code := 'ALT-' || lpad(nextval('seq_alert_code')::TEXT, 6, '0');
    END IF;
    RETURN NEW;
END;
$$;

CREATE OR REPLACE FUNCTION trg_set_case_code()
RETURNS TRIGGER LANGUAGE plpgsql AS $$
BEGIN
    IF NEW.case_code IS NULL OR NEW.case_code = '' THEN
        NEW.case_code := 'CSE-' || lpad(nextval('seq_case_code')::TEXT, 6, '0');
    END IF;
    RETURN NEW;
END;
$$;

-- 7. RE-ATTACHING TRIGGERS
CREATE TRIGGER trg_tenant_user_code_insert
    BEFORE INSERT ON tenant_user
    FOR EACH ROW EXECUTE FUNCTION trg_set_tenant_user_code();

CREATE TRIGGER trg_alert_code_insert
    BEFORE INSERT ON alerts
    FOR EACH ROW EXECUTE FUNCTION trg_set_alert_code();

CREATE TRIGGER trg_case_code_insert
    BEFORE INSERT ON aml_case
    FOR EACH ROW EXECUTE FUNCTION trg_set_case_code();