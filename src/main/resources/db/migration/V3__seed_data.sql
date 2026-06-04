INSERT INTO equipe_tecnica (nome, horario_inicio, horario_final, intervalo_inicio, intervalo_final)
VALUES
    ('Equipe Norte', '08:00:00', '17:00:00', '12:00:00', '13:00:00'),
    ('Equipe Sul', '09:00:00', '18:00:00', '12:30:00', '13:30:00');

INSERT INTO atividade (nome, descricao, horas_de_servico)
VALUES
    ('Instalacao de roteador', 'Instalacao e configuracao inicial do equipamento no cliente', 2),
    ('Manutencao preventiva', 'Checklist tecnico e testes de conectividade', 1);

INSERT INTO agenda_servico (
    atividade_id,
    equipe_tecnica_id,
    dia,
    hora_inicial,
    hora_final,
    coordenada_x,
    coordenada_y,
    os_codigo,
    criador
)
VALUES
    (
        (SELECT id FROM atividade WHERE nome = 'Instalacao de roteador'),
        (SELECT id FROM equipe_tecnica WHERE nome = 'Equipe Norte'),
        DATE '2026-06-04',
        TIMESTAMP '2026-06-04 09:00:00',
        TIMESTAMP '2026-06-04 11:00:00',
        -46.6333090,
        -23.5505200,
        'OS-1001',
        'sistema'
    ),
    (
        (SELECT id FROM atividade WHERE nome = 'Manutencao preventiva'),
        (SELECT id FROM equipe_tecnica WHERE nome = 'Equipe Sul'),
        DATE '2026-06-04',
        TIMESTAMP '2026-06-04 14:00:00',
        TIMESTAMP '2026-06-04 15:00:00',
        -47.8825000,
        -15.7942000,
        'OS-1002',
        'sistema'
    );

