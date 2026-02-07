# DNA Sequence Analysis Project

## Overview
This Java project simulates the structure and properties of DNA double helix strands by modeling nucleic acids (Adenine, Thymine, Cytosine, and Guanine) and their complementary base pairing. The program analyzes DNA sequences to compute chemical properties and identify structural characteristics.

## Project Structure

The project consists of four main classes:

### 1. `HumanGenome.java`
Represents general information about a human genome.

**Attributes:**
- `genomeName` - Name of the genome
- `numGenes` - Number of genes in the genome
- `numChromosomes` - Number of chromosomes
- `numCells` - Number of cells in the body (in trillions)

**Key Methods:**
- Constructors for default and parameterized initialization
- Getter and setter methods for all attributes
- `print()` - Displays all genome information in a formatted manner

### 2. `NucleicAcid.java`
Models individual nucleic acid bases with their chemical properties.

**Attributes:**
- `name` - Name of the nucleic acid (Adenine, Thymine, Cytosine, or Guanine)
- `chemicalFormula` - Chemical formula of the base
- `molarMass` - Molar mass in g/mol
- `density` - Density in g/cm³

**Key Methods:**
- Constructors for initialization
- Getter and setter methods
- `print()` - Displays chemical properties with proper units

### 3. `DNA.java`
Represents a complete DNA double helix structure.

**Attributes:**
- `LtoRHelix` - Array storing nucleic acids for the left-to-right strand
- `RtoLHelix` - Array storing nucleic acids for the complementary right-to-left strand

**Key Methods:**
- `LtoRHelixpopulate(String strand)` - Populates both helix arrays based on input DNA sequence, automatically creating complementary base pairs:
  - A pairs with T
  - T pairs with A
  - C pairs with G
  - G pairs with C
- `print()` - Displays all nucleic acids in both strands with their properties
- `highestMolarMass()` - Identifies and displays the nucleic acid with the highest molar mass
- `totalDensity()` - Calculates and displays the sum of densities for all nucleic acids in both strands

### 4. `DNADriver.java`
Main driver class that demonstrates the functionality of the DNA analysis system.

**Functionality:**
- Tests multiple DNA sequences
- Creates DNA objects from sequence strings
- Displays complete strand information
- Analyzes chemical properties (highest molar mass, total density)

## Features

- **Automatic Complementary Base Pairing**: The program automatically generates the complementary strand following Watson-Crick base pairing rules
- **Chemical Property Analysis**: Calculates molar mass and density for each nucleic acid
- **Data Visualization**: Formatted output displays all strand information clearly
- **Statistical Analysis**: Identifies maximum molar mass and computes total density across both strands

## Nucleic Acid Properties

The program uses the following chemical properties:

| Base | Formula | Molar Mass (g/mol) | Density (g/cm³) |
|------|---------|-------------------|-----------------|
| Adenine | C₅H₅N₅ | 135.13 | 1.600 |
| Thymine | C₅H₆N₂O₂ | 126.115 | 1.223 |
| Cytosine | C₄H₅N₃O | 111.10 | 1.550 |
| Guanine | C₅H₅N₅O | 151.13 | 2.200 |

## Sample Input/Output

**Input DNA Sequence:**
```
AGCCTAGGATCAG
```

**Output:**
- Displays both helix strands with nucleic acid properties at each position
- Identifies highest molar mass: Guanine at 151.13 g/mol
- Calculates total density: 43.188 g/cm³

## How to Run

1. Compile all Java files:
```bash
javac HumanGenome.java NucleicAcid.java DNA.java DNADriver.java
```

2. Run the driver class:
```bash
java DNADriver
```

## Test Cases

The program includes five test DNA sequences:
1. `AGCCTAGGATCAG` (13 bases)
2. `AGCCTAGGATCTAGGATCAG` (20 bases)
3. `AGCCTATAGGATCAG` (15 bases)
4. `AAAGCCTAGGATAGGATCAG` (20 bases)
5. `AAAGCCTCTGAGGATAGGATCAG` (23 bases)

## Learning Objectives

This project demonstrates:
- Object-oriented programming principles (encapsulation, constructors, methods)
- Array manipulation and iteration
- String processing and character analysis
- Scientific computation and data modeling
- Formatted output and data presentation

## Future Enhancements

Potential improvements could include:
- RNA transcription simulation
- Mutation detection and analysis
- GC content calculation
- DNA sequence validation
- Support for ambiguous nucleotide codes
- Sequence alignment algorithms

## Author Notes

This project was developed as an educational tool to understand DNA structure and practice object-oriented programming in Java. The chemical properties used are approximate values for educational purposes.

## Requirements

- Java Development Kit (JDK) 8 or higher
- No external libraries required

