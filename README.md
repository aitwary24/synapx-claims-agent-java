@"
# Autonomous Insurance Claims Processing Agent

## Project Overview

This project is a lightweight Java-based agent designed to process FNOL (First Notice of Loss) documents and automate insurance claim routing.

The agent:
- Extracts key information from FNOL PDF documents
- Detects missing mandatory fields
- Applies predefined routing rules
- Produces structured JSON output with routing explanation

## Functional Requirements Covered

- FNOL document ingestion
- Field extraction
- Mandatory field validation
- Business rule routing
- JSON output

## Project Structure

synapx-claims-agent
│── pom.xml
│── README.md
└── src
    └── main
        └── java
            └── com
                └── synapx
                    └── claims
                        ├── Main.java
                        ├── model
                        │   └── ClaimData.java
                        ├── parser
                        │   └── FnolExtractor.java
                        └── rules
                            └── RoutingEngine.java

## Technology Stack

Java 8+  
Maven  
Apache PDFBox  
Jackson Databind  

## Business Rules

Estimated damage < 25,000 → Fast-track  
Missing mandatory fields → Manual Review  
Fraud keywords → Investigation Flag  
Injury claim → Specialist Queue  

## How to Run

mvn clean install  
mvn dependency:copy-dependencies  

java -cp target/classes;target/dependency/* com.synapx.claims.Main "<path-to-fnol-pdf>"

Example:

java -cp target/classes;target/dependency/* com.synapx.claims.Main "C:\Users\DELL\Downloads\ACORD-Automobile-Loss-Notice-12.05.16.pdf"

## Sample Output

{
  "extractedFields": {
    "policyNumber": "...",
    "date": "...",
    "description": "...",
    "estimatedDamage": "...",
    "claimType": "vehicle"
  },
  "missingFields": [],
  "recommendedRoute": "Fast-track",
  "reasoning": "Low damage amount"
}

## Conclusion

The application successfully processes FNOL documents, validates required fields, applies routing rules, and generates structured JSON output.

Developed as part of Synapx Junior Software Developer Assignment.
"@ | Out-File README.md -Encoding UTF8
