# language: pt
Funcionalidade: Autenticação e Cadastro

  Cenário: Cadastro bem-sucedido de um novo usuário
    Dado que o usuário não está cadastrado no sistema
    Quando o usuário submete os dados válidos: nome, email e senha
    Então o sistema cria o usuário com sucesso
    E exibe mensagem "Cadastro realizado com sucesso"

  Cenário: Tentativa de cadastro com email já existente
    Dado que já existe um usuário cadastrado com email "teste@example.com"
    Quando o usuário tenta cadastrar com o mesmo email
    Então o sistema rejeita o cadastro
    E exibe mensagem "Email já cadastrado"

  Cenário: Login bem-sucedido
    Dado que existe um usuário cadastrado com email "teste@example.com" e senha "senha123"
    Quando o usuário tentar fazer login com esses dados
    Então o sistema autentica o usuário
    E redireciona para a página inicial

  Cenário: Login falha por senha incorreta
    Dado que existe um usuário cadastrado com email "teste@example.com" e senha "senha123"
    Quando o usuário tentar fazer login com senha "senhaIncorreta"
    Então o sistema não autentica o usuário
    E exibe mensagem "Credenciais inválidas"

  Cenário: Usuário solicita recuperação de senha
    Dado que o usuário esqueceu a senha
    Quando ele solicita recuperação de senha com email válido
    Então o sistema envia instruções para o email informado
    E exibe mensagem "Verifique seu email para instruções"