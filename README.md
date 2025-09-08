# aplicação de sms em pring boot

# funcionalidade:

criar mensagens via API REST
listar mensagens
listar mensagens filtradras
simular envio de de mensagens

# endPoints criados:

POST /mensagens

GET /mensagens

GET /mensagens?status=Enviada

POST /mensagens/{id}/enviar

# console do banco de dados h2

http://localhost:8080/h2-console

# exemplo de envio de mensagem via postman:

{
"destinatario": "4002-8922",
"conteudo": "Olá, tudo bem com vc?"
}
