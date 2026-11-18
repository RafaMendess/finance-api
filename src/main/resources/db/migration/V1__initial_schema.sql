CREATE TABLE users
(
    id          UUID PRIMARY KEY,
    email       VARCHAR(255) NOT NULL UNIQUE,
    name        VARCHAR(255) NOT NULL,
    picture_url TEXT,
    active      BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE user_credentials
(
    id               UUID PRIMARY KEY,
    user_id          UUID        NOT NULL,
    provider         VARCHAR(30) NOT NULL,
    provider_user_id VARCHAR(255),
    password_hash    VARCHAR(255),
    created_at       TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_credential_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE,

    CONSTRAINT uk_provider_user
        UNIQUE (provider, provider_user_id),

    CONSTRAINT chk_provider
        CHECK (provider IN ('LOCAL', 'GOOGLE'))
);

CREATE TABLE organizations
(
    id         UUID PRIMARY KEY,
    name       VARCHAR(255) NOT NULL,
    type       VARCHAR(50)  NOT NULL,
    active     BOOLEAN      NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE memberships
(
    id              UUID PRIMARY KEY,
    user_id         UUID        NOT NULL,
    organization_id UUID        NOT NULL,
    role            VARCHAR(50) NOT NULL,
    created_at      TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_membership_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE,

    CONSTRAINT fk_membership_organization
        FOREIGN KEY (organization_id)
            REFERENCES organizations (id)
            ON DELETE CASCADE,

    CONSTRAINT uk_membership_user_org
        UNIQUE (user_id, organization_id),

    CONSTRAINT chk_membership_role
        CHECK (role IN ('OWNER', 'ADMIN', 'MEMBER'))
);

CREATE TABLE members
(
    id              UUID PRIMARY KEY,
    organization_id UUID           NOT NULL,
    name            VARCHAR(255)   NOT NULL,
    phone           VARCHAR(30),
    monthly_fee     NUMERIC(10,2)  NOT NULL,
    active          BOOLEAN        NOT NULL DEFAULT TRUE,
    created_at      TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_member_organization
        FOREIGN KEY (organization_id)
            REFERENCES organizations (id)
            ON DELETE CASCADE,

    CONSTRAINT chk_member_monthly_fee
        CHECK (monthly_fee >= 0)
);

CREATE TABLE monthly_payments
(
    id            UUID PRIMARY KEY,
    member_id     UUID           NOT NULL,
    registered_by UUID           NOT NULL,

    month         INTEGER        NOT NULL,
    year          INTEGER        NOT NULL,

    value         NUMERIC(10,2)  NOT NULL,

    payment_date  DATE           NOT NULL,

    created_at    TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_monthly_payment_member
        FOREIGN KEY (member_id)
            REFERENCES members (id)
            ON DELETE CASCADE,

    CONSTRAINT fk_monthly_payment_user
        FOREIGN KEY (registered_by)
            REFERENCES users (id),

    CONSTRAINT uk_monthly_payment_member_month_year
        UNIQUE (member_id, month, year),

    CONSTRAINT chk_monthly_payment_month
        CHECK (month BETWEEN 1 AND 12),

    CONSTRAINT chk_monthly_payment_year
        CHECK (year >= 2000),

    CONSTRAINT chk_monthly_payment_value
        CHECK (value > 0)
);

CREATE TABLE financial_transactions
(
    id                 UUID PRIMARY KEY,

    organization_id    UUID           NOT NULL,

    monthly_payment_id UUID,

    type               VARCHAR(20)    NOT NULL,

    category           VARCHAR(100)   NOT NULL,

    value              NUMERIC(10,2)  NOT NULL,

    description        TEXT,

    transaction_date   DATE           NOT NULL,

    created_by         UUID           NOT NULL,

    created_at         TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_transaction_organization
        FOREIGN KEY (organization_id)
            REFERENCES organizations (id)
            ON DELETE CASCADE,

    CONSTRAINT fk_transaction_payment
        FOREIGN KEY (monthly_payment_id)
            REFERENCES monthly_payments (id),

    CONSTRAINT fk_transaction_user
        FOREIGN KEY (created_by)
            REFERENCES users (id),

    CONSTRAINT chk_transaction_value
        CHECK (value > 0),

    CONSTRAINT chk_transaction_type
        CHECK (type IN ('INCOME', 'EXPENSE'))
);

CREATE TABLE organization_configs
(
    id              UUID PRIMARY KEY,

    organization_id UUID           NOT NULL,

    year            INTEGER        NOT NULL,

    initial_balance NUMERIC(10,2)  NOT NULL,

    created_at      TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_config_organization
        FOREIGN KEY (organization_id)
            REFERENCES organizations (id)
            ON DELETE CASCADE,

    CONSTRAINT uk_config_org_year
        UNIQUE (organization_id, year),

    CONSTRAINT chk_config_year
        CHECK (year >= 2000)
    );

-- ==========================
-- INDEXES
-- ==========================
CREATE UNIQUE INDEX IF NOT EXISTS idx_users_email_lower
    ON users (LOWER(email));

CREATE INDEX idx_credentials_user
    ON user_credentials(user_id);

CREATE INDEX idx_credentials_provider
    ON user_credentials(provider);

CREATE INDEX idx_memberships_user
    ON memberships(user_id);

CREATE INDEX idx_memberships_organization
    ON memberships(organization_id);

CREATE INDEX idx_members_organization
    ON members(organization_id);

CREATE INDEX idx_members_phone
    ON members(phone);

CREATE INDEX idx_monthly_payments_member
    ON monthly_payments(member_id);

CREATE INDEX idx_monthly_payments_year_month
    ON monthly_payments(year, month);

CREATE INDEX idx_transactions_organization
    ON financial_transactions(organization_id);

CREATE INDEX idx_transactions_date
    ON financial_transactions(transaction_date);

CREATE INDEX idx_transactions_type
    ON financial_transactions(type);

CREATE INDEX idx_transactions_payment
    ON financial_transactions(monthly_payment_id);

CREATE INDEX idx_transactions_created_by
    ON financial_transactions(created_by);

CREATE INDEX idx_configs_org
    ON organization_configs(organization_id);