-- Active: 1758572566859@@127.0.0.1@5432@user-ms-db@public
-- User and User Roles
BEGIN;

SET LOCAL "lock_timeout" = '3s';
SET LOCAL "statement_timeout" = '10s';

CREATE TABLE IF NOT EXISTS user_roles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    role VARCHAR(50) UNIQUE NOT NULL CHECK (role ~ '^[A-Z0-9_]+$'),
    description VARCHAR(255) NOT NULL
);

COMMENT ON TABLE user_roles IS 'Roles de usuario para el sistema. Por ejemplo: CLIENTE, SOPORTE, ADMIN.';
COMMENT ON COLUMN user_roles.role IS 'Nombre del rol, estandarizado en mayúsculas.';
COMMENT ON COLUMN user_roles.description IS 'Descripción legible del rol.';

CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    document_number VARCHAR(20) NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    birth_date DATE,
    address VARCHAR(255),
    phone_number VARCHAR(20) UNIQUE,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role_id UUID NOT NULL REFERENCES user_roles(id) ON UPDATE CASCADE ON DELETE RESTRICT,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now(),
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now()
);


CREATE UNIQUE INDEX idx_users_document_number ON users (document_number);
CREATE UNIQUE INDEX idx_users_email ON users (email);
CREATE INDEX idx_users_role_id ON users (role_id);

ALTER TABLE users ADD CONSTRAINT chk_users_birth_date CHECK (birth_date <= CURRENT_DATE);
ALTER TABLE users ADD CONSTRAINT uq_users_document_email UNIQUE (document_number, email);

CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER update_users_updated_at
BEFORE UPDATE ON users
FOR EACH ROW
EXECUTE FUNCTION update_updated_at_column();

COMMIT;

-- Insert roles

BEGIN;

INSERT INTO user_roles (id, role, description) VALUES
    (gen_random_uuid(), 'CLIENT', 'Client'),
    (gen_random_uuid(), 'SUPPORT', 'Support'),
    (gen_random_uuid(), 'ADMIN', 'Admin')
ON CONFLICT (role) DO NOTHING; 

COMMIT;