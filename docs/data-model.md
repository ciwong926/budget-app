# Data model

The current data model. Monthly spending is tracked by MONTH_SHEETS. Spending is split into PURCHASES and RECURRING_BILLS. PURCHASES are classified by CATEGORIES. RECURRING_BILLS roll over to each new month and can be edited for that month without changing past months. All financial data is tied back to a specific USER.

```mermaid
erDiagram
    USERS ||--o{ CATEGORIES : owns
    USERS ||--o{ MONTH_SHEETS : has
    USERS ||--o{ PURCHASES : logs
    USERS ||--o{ RECURRING_BILLS : "sets up"
    MONTH_SHEETS ||--o{ PURCHASES : contains
    MONTH_SHEETS ||--o{ RECURRING_BILLS : charges
    CATEGORIES ||--o{ PURCHASES : groups

    USERS {
        bigint id PK
        varchar email UK
        varchar password_hash
        varchar first_name
        varchar last_name "optional"
        varchar display_name "optional"
        numeric monthly_income "optional"
        timestamptz created_at
    }
    CATEGORIES {
        bigint id PK
        bigint user_id FK
        varchar name
        numeric monthly_limit "optional"
        timestamptz created_at
    }
    MONTH_SHEETS {
        bigint id PK
        bigint user_id FK
        char year_month "e.g. 2026-12"
        numeric income
        timestamptz created_at
    }
    PURCHASES {
        bigint id PK
        bigint user_id FK
        bigint month_sheet_id FK
        bigint category_id FK
        varchar title
        varchar merchant "optional"
        numeric amount
        timestamptz logged_at
        varchar source "MANUAL or CSV"
    }
    RECURRING_BILLS {
        bigint id PK
        bigint user_id FK
        bigint month_sheet_id FK
        varchar name
        numeric amount
        timestamptz created_at
    }
```