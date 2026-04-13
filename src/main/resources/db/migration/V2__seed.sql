INSERT INTO users (id, name, email, password, created_at) VALUES (
    '00000000-0000-0000-0000-000000000001',
    'Test User',
    'test@example.com',
    '$2a$12$cSlAHs943P5MpJJD2uW05OzdNN6a9C5MluW5Ub9tCpki5KqcjrrJ2',
    NOW()
);

INSERT INTO project (id, name, description, owner_id, created_at) VALUES (
    '00000000-0000-0000-0000-000000000002',
    'Sample Project',
    'A sample project for testing',
    '00000000-0000-0000-0000-000000000001',
    NOW()
);

INSERT INTO task (id, title, description, status, priority, project_id, created_at, updated_at) VALUES (
    '00000000-0000-0000-0000-000000000003',
    'Design homepage',
    'Create wireframes for homepage',
    'todo',
    'high',
    '00000000-0000-0000-0000-000000000002',
    NOW(),
    NOW()
);

INSERT INTO task (id, title, description, status, priority, project_id, created_at, updated_at) VALUES (
    '00000000-0000-0000-0000-000000000004',
    'Setup database',
    'Configure PostgreSQL and run migrations',
    'in_progress',
    'medium',
    '00000000-0000-0000-0000-000000000002',
    NOW(),
    NOW()
);

INSERT INTO task (id, title, description, status, priority, project_id, created_at, updated_at) VALUES (
    '00000000-0000-0000-0000-000000000005',
    'Write README',
    'Document the project setup and architecture',
    'done',
    'low',
    '00000000-0000-0000-0000-000000000002',
    NOW(),
    NOW()
);
