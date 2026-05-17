CREATE TABLE IF NOT EXISTS members (
    id BIGSERIAL PRIMARY KEY,
    full_name VARCHAR(150) NOT NULL,
    gender VARCHAR(20) NOT NULL,
    date_of_birth DATE,
    date_of_death DATE,
    village VARCHAR(120),
    profession VARCHAR(120),
    photo_url VARCHAR(500),
    bio TEXT,
    alive_status BOOLEAN NOT NULL DEFAULT TRUE,
    generation_number INTEGER,
    father_id BIGINT,
    mother_id BIGINT
);

CREATE TABLE IF NOT EXISTS marriages (
    id BIGSERIAL PRIMARY KEY,
    member1_id BIGINT NOT NULL,
    member2_id BIGINT NOT NULL,
    marriage_date DATE,
    active_status BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS parent_child_relations (
    id BIGSERIAL PRIMARY KEY,
    parent_id BIGINT NOT NULL,
    child_id BIGINT NOT NULL,
    CONSTRAINT uq_parent_child UNIQUE (parent_id, child_id)
);

CREATE INDEX IF NOT EXISTS idx_member_full_name ON members (full_name);
CREATE INDEX IF NOT EXISTS idx_member_generation ON members (generation_number);
CREATE INDEX IF NOT EXISTS idx_marriage_member1 ON marriages (member1_id);
CREATE INDEX IF NOT EXISTS idx_marriage_member2 ON marriages (member2_id);
CREATE INDEX IF NOT EXISTS idx_relation_parent ON parent_child_relations (parent_id);
CREATE INDEX IF NOT EXISTS idx_relation_child ON parent_child_relations (child_id);

CREATE TABLE IF NOT EXISTS app_users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(64) NOT NULL UNIQUE,
    password VARCHAR(120) NOT NULL,
    role VARCHAR(32) NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_app_users_username ON app_users (username);

CREATE TABLE IF NOT EXISTS gallery_images (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(160) NOT NULL,
    description TEXT,
    image_url VARCHAR(500) NOT NULL,
    uploaded_by VARCHAR(120),
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_gallery_images_created_at ON gallery_images (created_at DESC);

CREATE TABLE IF NOT EXISTS news_updates (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(180) NOT NULL,
    summary VARCHAR(500) NOT NULL,
    content TEXT,
    published_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    active_status BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE INDEX IF NOT EXISTS idx_news_updates_published_at ON news_updates (published_at DESC);
CREATE INDEX IF NOT EXISTS idx_news_updates_active ON news_updates (active_status);
