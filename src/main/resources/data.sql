-- Seed by name so existing category IDs and expense references stay intact.
INSERT IGNORE INTO categories (name) VALUES
('Food'),
('Travel'),
('Bills'),
('Shopping'),
('Health'),
('Other');
