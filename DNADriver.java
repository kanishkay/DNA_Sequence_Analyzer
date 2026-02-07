/*
Design - DNADriver Class

Variables:
- String[] strands (an array storing sample DNA sequence strings to be tested)

Methods:
- main(String[] args): The entry point of the program.
    - Iterates over each DNA strand in the strands array.
    - For each strand:
        - Prints the strand number and sequence.
        - Creates a DNA object using sequence.
        - Calls the DNA object's print() method to display strand details.
        - Calls highestMolarMass() to display the nucleotide with the highest molar mass.
        - Calls totalDensity() to display total density of nucleotides in both helices.
*/

public class DNADriver {
    public static void main(String [] args) {
        String [] strands = {"AGCCTAGGATCAG", "AGCCTAGGATCTAGGATCAG", "AGCCTATAGGATCAG", "AAAGCCTAGGATAGGATCAG" , "AAAGCCTCTGAGGATAGGATCAG"};
        for(int i = 0; i < strands.length; i++) {
            System.out.printf("DNA Strand %d : %s\n", i + 1, strands[i]);
            DNA dna = new DNA(strands[i]);
            dna.print();
            System.out.print("Highest Molar Mass:\n");
            dna.highestMolarMass();
            System.out.print("Total Density:\n");
            dna.totalDensity();
            System.out.print("--------------------------------------------------------------------\n");
        }
    }
}
/*
Test Output:

DNA Strand 1 : AGCCTAGGATCAG
LtoRHelix: 1
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 2
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 3
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 4
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 5
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 6
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 7
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 8
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 9
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 10
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 11
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 12
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 13
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 1
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 2
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 3
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 4
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 5
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 6
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 7
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 8
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 9
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 10
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 11
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 12
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 13
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

Highest Molar Mass:
Highest molar mass is 151.13 g/mol at index 2 in LtoRHelix: Guanine
Total Density:
Total Density of all nucleic acids: 43.188
--------------------------------------------------------------------
DNA Strand 2 : AGCCTAGGATCTAGGATCAG
LtoRHelix: 1
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 2
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 3
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 4
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 5
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 6
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 7
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 8
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 9
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 10
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 11
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 12
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 13
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 14
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 15
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 16
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 17
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 18
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 19
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 20
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 1
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 2
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 3
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 4
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 5
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 6
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 7
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 8
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 9
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 10
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 11
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 12
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 13
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 14
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 15
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 16
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 17
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 18
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 19
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 20
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

Highest Molar Mass:
Highest molar mass is 151.13 g/mol at index 2 in LtoRHelix: Guanine
Total Density:
Total Density of all nucleic acids: 65.730
--------------------------------------------------------------------
DNA Strand 3 : AGCCTATAGGATCAG
LtoRHelix: 1
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 2
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 3
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 4
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 5
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 6
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 7
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 8
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 9
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 10
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 11
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 12
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 13
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 14
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 15
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 1
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 2
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 3
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 4
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 5
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 6
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 7
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 8
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 9
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 10
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 11
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 12
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 13
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 14
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 15
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

Highest Molar Mass:
Highest molar mass is 151.13 g/mol at index 2 in LtoRHelix: Guanine
Total Density:
Total Density of all nucleic acids: 48.834
--------------------------------------------------------------------
DNA Strand 4 : AAAGCCTAGGATAGGATCAG
LtoRHelix: 1
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 2
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 3
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 4
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 5
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 6
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 7
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 8
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 9
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 10
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 11
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 12
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 13
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 14
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 15
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 16
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 17
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 18
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 19
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 20
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 1
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 2
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 3
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 4
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 5
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 6
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 7
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 8
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 9
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 10
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 11
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 12
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 13
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 14
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 15
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 16
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 17
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 18
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 19
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 20
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

Highest Molar Mass:
Highest molar mass is 151.13 g/mol at index 4 in LtoRHelix: Guanine
Total Density:
Total Density of all nucleic acids: 64.803
--------------------------------------------------------------------
DNA Strand 5 : AAAGCCTCTGAGGATAGGATCAG
LtoRHelix: 1
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 2
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 3
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 4
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 5
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 6
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 7
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 8
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 9
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 10
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 11
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 12
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 13
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 14
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 15
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 16
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 17
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 18
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

LtoRHelix: 19
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 20
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

LtoRHelix: 21
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

LtoRHelix: 22
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

LtoRHelix: 23
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 1
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 2
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 3
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 4
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 5
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 6
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 7
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 8
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 9
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 10
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 11
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 12
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 13
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 14
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 15
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 16
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 17
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 18
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

RtoLHelix: 19
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 20
Name: Adenine
Chemical Formula: C5H5N5
Molar Mass: 135.13 g/mol
Density: 1.600 g/cm3

RtoLHelix: 21
Name: Guanine
Chemical Formula: C5H5N5O
Molar Mass: 151.13 g/mol
Density: 2.200 g/cm3

RtoLHelix: 22
Name: Thymine
Chemical Formula: C5H6N2O2
Molar Mass: 126.11 g/mol
Density: 1.223 g/cm3

RtoLHelix: 23
Name: Cytosine
Chemical Formula: C4H5N3O
Molar Mass: 111.10 g/mol
Density: 1.550 g/cm3

Highest Molar Mass:
Highest molar mass is 151.13 g/mol at index 4 in LtoRHelix: Guanine
Total Density:
Total Density of all nucleic acids: 75.126
--------------------------------------------------------------------

Process finished with exit code 0
 */