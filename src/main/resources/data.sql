INSERT INTO projects (name, address, status, created_at)
VALUES ('ЖК Алматы', 'ул. Абая 1', 'IN_PROGRESS', NOW());

INSERT INTO work_stages (name, project_id, status, amount, created_at)
VALUES ('Фундамент', 1, 'AWAITING_REVIEW', 5000000.00, NOW());

INSERT INTO avrs (work_stage_id, status, amount, created_at)
VALUES (1, 'PENDING_SIGNATURE', 5000000.00, NOW());

INSERT INTO defects (description, work_stage_id, status, created_at)
VALUES ('Трещина в фундаменте', 1, 'OPEN', NOW());