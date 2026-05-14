CREATE TABLE scholarships (
                              id BIGSERIAL PRIMARY KEY,
                              title VARCHAR(255) NOT NULL,
                              description TEXT,
                              university VARCHAR(255),
                              country VARCHAR(100)
);