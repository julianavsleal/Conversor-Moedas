# 💱 Conversor de Moedas 

Este projeto é um **conversor de moedas** desenvolvido em Java.  
Ele utiliza a [ExchangeRate API](https://www.exchangerate-api.com/) para obter cotações em tempo real e permite converter valores entre diferentes moedas diretamente pelo console.

---

## 🚀 Funcionalidades
- Conversão entre moedas: USD, BRL, EUR, GBP, JPY, CAD.
- Exibe a **taxa de câmbio usada** e o **valor convertido**.
- Interface simples via console.
- Parsing de JSON com **Gson**.

---

## 🛠️ Tecnologias utilizadas
- **Java 17+**
- **ExchangeRate-API**
- **Gson** (para manipulação de JSON)

---

## 📌 Pré-requisitos
- Ter o **Java 17 ou superior** instalado.
- Ter o **IntelliJ IDEA** (ou outra IDE) configurado.
- Criar uma conta gratuita na [ExchangeRate API](https://www.exchangerate-api.com/) e obter sua **API key**.

---

## ⚙️ Configuração da API Key no IntelliJ IDEA
1. Abra o projeto no IntelliJ.
2. Vá em **Run → Edit Configurations...**.
3. Selecione sua aplicação.
4. Em **Environment variables**, adicione:
   API_KEY=SUA_CHAVE_AQUI
5. Salve e rode o projeto.

> ⚠️ A chave **não deve ser colocada diretamente no código**. O programa lê automaticamente a variável de ambiente `API_KEY`.

---

## ▶️ Como executar
Clone o repositório:
```bash
git clone https://github.com/julianavsleal/Conversor-Moedas.git
cd conversor-moedas

````
---

## 🖥️ Exemplo de uso

![Menu do Conversor de Moedas](img.png)




