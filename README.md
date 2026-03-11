# 💰 Conversor de Moedas

Conversor de moedas via console em Java, com cotações em tempo real usando a **ExchangeRate API** e desserialização JSON com **GSON**.

---

## 📋 Funcionalidades

- 8 opções de conversão entre moedas:
  - USD → BRL (Dólar → Real)
  - BRL → USD (Real → Dólar)
  - EUR → BRL (Euro → Real)
  - BRL → EUR (Real → Euro)
  - USD → EUR (Dólar → Euro)
  - EUR → USD (Euro → Dólar)
  - GBP → BRL (Libra → Real)
  - BRL → GBP (Real → Libra)
- Cotações em **tempo real** via API
- Interface 100% via **console**
- Desserialização JSON com **GSON**

---

## 🛠️ Pré-requisitos

- **Java 17+** instalado
- **Maven 3.8+** instalado
- Conexão com a internet

---

## 🚀 Como Executar

### 1. Clone o projeto

```bash
git clone https://github.com/vitorpaladim/ExchangeAPI_Conversor.git
cd conversor-moedas
```

### 2. Compile e empacote com Maven

```bash
mvn clean package
```

### 3. Execute o JAR gerado

```bash
java -jar target/conversor-moedas-1.0.0-jar-with-dependencies.jar
```

---

## 🖥️ Exemplo de Uso no Console

```
╔════════════════════════════════════════╗
║      💰 CONVERSOR DE MOEDAS 💰         ║
║     Cotações em Tempo Real              ║
╚════════════════════════════════════════╝

┌────────────────────────────────────────┐
│          OPÇÕES DE CONVERSÃO           │
├────────────────────────────────────────┤
│  1. USD  →  BRL  (Dólar → Real)        │
│  2. BRL  →  USD  (Real → Dólar)        │
│  ...                                   │
│  0. Sair                               │
└────────────────────────────────────────┘
Escolha uma opção: 1

💱 Conversão: USD → BRL
Digite o valor em USD: 100

⏳ Buscando cotação atualizada...

╔════════════════════════════════════════╗
║            RESULTADO                   ║
╠════════════════════════════════════════╣
║  Valor original :     100.00 USD       ║
║  Taxa de câmbio :   5.720000           ║
║  Valor convertido:   572.00 BRL        ║
╚════════════════════════════════════════╝
```

---

## 📁 Estrutura do Projeto

```
conversor-moedas/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── com/
                └── conversor/
                    ├── ConversorMoedas.java       # Main - menu e interação
                    ├── ExchangeRateService.java   # Chamada HTTP à API
                    └── ExchangeRateResponse.java  # Modelo GSON (desserialização)
```

---

## 🔑 API Utilizada

- **ExchangeRate API** — [https://www.exchangerate-api.com](https://www.exchangerate-api.com)
- Endpoint usado: `GET /v6/{API_KEY}/pair/{origem}/{destino}`
- Resposta JSON desserializada com **GSON** no modelo `ExchangeRateResponse`

---

## 📦 Dependências

| Biblioteca | Versão | Uso |
|------------|--------|-----|
| GSON       | 2.11.0 | Desserialização do JSON da API |

> Java 11+ `HttpClient` nativo é usado para as requisições HTTP (sem dependência extra).

---

## 👨‍💻 Autor

Desenvolvido como parte do **Desafio Alura** — One Oracle Next Education.
