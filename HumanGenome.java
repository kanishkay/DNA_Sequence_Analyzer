/*
Design - HumanGenome Class

Variables:
- String genomeName (stores name of the genome)
- int numGenes (stores the number of genes in the genome)
- int numChromosomes (stores the number of chromosomes in the genome)
- int numCells (stores the number of cells in the body)

Constructors:
- HumanGenome(): Initializes all instance variables to default values (empty string for genomeName, 0 for ints).
- HumanGenome(String genomeName, int numGenes, int numChromosomes, int numCells): Initializes the instance variables with the provided parameter values using assignment

Instance Methods:
- Getter Methods:
    - String getGenomeName(): Returns genomeName
    - int getNumGenes(): Returns numGenes
    - int getNumChromosomes(): Returns numChromosomes
    - int getNumCells(): Returns numCells
- Setter Methods:
    - void setGenomeName(String genomeName): sets genomeName
    - void setNumGenes(int numGenes): sets numGenes
    - void setNumChromosomes(int numChromosomes): sets numChromosomes
    - void setNumCells(int numCells): sets numCells
- Other Method:
    - void print(): Prints all genome information (genome name, number of genes, number of chromosomes, number of cells) in a formatted way
*/
public class HumanGenome {
    // Variables
    private String genomeName;
    private int numGenes, numChromosomes, numCells;
    // Default Constructor
    public HumanGenome(){
        genomeName = "";
        numGenes = 0;
        numChromosomes = 0;
        numCells = 0;
    }
    //  Overloaded constructor
    public HumanGenome(String genomeName, int numGenes,int numChromosomes, int numCells) {
        setGenomeName(genomeName);
        setNumGenes(numGenes);
        setNumChromosomes(numChromosomes);
        setNumCells(numCells);
    }

    // Getter and Setter Methods
    public String getGenomeName() {
        return genomeName;
    }
    public void setGenomeName(String genomeName) {
        this.genomeName = genomeName;
    }
    public int getNumGenes() {
        return numGenes;
    }
    public void setNumGenes(int numGenes) {
        this.numGenes = numGenes;
    }
    public int getNumChromosomes() {
        return numChromosomes;
    }
    public void setNumChromosomes(int numChromosomes) {
        this.numChromosomes = numChromosomes;
    }
    public int getNumCells() {
        return numCells;
    }
    public void setNumCells(int numCells) {
        this.numCells = numCells;
    }

    // Print
    public void print(){
        System.out.printf("Genome Name: %s\n", getGenomeName());
        System.out.printf("Number of Genes: %d\n", getNumGenes());
        System.out.printf("Number of Chromosomes: %d\n", getNumChromosomes());
        System.out.printf("Number of Cells(In Trillion): %d\n", getNumCells());
    }
}
