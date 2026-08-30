# Sistema de Triagem Curricular para Microempreendedores

> **Status do Projeto:**  Em desenvolvimento (Projeto Integrador - Fatec)

## Sobre o Projeto
Este sistema está sendo desenvolvido como Projeto Integrador no curso de Análise e Desenvolvimento de Sistemas da Fatec. O objetivo principal é democratizar e otimizar o processo de recrutamento para pequenos empreendedores, criando uma ferramenta acessível que automatiza a triagem de currículos e facilita a seleção de candidatos ideais.

## Tecnologias Utilizadas
* **Back-end:** Java
* **Front-end:** HTML

## Funcionalidades e Roadmap (Próximos Passos)
Como o projeto está em desenvolvimento ativo para entrega ao final do semestre, as funcionalidades estão sendo construídas em etapas:

- [x] Estruturação da base do projeto em Java e HTML.
- [x] Definição da lógica de leitura e categorização de dados básicos.
- [ ] Implementação da interface do usuário (UI) para upload de currículos.
- [ ] Integração de filtros de busca por competências e palavras-chave.
- [ ] Refinamento da usabilidade com foco em usuários leigos em tecnologia.

## Aprendizados e Foco
O desenvolvimento deste sistema tem sido um laboratório prático para aplicar conceitos de engenharia de software, lógica de programação em Java e estruturação web, com foco direto na resolução de uma dor real do mercado de trabalho.
                                     HTML
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Vagas Locais - Trabalhe Conosco</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; background-color: #f4f4f9; }
        .container { background: white; padding: 20px; border-radius: 8px; box-shadow: 0px 0px 10px rgba(0,0,0,0.1); max-width: 500px; }
        input, textarea, button { width: 100%; margin-top: 5px; margin-bottom: 15px; padding: 10px; box-sizing: border-box; }
        button { background-color: #28a745; color: white; border: none; cursor: pointer; font-weight: bold; border-radius: 4px; }
        button:hover { background-color: #218838; }
        .lgpd-box { display: flex; align-items: flex-start; gap: 10px; margin-bottom: 15px; }
        .lgpd-box input { width: auto; margin-top: 3px; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Vaga: Atendente de Loja</h2>
        <p>Preencha seus dados abaixo para se candidatar à vaga na sua região.</p>
                                       JAVA 
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Mapeia a URL que o HTML vai chamar
@WebServlet("/receber-curriculo")
public class TriagemServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
}
