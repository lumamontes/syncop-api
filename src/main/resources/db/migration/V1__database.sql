-- Financial Management (SYNCOP API) Database Schema
-- Version: 1.0.0
-- Database: MySQL 8.0

-- Note: Database creation is handled by Docker Compose or connection string
-- This migration assumes the database already exists

-- =============================================
-- USER MANAGEMENT
-- =============================================

-- Users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    username VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    phone VARCHAR(20),
    date_of_birth DATE,
    currency_code VARCHAR(3) DEFAULT 'USD',
    timezone VARCHAR(50) DEFAULT 'UTC',
    locale VARCHAR(10) DEFAULT 'en_US',
    is_active BOOLEAN DEFAULT TRUE,
    email_verified BOOLEAN DEFAULT FALSE,
    two_factor_enabled BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    last_login_at TIMESTAMP NULL,
    INDEX idx_email (email),
    INDEX idx_username (username),
    INDEX idx_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- User preferences
CREATE TABLE IF NOT EXISTS user_preferences (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    preference_key VARCHAR(100) NOT NULL,
    preference_value TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY uk_user_preference (user_id, preference_key)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- ACCOUNT MANAGEMENT
-- =============================================

-- Account types enumeration
CREATE TABLE IF NOT EXISTS account_types (
    id INT AUTO_INCREMENT PRIMARY KEY,
    type_code VARCHAR(50) NOT NULL UNIQUE,
    type_name VARCHAR(100) NOT NULL,
    category VARCHAR(50) NOT NULL, -- ASSET, LIABILITY, EQUITY
    description TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Financial institutions
CREATE TABLE IF NOT EXISTS institutions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    institution_code VARCHAR(50) UNIQUE,
    name VARCHAR(255) NOT NULL,
    country_code VARCHAR(2),
    website VARCHAR(255),
    logo_url VARCHAR(500),
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- User accounts (bank accounts, credit cards, investment accounts, etc.)
CREATE TABLE IF NOT EXISTS accounts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    institution_id BIGINT,
    account_type_id INT NOT NULL,
    account_number VARCHAR(100),
    account_name VARCHAR(255) NOT NULL,
    currency_code VARCHAR(3) DEFAULT 'USD',
    current_balance DECIMAL(19,4) DEFAULT 0,
    available_balance DECIMAL(19,4) DEFAULT 0,
    credit_limit DECIMAL(19,4),
    interest_rate DECIMAL(5,4),
    opening_date DATE,
    closing_date DATE,
    is_active BOOLEAN DEFAULT TRUE,
    is_default BOOLEAN DEFAULT FALSE,
    sync_enabled BOOLEAN DEFAULT FALSE,
    last_sync_at TIMESTAMP NULL,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (institution_id) REFERENCES institutions(id) ON DELETE SET NULL,
    FOREIGN KEY (account_type_id) REFERENCES account_types(id),
    INDEX idx_user_accounts (user_id, is_active),
    INDEX idx_account_type (account_type_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- CATEGORIES & BUDGETS
-- =============================================

-- Transaction categories
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,  -- NULL for system categories
    parent_category_id BIGINT,
    category_name VARCHAR(100) NOT NULL,
    category_type ENUM('INCOME', 'EXPENSE', 'TRANSFER') NOT NULL,
    icon VARCHAR(50),
    color VARCHAR(7), -- Hex color
    is_system BOOLEAN DEFAULT FALSE,
    is_active BOOLEAN DEFAULT TRUE,
    display_order INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (parent_category_id) REFERENCES categories(id) ON DELETE CASCADE,
    INDEX idx_user_categories (user_id, is_active),
    INDEX idx_category_type (category_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Budgets
CREATE TABLE IF NOT EXISTS budgets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    budget_name VARCHAR(255) NOT NULL,
    period_type ENUM('MONTHLY', 'QUARTERLY', 'YEARLY', 'CUSTOM') NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    total_amount DECIMAL(19,4) NOT NULL,
    currency_code VARCHAR(3) DEFAULT 'USD',
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_budgets (user_id, is_active),
    INDEX idx_budget_period (start_date, end_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Budget items (categories within a budget)
CREATE TABLE IF NOT EXISTS budget_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    budget_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    planned_amount DECIMAL(19,4) NOT NULL,
    actual_amount DECIMAL(19,4) DEFAULT 0,
    alert_percentage DECIMAL(5,2) DEFAULT 80.00, -- Alert when X% reached
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (budget_id) REFERENCES budgets(id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id),
    UNIQUE KEY uk_budget_category (budget_id, category_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- TRANSACTIONS
-- =============================================

-- Transaction status
CREATE TABLE IF NOT EXISTS transaction_status (
    id INT AUTO_INCREMENT PRIMARY KEY,
    status_code VARCHAR(20) NOT NULL UNIQUE,
    status_name VARCHAR(50) NOT NULL,
    description TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Main transactions table
CREATE TABLE IF NOT EXISTS transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    account_id BIGINT NOT NULL,
    category_id BIGINT,
    transaction_type ENUM('DEBIT', 'CREDIT', 'TRANSFER') NOT NULL,
    amount DECIMAL(19,4) NOT NULL,
    currency_code VARCHAR(3) DEFAULT 'USD',
    transaction_date DATE NOT NULL,
    posting_date DATE,
    description VARCHAR(500),
    merchant_name VARCHAR(255),
    reference_number VARCHAR(100),
    status_id INT DEFAULT 1, -- 1 = completed
    is_recurring BOOLEAN DEFAULT FALSE,
    parent_transaction_id BIGINT, -- For split transactions
    transfer_account_id BIGINT, -- For transfers between accounts
    location VARCHAR(255),
    notes TEXT,
    tags JSON, -- Store tags as JSON array
    attachments JSON, -- Store attachment URLs as JSON
    is_deleted BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (account_id) REFERENCES accounts(id),
    FOREIGN KEY (category_id) REFERENCES categories(id),
    FOREIGN KEY (status_id) REFERENCES transaction_status(id),
    FOREIGN KEY (parent_transaction_id) REFERENCES transactions(id) ON DELETE CASCADE,
    FOREIGN KEY (transfer_account_id) REFERENCES accounts(id),
    INDEX idx_user_transactions (user_id, transaction_date),
    INDEX idx_account_transactions (account_id, transaction_date),
    INDEX idx_category_transactions (category_id),
    INDEX idx_transaction_date (transaction_date),
    INDEX idx_merchant (merchant_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- RECURRING TRANSACTIONS
-- =============================================

-- Recurring transaction templates
CREATE TABLE IF NOT EXISTS recurring_transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    account_id BIGINT NOT NULL,
    category_id BIGINT,
    transaction_type ENUM('DEBIT', 'CREDIT') NOT NULL,
    amount DECIMAL(19,4) NOT NULL,
    currency_code VARCHAR(3) DEFAULT 'USD',
    description VARCHAR(500),
    merchant_name VARCHAR(255),
    frequency ENUM('DAILY', 'WEEKLY', 'BIWEEKLY', 'MONTHLY', 'QUARTERLY', 'YEARLY') NOT NULL,
    frequency_interval INT DEFAULT 1, -- Every N periods
    day_of_month INT, -- For monthly recurring
    day_of_week INT, -- For weekly recurring (1=Monday, 7=Sunday)
    start_date DATE NOT NULL,
    end_date DATE,
    next_due_date DATE NOT NULL,
    last_processed_date DATE,
    is_active BOOLEAN DEFAULT TRUE,
    auto_post BOOLEAN DEFAULT TRUE,
    reminder_days INT DEFAULT 3, -- Remind N days before
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (account_id) REFERENCES accounts(id),
    FOREIGN KEY (category_id) REFERENCES categories(id),
    INDEX idx_user_recurring (user_id, is_active),
    INDEX idx_next_due (next_due_date, is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- GOALS & SAVINGS
-- =============================================

-- Financial goals
CREATE TABLE IF NOT EXISTS goals (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    goal_name VARCHAR(255) NOT NULL,
    goal_type ENUM('SAVINGS', 'DEBT_PAYOFF', 'INVESTMENT', 'PURCHASE', 'EMERGENCY_FUND', 'OTHER') NOT NULL,
    target_amount DECIMAL(19,4) NOT NULL,
    current_amount DECIMAL(19,4) DEFAULT 0,
    currency_code VARCHAR(3) DEFAULT 'USD',
    target_date DATE,
    priority INT DEFAULT 1,
    linked_account_id BIGINT,
    auto_contribute BOOLEAN DEFAULT FALSE,
    contribution_amount DECIMAL(19,4),
    contribution_frequency ENUM('WEEKLY', 'BIWEEKLY', 'MONTHLY', 'QUARTERLY'),
    is_achieved BOOLEAN DEFAULT FALSE,
    achieved_date DATE,
    is_active BOOLEAN DEFAULT TRUE,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (linked_account_id) REFERENCES accounts(id) ON DELETE SET NULL,
    INDEX idx_user_goals (user_id, is_active),
    INDEX idx_goal_type (goal_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Goal contributions tracking
CREATE TABLE IF NOT EXISTS goal_contributions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    goal_id BIGINT NOT NULL,
    transaction_id BIGINT,
    amount DECIMAL(19,4) NOT NULL,
    contribution_date DATE NOT NULL,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (goal_id) REFERENCES goals(id) ON DELETE CASCADE,
    FOREIGN KEY (transaction_id) REFERENCES transactions(id) ON DELETE SET NULL,
    INDEX idx_goal_contributions (goal_id, contribution_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- BILLS & REMINDERS
-- =============================================

-- Bills tracking
CREATE TABLE IF NOT EXISTS bills (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    recurring_transaction_id BIGINT,
    bill_name VARCHAR(255) NOT NULL,
    payee VARCHAR(255) NOT NULL,
    amount_due DECIMAL(19,4) NOT NULL,
    minimum_payment DECIMAL(19,4),
    due_date DATE NOT NULL,
    paid_date DATE,
    paid_amount DECIMAL(19,4),
    status ENUM('PENDING', 'PAID', 'OVERDUE', 'CANCELLED') DEFAULT 'PENDING',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (recurring_transaction_id) REFERENCES recurring_transactions(id) ON DELETE SET NULL,
    INDEX idx_user_bills (user_id, due_date),
    INDEX idx_bill_status (status, due_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- REPORTS & ANALYTICS
-- =============================================

-- Saved reports configuration
CREATE TABLE IF NOT EXISTS saved_reports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    report_name VARCHAR(255) NOT NULL,
    report_type VARCHAR(50) NOT NULL,
    configuration JSON NOT NULL, -- Store report parameters as JSON
    is_favorite BOOLEAN DEFAULT FALSE,
    last_generated_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_reports (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Monthly snapshots for trend analysis
CREATE TABLE IF NOT EXISTS account_snapshots (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id BIGINT NOT NULL,
    snapshot_date DATE NOT NULL,
    balance DECIMAL(19,4) NOT NULL,
    available_balance DECIMAL(19,4),
    total_income DECIMAL(19,4) DEFAULT 0,
    total_expenses DECIMAL(19,4) DEFAULT 0,
    net_change DECIMAL(19,4) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE,
    UNIQUE KEY uk_account_snapshot (account_id, snapshot_date),
    INDEX idx_snapshot_date (snapshot_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- NOTIFICATIONS & ALERTS
-- =============================================

-- Notification templates
CREATE TABLE IF NOT EXISTS notification_types (
    id INT AUTO_INCREMENT PRIMARY KEY,
    type_code VARCHAR(50) NOT NULL UNIQUE,
    type_name VARCHAR(100) NOT NULL,
    default_enabled BOOLEAN DEFAULT TRUE,
    template_subject VARCHAR(255),
    template_body TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- User notifications
CREATE TABLE IF NOT EXISTS notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    notification_type_id INT NOT NULL,
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    severity ENUM('INFO', 'WARNING', 'ERROR', 'SUCCESS') DEFAULT 'INFO',
    is_read BOOLEAN DEFAULT FALSE,
    read_at TIMESTAMP NULL,
    related_entity_type VARCHAR(50), -- 'transaction', 'budget', 'goal', etc.
    related_entity_id BIGINT,
    action_url VARCHAR(500),
    expires_at TIMESTAMP NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (notification_type_id) REFERENCES notification_types(id),
    INDEX idx_user_notifications (user_id, is_read, created_at),
    INDEX idx_notification_expires (expires_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- AUDIT & SECURITY
-- =============================================

-- Audit log for important actions
CREATE TABLE IF NOT EXISTS audit_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    action VARCHAR(100) NOT NULL,
    entity_type VARCHAR(50),
    entity_id BIGINT,
    old_values JSON,
    new_values JSON,
    ip_address VARCHAR(45),
    user_agent VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_user_audit (user_id, created_at),
    INDEX idx_entity_audit (entity_type, entity_id),
    INDEX idx_audit_date (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- User sessions
CREATE TABLE IF NOT EXISTS user_sessions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    session_token VARCHAR(255) NOT NULL UNIQUE,
    refresh_token VARCHAR(255) UNIQUE,
    ip_address VARCHAR(45),
    user_agent VARCHAR(500),
    is_active BOOLEAN DEFAULT TRUE,
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_activity_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_session_token (session_token),
    INDEX idx_user_sessions (user_id, is_active),
    INDEX idx_session_expiry (expires_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- =============================================
-- INITIAL DATA
-- =============================================

-- Insert default transaction statuses
INSERT INTO transaction_status (status_code, status_name, description) VALUES
('COMPLETED', 'Completed', 'Transaction has been completed'),
('PENDING', 'Pending', 'Transaction is pending'),
('CANCELLED', 'Cancelled', 'Transaction has been cancelled'),
('FAILED', 'Failed', 'Transaction failed'),
('REVERSED', 'Reversed', 'Transaction has been reversed')
ON DUPLICATE KEY UPDATE status_code=status_code;

-- Insert default account types
INSERT INTO account_types (type_code, type_name, category) VALUES
('CHECKING', 'Checking Account', 'ASSET'),
('SAVINGS', 'Savings Account', 'ASSET'),
('CREDIT_CARD', 'Credit Card', 'LIABILITY'),
('INVESTMENT', 'Investment Account', 'ASSET'),
('LOAN', 'Loan', 'LIABILITY'),
('MORTGAGE', 'Mortgage', 'LIABILITY'),
('CASH', 'Cash', 'ASSET'),
('RETIREMENT', 'Retirement Account', 'ASSET'),
('CRYPTO', 'Cryptocurrency', 'ASSET')
ON DUPLICATE KEY UPDATE type_code=type_code;

-- Insert default notification types
INSERT INTO notification_types (type_code, type_name, template_subject, template_body) VALUES
('BUDGET_ALERT', 'Budget Alert', 'Budget Alert: {budget_name}', 'You have reached {percentage}% of your budget for {category}'),
('BILL_REMINDER', 'Bill Reminder', 'Bill Due: {bill_name}', 'Your bill for {bill_name} is due on {due_date}'),
('GOAL_PROGRESS', 'Goal Progress', 'Goal Update: {goal_name}', 'You have reached {percentage}% of your goal!'),
('LOW_BALANCE', 'Low Balance Alert', 'Low Balance Alert', 'Your account {account_name} has a low balance of {balance}'),
('LARGE_TRANSACTION', 'Large Transaction Alert', 'Large Transaction Detected', 'A large transaction of {amount} was detected on {account_name}')
ON DUPLICATE KEY UPDATE type_code=type_code;

-- Insert system categories (examples)
INSERT INTO categories (user_id, category_name, category_type, is_system, icon, color) VALUES
(NULL, 'Salary', 'INCOME', TRUE, 'wallet', '#4CAF50'),
(NULL, 'Freelance', 'INCOME', TRUE, 'briefcase', '#8BC34A'),
(NULL, 'Investment Income', 'INCOME', TRUE, 'trending-up', '#00BCD4'),
(NULL, 'Groceries', 'EXPENSE', TRUE, 'shopping-cart', '#FF9800'),
(NULL, 'Utilities', 'EXPENSE', TRUE, 'zap', '#FFC107'),
(NULL, 'Rent/Mortgage', 'EXPENSE', TRUE, 'home', '#795548'),
(NULL, 'Transportation', 'EXPENSE', TRUE, 'car', '#607D8B'),
(NULL, 'Entertainment', 'EXPENSE', TRUE, 'film', '#E91E63'),
(NULL, 'Healthcare', 'EXPENSE', TRUE, 'heart', '#F44336'),
(NULL, 'Education', 'EXPENSE', TRUE, 'book', '#3F51B5'),
(NULL, 'Transfer', 'TRANSFER', TRUE, 'repeat', '#9E9E9E')
ON DUPLICATE KEY UPDATE category_name=category_name;

