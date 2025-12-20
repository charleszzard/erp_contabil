-- 1. Tabela de Plano de Contas (Ex: 1.1 Caixa, 2.1 Fornecedores)
CREATE TABLE plano_contas (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id UUID NOT NULL REFERENCES tenants(id),
    codigo VARCHAR(20) NOT NULL, -- Ex: '1.1.01'
    nome VARCHAR(255) NOT NULL,  -- Ex: 'Caixa Geral'
    tipo VARCHAR(20) NOT NULL,   -- 'ATIVO', 'PASSIVO', 'RECEITA', 'DESPESA'
    aceita_lancamento BOOLEAN DEFAULT TRUE, -- Se for conta 'mãe' (Sintética), não aceita valor direto
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT unique_codigo_tenant UNIQUE (codigo, tenant_id)
);

-- 2. Cabeçalho do Lançamento (A "Capa" do movimento)
CREATE TABLE lancamentos (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id UUID NOT NULL REFERENCES tenants(id),
    empresa_id UUID NOT NULL REFERENCES empresas(id),
    data_lancamento DATE NOT NULL,
    historico TEXT, -- Ex: "Pagamento de conta de luz ref mês 05"
    valor_total DECIMAL(19, 4) NOT NULL, -- Soma total para conferência
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 3. Itens do Lançamento (Onde o dinheiro sai e entra - Débito/Crédito)
CREATE TABLE lancamento_itens (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    lancamento_id UUID NOT NULL REFERENCES lancamentos(id),
    conta_id UUID NOT NULL REFERENCES plano_contas(id),
    tipo_partida CHAR(1) NOT NULL CHECK (tipo_partida IN ('D', 'C')), -- D=Débito, C=Crédito
    valor DECIMAL(19, 4) NOT NULL
);

-- Índices para deixar o sistema rápido nas buscas
CREATE INDEX idx_plano_contas_tenant ON plano_contas(tenant_id);
CREATE INDEX idx_lancamentos_empresa_data ON lancamentos(empresa_id, data_lancamento);