/*
Design - NucleicAcid Class

Variables:
- String name (stores the nucleic acid's name)
- String chemicalFormula (stores the chemical formula)
- float molarMass (stores the molar mass in g/mol)
- float density (stores the density in g/cm3)

Constructors:
- NucleicAcid(): Default constructor initializes variables to empty string or 0.
- NucleicAcid(String name, String chemicalFormula, float molarMass, float density): Initializes the instance variables with the provided parameter values using assignment

Instance Methods:
- Getter Methods:
    - String getName(): Returns name
    - String getChemicalFormula(): Returns chemicalFormula
    - float getMolarMass(): Returns molarMass
    - float getDensity(): Returns density
- Setter Methods:
    - void setName(String name): Sets name.
    - void setChemicalFormula(String chemicalFormula): Sets chemicalFormula
    - void setMolarMass(float molarMass): Sets molarMass
    - void setDensity(float density): Sets density
- Other Method:
    - void print(): Prints all property values with units in a formatted way
 */
public class NucleicAcid {
    private String name, chemicalFormula;
    private float molarMass, density;
    // Default Constructor
    public NucleicAcid(){
        name = "";
        chemicalFormula = "";
        molarMass = 0;
        density = 0;
    }

    // Overloader Constructor
    public NucleicAcid(String name, String chemicalFormula, float molarMass, float density){
        setName(name);
        setChemicalFormula(chemicalFormula);
        setMolarMass(molarMass);
        setDensity(density);
    }

    // Getter and Setter Methods
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getChemicalFormula() {
        return chemicalFormula;
    }
    public void setChemicalFormula(String chemicalFormula) {
        this.chemicalFormula = chemicalFormula;
    }
    public float getMolarMass() {
        return molarMass;
    }
    public void setMolarMass(float molarMass) {
        this.molarMass = molarMass;
    }
    public float getDensity() {
        return density;
    }
    public void setDensity(float density) {
        this.density = density;
    }

    // Print
    public void print(){
        System.out.printf("Name: %s\n", getName());
        System.out.printf("Chemical Formula: %s \n", getChemicalFormula());
        System.out.printf("Molar Mass: %.2f g/mol \n", getMolarMass());
        System.out.printf("Density: %.3f g/cm3 \n", getDensity());
    }
}
