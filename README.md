# 🚗 🅿️ Sistema de Estacionamento SENAI

O **Estacionamento SENAI** é um sistema robusto de gerenciamento de estacionamento desenvolvido para controlar a entrada, saída e cobrança de veículos de diferentes categorias. 

Este projeto foi desenvolvido em **Java** e utiliza Programação Orientada a Objetos (POO) para criar uma estrutura flexível e escalável. ⚙️

## ✨ Funcionalidades Principais
- **🚗 Registro de Entrada:** Cadastra veículos (Carro, Moto, Caminhonete) de forma segura, com validação de modelo e placa.
- **📍 Vagas:** Monitoramento em tempo real de vagas livres e ocupadas.
- **💸 Cobrança Automática:** Cálculo automático de valores a pagar com base na categoria do veículo e duração da estadia.
- **🔎 Busca por Placa:** Localiza rapidamente um veículo pelo número de placa.
- **📊 Relatório do Dia:** Gera um resumo diário completo de arrecadação e movimentação do estacionamento.

---

## 🧑‍💻 Integrantes do Projeto
Este projeto foi realizado por uma equipe talentosa! 👇

*   Rafael Albino
*   Bernardo Cantú
*   Kassia Oliveira

---

## 🤖 Sobre o Conteúdo deste README
⚠️ **Atenção:** A descrição detalhada e a formatação deste `README.md` foram geradas por um modelo de IA local, o **Gemma 4 E4B**, visando melhorar a documentação do repositório.

## 🚀 Como Funciona (Visão Técnica)
O sistema utiliza as seguintes classes principais:
- `Veiculo`: Classe base que define atributos comuns e o método de cálculo de valor.
- `Moto`, `Carro`, `Caminhonete`: Subclasses que implementam lógicas de cobrança específicas para cada tipo de veículo.
- `CLI`: Responsável por toda a interação e apresentação dos menus no console.
- `App`: Ponto de entrada principal, gerenciando o ciclo de vida do estacionamento e o vetor de veículos.
- `VerificarInput`: Uma camada de validação que garante que todas as entradas do usuário (placa, hora, modelo) estejam corretas e no formato esperado.

## 📁 Estrutura do Código
```
src/
├── App.java             # Classe principal do sistema
├── CLI.java             # Interface de Usuário (Console)
├── Veiculo.java         # Classe base de Veículo
├── Carro.java           # Implementação de Carro
├── Caminhonete.java     # Implementação de Caminhonete
├── Moto.java            # Implementação de Moto
└── VerificarInput.java  # Validação de dados de entrada
```

---

**🚀 Testando o Código**
Para rodar o projeto, compile e execute a classe `App.java` no seu ambiente Java.

