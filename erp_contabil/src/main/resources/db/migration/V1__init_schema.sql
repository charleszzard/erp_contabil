CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Enum para Status (padronização)
CREATE TYPE status_type AS ENUM ('ATIVO', 'INATIVO', 'PENDENTE', 'BLOQUEADO');
CREATE TYPE doc_type AS ENUM ('NFE', 'NFSE', 'CONTRATO', 'GUIA', 'OUTROS');

-- 1. O Escritório de Contabilidade (Dono da conta SaaS)
CREATE TABLE tenants (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    nome_fantasia VARCHAR(255) NOT NULL,
    cnpj VARCHAR(14) UNIQUE NOT NULL,
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 2. Usuários (Tanto contadores quanto clientes finais)
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id UUID REFERENCES tenants(id),
    nome_completo VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    senha_hash VARCHAR(255) NOT NULL,
    tipo_usuario VARCHAR(50) NOT NULL, -- 'ADMIN', 'CONTADOR', 'CLIENTE'
    status status_type DEFAULT 'ATIVO',
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 3. Empresas (Clientes do escritório)
CREATE TABLE empresas (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id UUID NOT NULL REFERENCES tenants(id),
    razao_social VARCHAR(255) NOT NULL,
    nome_fantasia VARCHAR(255),
    cnpj VARCHAR(14) NOT NULL,
    regime_tributario VARCHAR(50),
    endereco_completo TEXT,
    email_contato VARCHAR(255), -- Adicionado aqui para evitar a migration V2 se quiser, ou mantenha sem e deixe a V2 criar
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT unique_cnpj_tenant UNIQUE (cnpj, tenant_id)
);

-- 4. Vínculo: Qual usuário tem acesso a qual empresa?
CREATE TABLE permissoes_usuario_empresa (
    user_id UUID REFERENCES users(id),
    empresa_id UUID REFERENCES empresas(id),
    PRIMARY KEY (user_id, empresa_id)
);

-- --- REMOVIDO: Lançamentos e Itens (Isso vai para o V3) ---

-- 5. Documentos
CREATE TABLE documentos (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id UUID NOT NULL REFERENCES tenants(id),
    empresa_id UUID NOT NULL REFERENCES empresas(id),
    tipo doc_type NOT NULL,
    nome_arquivo VARCHAR(255) NOT NULL,
    caminho_storage VARCHAR(500) NOT NULL,
    mes_referencia INT,
    ano_referencia INT,
    vencimento DATE,
    valor DECIMAL(19, 2),
    status_pagamento VARCHAR(20) DEFAULT 'ABERTO',
    upload_por UUID REFERENCES users(id),
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 6. Chamados
CREATE TABLE chamados (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id UUID NOT NULL REFERENCES tenants(id),
    empresa_id UUID REFERENCES empresas(id),
    aberto_por UUID REFERENCES users(id),
    assunto VARCHAR(255) NOT NULL,
    mensagem TEXT NOT NULL,
    status VARCHAR(20) DEFAULT 'ABERTO',
    prioridade VARCHAR(20) DEFAULT 'NORMAL',
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- 7. Interações do Chamado
CREATE TABLE interacoes_chamado (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    chamado_id UUID REFERENCES chamados(id),
    user_id UUID REFERENCES users(id),
    mensagem TEXT NOT NULL,
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

-- Índices
CREATE INDEX idx_users_tenant ON users(tenant_id);
CREATE INDEX idx_empresas_tenant ON empresas(tenant_id);
CREATE INDEX idx_docs_referencia ON documentos(empresa_id, ano_referencia, mes_referencia);
-- Removido índice de lancamentos pois a tabela não existe aqui