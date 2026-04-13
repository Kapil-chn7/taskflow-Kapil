CREATE TABLE users (
    id UUID PRIMARY KEY NOT NULL,
    name VARCHAR(30) NOT NULL,
    email VARCHAR(50) NOT NULL UNIQUE,
    password text NOT NULL,
    created_at TIMESTAMP NOT NULL
);

CREATE TABLE project (
    id UUID PRIMARY KEY NOT NULL,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(500),
    owner_id UUID,
    created_at TIMESTAMP NOT NULL,
    FOREIGN KEY (owner_id) REFERENCES users(id) ON DELETE CASCADE
);

    --Note I was getting error with JPA & Postgres Enum type, 
    --so I enforced it in Java classes for both status 
    --& priority
CREATE TABLE task (
    id UUID PRIMARY KEY NOT NULL,
    title VARCHAR(200) NOT NULL,
    description VARCHAR(500),
    status VARCHAR(20) NOT NULL DEFAULT 'todo',
    priority VARCHAR(20) DEFAULT 'medium',
    project_id UUID,
    assignee_id UUID,
    due_date DATE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (project_id) REFERENCES project(id) ON DELETE CASCADE,
    FOREIGN KEY (assignee_id) REFERENCES users(id) ON DELETE SET NULL
);
