/*
Design - DNA Class

Variables:
- NucleicAcid[] LtoRHelix (stores NucleicAcid objects for left-to-right helix strand)
- NucleicAcid[] RtoLHelix (stores NucleicAcid objects for right-to-left helix strand)
- String strand (the original DNA sequence string, not used in current logic but can be kept for reference)

Constructors:
- DNA(): Initializes both helix arrays to null.
- DNA(String strand): Initializes both helix arrays to the length of the input strand, and populates them by calling LtoRHelixpopulate(strand) and RtoLHelixpopulate().

Instance Methods:
- void LtoRHelixpopulate(String strand): Populates the LtoRHelix array with NucleicAcid objects according to each character in the input strand ('A', 'T', 'C', 'G'), or null otherwise
                                         and RtoLHelix array with complementary NucleicAcid objects
- void print(): Iterates through both the arrays and prints properties of each NucleicAcid using print() method, with strand and index information.
- void highestMolarMass(): Finds and prints the NucleicAcid object with the highest molar mass from both helix arrays, showing its index, strand type, name, and molar mass.
- void totalDensity(): Sums and prints the total density of all NucleicAcid objects in both helix arrays.
*/
public class DNA {
    private NucleicAcid [] LtoRHelix;
    private NucleicAcid [] RtoLHelix;
    String strand;

    public DNA(){
        LtoRHelix = null;
        RtoLHelix = null;
    }
    public DNA(String strand){
        LtoRHelix = new NucleicAcid[strand.length()];
        RtoLHelix = new NucleicAcid[strand.length()];
        LtoRHelixpopulate(strand);
    }

    public void LtoRHelixpopulate(String strand){
        for(int i = 0; i < strand.length(); i++){
            switch(strand.charAt(i)){
                case 'A':
                    LtoRHelix[i] = new NucleicAcid("Adenine", "C5H5N5",135.13f ,1.6f);
                    RtoLHelix[i] = new NucleicAcid("Thymine", "C5H6N2O2",126.115f ,1.223f);
                    break;
                case 'T':
                    LtoRHelix[i] = new NucleicAcid("Thymine", "C5H6N2O2",126.115f ,1.223f);
                    RtoLHelix[i] = new NucleicAcid("Adenine", "C5H5N5",135.13f ,1.6f);
                    break;
                case 'C':
                    LtoRHelix[i] = new NucleicAcid("Cytosine", "C4H5N3O", 111.10f,1.550f);
                    RtoLHelix[i] = new NucleicAcid("Guanine", "C5H5N5O",151.13f ,2.200f);
                    break;
                case 'G':
                    LtoRHelix[i] = new NucleicAcid("Guanine", "C5H5N5O",151.13f ,2.200f);
                    RtoLHelix[i] = new NucleicAcid("Cytosine", "C4H5N3O", 111.10f,1.550f);
                    break;
                default:
                    LtoRHelix[i] = null;
                    RtoLHelix[i] = null;
            }
        }
    }

    public void print(){
        for(int i = 0; i < LtoRHelix.length; i++){
            if(LtoRHelix[i] != null){
                System.out.printf("LtoRHelix: %d\n", i + 1);
                LtoRHelix[i].print();
            }
            System.out.println();
        }
        for(int i = 0; i < RtoLHelix.length; i++){
            if(RtoLHelix[i] != null){
                System.out.printf("RtoLHelix: %d\n", i + 1);
                RtoLHelix[i].print();
            }
            System.out.println();
        }
    }

    public void highestMolarMass(){
        float max = 0;
        int index = -1;
        String strand = "";
        String arr = "";
        for(int i = 0; i < LtoRHelix.length; i++){
            if(LtoRHelix[i] != null && LtoRHelix[i].getMolarMass() > max){
                max = LtoRHelix[i].getMolarMass();
                index = i;
                strand = LtoRHelix[i].getName();
                arr = "LtoRHelix";
            }
        }
        for(int i = 0; i < RtoLHelix.length; i++){
            if(RtoLHelix[i] != null && RtoLHelix[i].getMolarMass() > max){
                max = RtoLHelix[i].getMolarMass();
                index = i;
                strand = RtoLHelix[i].getName();
                arr = "RtoLHelix";
            }
        }
        if(index != -1){
            System.out.printf("Highest molar mass is %.2f g/mol at index %d in %s: %s\n", max, index + 1, arr, strand);
        }
        else{
            System.out.print("No nucleic acids found");
        }
    }

    public void totalDensity(){
        float total = 0;
        for(int i = 0; i < LtoRHelix.length; i++){
            if(LtoRHelix[i] != null){
                total += LtoRHelix[i].getDensity();
            }
        }
        for(int i = 0; i < RtoLHelix.length; i++){
            if(RtoLHelix[i] != null){
                total += RtoLHelix[i].getDensity();
            }
        }
        System.out.printf("Total Density of all nucleic acids: %.3f\n", total);
    }
}