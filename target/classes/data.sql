-- Categorias padrão (inserir apenas se tabela vazia)
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (1, 'Alimentação', 'bi-egg-fried', '#ef4444');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (2, 'Transporte', 'bi-car-front', '#f59e0b');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (3, 'Lazer', 'bi-controller', '#8b5cf6');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (4, 'Saúde', 'bi-heart-pulse', '#22c55e');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (5, 'Moradia', 'bi-house', '#3b82f6');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (6, 'Educação', 'bi-book', '#06b6d4');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (7, 'Assinaturas', 'bi-tv', '#ec4899');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (8, 'Compras', 'bi-bag', '#f97316');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (9, 'Vestuário', 'bi-handbag', '#a855f7');
INSERT IGNORE INTO categoria (id, nome, icone, cor) VALUES (10, 'Outros', 'bi-three-dots', '#6b7280');

-- Usuário padrão para login (senha: admin123 com BCrypt)
INSERT IGNORE INTO usuario (id, username, password, role) VALUES (1, 'lucas', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN');

-- Configuração padrão
INSERT IGNORE INTO configuracao (id, nome_usuario, cor_primaria, tema_escuro) VALUES (1, 'Lucas', '#4f46e5', false);
