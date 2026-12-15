-- V1: initial tables for the budgeting app

CREATE TABLE users (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    email           VARCHAR(255) NOT NULL UNIQUE,
    password_hash   VARCHAR(255) NOT NULL,
    first_name      VARCHAR(100) NOT NULL,
    last_name       VARCHAR(100),
    display_name    VARCHAR(100),
    monthly_income  NUMERIC(12, 2) CHECK (monthly_income >= 0),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE categories (
    id             BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id        BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    name           VARCHAR(100) NOT NULL,
    monthly_limit  NUMERIC(12, 2) CHECK (monthly_limit > 0),
    created_at     TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (user_id, name)
);

CREATE TABLE month_sheets (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id     BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    year_month  CHAR(7) NOT NULL CHECK (year_month ~ '^[0-9]{4}-(0[1-9]|1[0-2])$'),
    income      NUMERIC(12, 2) NOT NULL DEFAULT 0 CHECK (income >= 0),
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (user_id, year_month)
);

CREATE TABLE purchases (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id         BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    month_sheet_id  BIGINT NOT NULL REFERENCES month_sheets (id) ON DELETE CASCADE,
    category_id     BIGINT NOT NULL REFERENCES categories (id),
    title           VARCHAR(200) NOT NULL,
    merchant        VARCHAR(200),
    amount          NUMERIC(12, 2) NOT NULL CHECK (amount > 0),
    logged_at       TIMESTAMPTZ NOT NULL DEFAULT now(),
    source          VARCHAR(10) NOT NULL DEFAULT 'MANUAL' CHECK (source IN ('MANUAL', 'CSV'))
);

CREATE TABLE recurring_bills (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    user_id         BIGINT NOT NULL REFERENCES users (id) ON DELETE CASCADE,
    month_sheet_id  BIGINT NOT NULL REFERENCES month_sheets (id) ON DELETE CASCADE,
    name            VARCHAR(100) NOT NULL,
    amount          NUMERIC(12, 2) NOT NULL CHECK (amount > 0),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (month_sheet_id, name)
);

CREATE INDEX idx_purchases_sheet_category ON purchases (month_sheet_id, category_id);
CREATE INDEX idx_purchases_user ON purchases (user_id);
CREATE INDEX idx_recurring_bills_sheet ON recurring_bills (month_sheet_id);