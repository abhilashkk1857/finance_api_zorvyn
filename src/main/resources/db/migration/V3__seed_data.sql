-- Admin user
INSERT INTO users (email, password, role, status, first_name, last_name) VALUES (
    'admin@example.com',
    '$2y$10$/GdDoJMfKlxoP8F.n4JTu.1hJZcZ4sE1LZQFJH4rATQp4F.vlX5Jq',
    'ADMIN',
    'ACTIVE',
    'Admin',
    'User'
);

-- Analyst user
INSERT INTO users (email, password, role, status, first_name, last_name) VALUES (
    'analyst@example.com',
    '$2y$10$/GdDoJMfKlxoP8F.n4JTu.1hJZcZ4sE1LZQFJH4rATQp4F.vlX5Jq',
    'ANALYST',
    'ACTIVE',
    'Analyst',
    'User'
);

-- Viewer user
INSERT INTO users (email, password, role, status, first_name, last_name) VALUES (
    'viewer@example.com',
    '$2y$10$/GdDoJMfKlxoP8F.n4JTu.1hJZcZ4sE1LZQFJH4rATQp4F.vlX5Jq',
    'VIEWER',
    'ACTIVE',
    'Viewer',
    'User'
);
