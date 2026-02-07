# 🧬 DNA Double Helix Simulation 

📊 A Java-based project that simulates DNA double helix structure and nucleic acid properties, implementing complementary base pairing and calculating chemical properties through object-oriented design.

**Project Overview:** This system models DNA strands as complementary helixes (5' to 3' and 3' to 5' directions), representing nucleic acids with their chemical properties. The project demonstrates core OOP principles including encapsulation, composition, and data modeling of biological structures.

---

## 📁 Project Structure

- **`DNA.java`**: Core class managing double helix structure with complementary base pairing (A-T, C-G). Handles strand population, molar mass analysis, and density calculations.
- **`NucleicAcid.java`**: Represents individual nucleotides with properties (name, chemical formula, molar mass, density). Provides getter/setter methods and formatted output.
- **`HumanGenome.java`**: Models genome-level information including genome name, gene count, chromosome count, and cell count with complete encapsulation.
- **`DNADriver.java`**: Main driver class that tests DNA functionality with multiple sample strands, demonstrating all implemented features.

---

## 🔬 Key Features

- **Complementary Base Pairing**: Automatically generates complementary strand following Watson-Crick base pairing rules (Adenine↔Thymine, Cytosine↔Guanine).
- **Chemical Property Modeling**: Stores and manages authentic chemical data for each nucleotide including molecular formula, molar mass (g/mol), and density (g/cm³).
- **Molar Mass Analysis**: Identifies the nucleotide with highest molar mass across both helices, providing index and strand location.
- **Density Calculation**: Computes total density of all nucleotides in the complete double helix structure.
- **Dual Helix Display**: Outputs both LtoR (5'→3') and RtoL (3'→5') helix strands with indexed positions.
- **Object-Oriented Design**: Implements encapsulation, separation of concerns, and clean architecture principles.

---

## 🧪 Technical Highlights

| **Component** | **Implementation** |
|--------------|-------------------|
| **Data Structure** | Parallel arrays representing LtoR (5'→3') and RtoL (3'→5') helix strands |
| **Base Pairing** | Switch-case logic ensuring biochemically accurate complementary pairing |
| **Encapsulation** | Private fields with public getter/setter methods across all classes |
| **Chemical Accuracy** | Real molecular formulas and properties for Adenine, Thymine, Cytosine, Guanine |
| **Analysis Methods** | Statistical operations (max, sum) across nucleotide properties |
| **Output Formatting** | Printf-based formatted console output with proper units and labels |


---

## 🛠️ Technologies Used

- **Java** (Core OOP principles, Arrays, String manipulation)
- **Object-Oriented Design** (Encapsulation, Composition, Data Modeling)
- **Data Structures** (Parallel arrays for complementary strands)
- **Biochemistry Modeling** (Watson-Crick base pairing, molecular properties)

---

## 🚀 How to Run

1. **Compile all Java files:**
   ```bash
   javac DNA.java NucleicAcid.java HumanGenome.java DNADriver.java
   ```

2. **Run the driver class:**
   ```bash
   java DNADriver
   ```

3. **Expected behavior:**
   - Processes 5 predefined DNA strands: `"AGCCTAGGATCAG"`, `"AGCCTAGGATCTAGGATCAG"`, `"AGCCTATAGGATCAG"`, `"AAAGCCTAGGATAGGATCAG"`, `"AAAGCCTCTGAGGATAGGATCAG"`
   - Displays nucleotide properties for both helix strands with indexed positions
   - Shows molar mass and density analysis for each strand
   - Separates each strand analysis with clear dividers

---

## 📚 Class Architecture

### **NucleicAcid** (Nucleotide Model)
- **Stores**: name, chemical formula, molar mass, density
- **Provides**: Complete getter/setter interface, formatted print method
- **Example**: Adenine (C₅H₅N₅, 135.13 g/mol, 1.600 g/cm³)

### **DNA** (Double Helix Manager)
- **Manages**: Two complementary helix arrays (LtoRHelix, RtoLHelix)
- **Functions**: Strand population, property analysis, formatted output
- **Key Methods**: `LtoRHelixpopulate()`, `highestMolarMass()`, `totalDensity()`, `print()`

### **HumanGenome** (Genome Information)
- **Tracks**: Genome name, gene count, chromosome count, cell count
- **Purpose**: Demonstrates larger-scale biological data modeling

### **DNADriver** (Test Harness)
- **Tests**: Multiple DNA sequences with varying lengths and compositions
- **Validates**: All DNA class methods and edge cases

---

## 📫 Contact

**LinkedIn:** [www.linkedin.com/in/kanishkayadvv](https://www.linkedin.com/in/kanishkayadvv)

**Author:** Kanishka Yadav

---
