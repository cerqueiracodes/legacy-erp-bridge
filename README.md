# Legacy ERP Bridge

API de integração em **Java (Spring Boot)** em produção, criada para conectar um ERP legado (**SQL Server**) a uma interface web responsiva (**PostgreSQL / Supabase**), permitindo que a equipe de vendas externa acesse dados atualizados de clientes fora da rede local da empresa.

## Problema e Solução

O ERP de uma distribuidora de cestas básicas (com vendas porta a porta) opera em um servidor local sem acesso externo direto. Para dar autonomia aos vendedores em campo, eliminando a necessidade de intermediários na equipe interna para consultar informações essenciais dos clientes (como saldo devedor, status de SPC, data do último pagamento e telefone), sem expor o banco legado à internet e mantendo dados sensíveis fora da sincronização, desenvolvi uma arquitetura híbrida:

1. **Extração segura:** A API em Java lê apenas os dados necessários por meio de uma *view* filtrada no SQL Server (`vw_ApiClientesJD`), aplicando o princípio do menor privilégio.
2. **Sincronização agendada:** O serviço sincroniza os registros automaticamente com o **Supabase (PostgreSQL)**.
3. **Acesso em campo:** Os vendedores consultam as informações por uma interface web mobile hospedada na **Vercel**.
4. **Feedback em tempo real:** Um webhook integrado ao **Telegram** notifica imediatamente sobre feedbacks e ocorrências reportadas pelo app.

## Tecnologias Utilizadas

* **Back-end:** Java, Spring Boot, Maven
* **Bancos de Dados:** SQL Server (ERP legado) e PostgreSQL (Supabase)
* **Front-end:** HTML, CSS e JavaScript (deploy via Vercel)
* **Integrações:** Telegram Bot API (webhooks) e agendamento via Windows Task Scheduler

## Segurança e Boas Práticas

* **Isolamento de credenciais:** Chaves de API, tokens e strings de conexão são mantidos fora do controle de versão (`.gitignore`), utilizando arquivos locais (`application-local.properties` / `.env`).
* **Acesso mínimo:** Leitura restrita a uma *view* dedicada no SQL Server, evitando exposição de tabelas sensíveis ou permissões de escrita no banco legado.
* **Controle de acesso:** A interface web exige autenticação com login e senha para que apenas vendedores autorizados consultem os dados.

---

Desenvolvido por **Bruna Cerqueira** • Estudante de Engenharia de Software
