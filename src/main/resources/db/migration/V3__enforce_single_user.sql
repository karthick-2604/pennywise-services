ALTER TABLE app_user
ADD COLUMN account_slot TINYINT
    GENERATED ALWAYS AS (1) STORED,
ADD CONSTRAINT uk_app_user_single_account
    UNIQUE (account_slot);