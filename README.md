# Multi-Domain Support Triage Agent

A terminal-based intelligent support triage system that processes customer support tickets across multiple domains and decides whether to respond or escalate.

## Supported Domains
- HackerRank Support
- Claude Help Center
- Visa Support

## Features
- Multi-domain ticket classification
- Risk-based escalation (fraud, security, identity theft)
- Keyword retrieval from support corpus
- CSV input and output
- Malicious input detection

## How to Run

### Prerequisites
- Java 17+

### Steps
1. Clone the repo
   git clone https://github.com/deva5808/support-triage-agent.git
   cd support-triage-agent

2. Create output folder
   mkdir out

3. Compile
   cd src
   javac -encoding UTF-8 -d ..\out Main.java Classifier.java ProductArea.java EscalationChecker.java Retriever.java ResponseGenerator.java CSVParser.java
   cd ..

4. Run
   java -cp out Main

5. Check results
   output\results.csv

## Input Format
CSV file with fields:
- issue - main problem description
- subject - optional context
- company - HackerRank / Claude / Visa / None

## Output Format
CSV file with fields:
- status - replied / escalated
- product_area - classified support area
- response - grounded response from corpus
- justification - reasoning for decision
- request_type - bug / product_issue / feature_request / invalid

## Project Structure
support-triage-agent/
├── src/
│   ├── Main.java
│   ├── Classifier.java
│   ├── ProductArea.java
│   ├── EscalationChecker.java
│   ├── Retriever.java
│   ├── ResponseGenerator.java
│   └── CSVParser.java
├── data/
│   ├── support_tickets.csv
│   ├── sample_support_tickets.csv
│   └── support_corpus.txt
└── output/
    └── results.csv

## Author
Devashish Kachare
