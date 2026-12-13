package solid;

public class SolidText extends Solid {

    // reálná velikost písma je: výška=4*SIZE, šířka=2*SIZE
    private static final double SIZE = 0.1;
    private static final double SPACING = 0.05;
    private int lastIndex = 0;
    private int charCount = 0;
    private int currentLine = 0;

    public SolidText(String text) {
        text = text.toUpperCase();
        for (int i = 0; i < text.length(); i++) {
            // překlad z textu na znaky
            char c = text.charAt(i);
            switch (c){
                case 'A': addA(); break;
                case 'B': addB(); break;
                case 'C': addC(); break;
                case 'D': addD(); break;
                case 'E': addE(); break;
                case 'F': addF(); break;
                case 'G': addG(); break;
                case 'H': addH(); break;
                case 'I': addI(); break;
                case 'J': addJ(); break;
                case 'K': addK(); break;
                case 'L': addL(); break;
                case 'M': addM(); break;
                case 'N': addN(); break;
                case 'O': addO(); break;
                case 'P': addP(); break;
                case 'Q': addQ(); break;
                case 'R': addR(); break;
                case 'S': addS(); break;
                case 'T': addT(); break;
                case 'U': addU(); break;
                case 'V': addV(); break;
                case 'W': addW(); break;
                case 'X': addX(); break;
                case 'Y': addY(); break;
                case 'Z': addZ(); break;
                case '0': add0(); break;
                case '1': add1(); break;
                case '2': add2(); break;
                case '3': add3(); break;
                case '4': add4(); break;
                case '5': add5(); break;
                case '6': add6(); break;
                case '7': add7(); break;
                case '8': add8(); break;
                case '9': add9(); break;
                case ' ': break;
                case '\n':
                    currentLine++;
                    charCount = 0;
                    lastIndex = vb.size();
                    continue;
                default: addError();break;
            }
            charCount++;
            lastIndex = vb.size();
        }
    }

    // Metody na generování jednotlivých znaků
    private void addError(){
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(true);
        addPoint(0,0);
        addIndex(4,0);
        addIndex(4,1);
        addIndex(4,2);
        addIndex(4,3);
    }
    private void addA(){
        addPoint(0,SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        addPoint(-SIZE/2,0);
        addPoint(+SIZE/2,0);
        addIndex(0,3);
        addIndex(3,1);
        addIndex(3,4);
        addIndex(0,4);
        addIndex(4,2);
    }
    private void addB(){
        addPoint(-SIZE, 0);
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,+SIZE/2);
        addPoint(+SIZE,-SIZE/2);
        addPoint(0,0);
        addPoint(0,+SIZE);
        addPoint(0,-SIZE);
        addIndex(1,0);
        addIndex(1,6);
        addIndex(6,3);
        addIndex(0,2);
        addIndex(3,5);
        addIndex(0,5);
        addIndex(5,4);
        addIndex(4,7);
        addIndex(2,7);
    }
    private void addC(){
        addPoint(+SIZE,+SIZE/2);
        addPoint(+SIZE,+SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        addPoint(+SIZE,-SIZE/2);
        loopIndex(false);
    }
    private void addD(){
        addPoint(-SIZE,+SIZE);
        addPoint(0,+SIZE);
        addPoint(+SIZE,+SIZE/2);
        addPoint(+SIZE,-SIZE/2);
        addPoint(0,-SIZE);
        addPoint(-SIZE,-SIZE);
        loopIndex(true);
    }
    private void addE() {
        addPoint(+SIZE,+SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(false);
        addPoint(SIZE,0);
        addIndex(2,5);
    }
    private void addF() {
        addPoint(+SIZE,+SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(-SIZE,-SIZE);
        loopIndex(false);
        addPoint(SIZE,0);
        addIndex(2,4);
    }
    private void addG(){
        addPoint(+SIZE,+SIZE/2);
        addPoint(+SIZE,+SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        addPoint(+SIZE,0);
        addPoint(0,0);
        loopIndex(false);
    }
    private void addH() {
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,0);
        addPoint(+SIZE,-SIZE);
        addIndex(0,1);
        addIndex(1,2);
        addIndex(3,4);
        addIndex(4,5);
        addIndex(1,4);
    }
    private void addI() {
        addPoint(-SIZE,+SIZE);
        addPoint(0,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        addPoint(0,-SIZE);
        addPoint(-SIZE,-SIZE);
        addIndex(0,1);
        addIndex(1,2);
        addIndex(3,4);
        addIndex(4,5);
        addIndex(1,4);
    }
    private void addJ() {
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,-SIZE/2);
        loopIndex(false);
    }
    private void addK() {
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(-SIZE,-SIZE);
        loopIndex(false);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        addIndex(1,3);
        addIndex(1,4);
    }
    private void addL() {
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(false);
    }
    private void addM() {
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(0,0);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(false);
    }
    private void addN() {
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        addPoint(+SIZE,+SIZE);
        loopIndex(false);
    }
    private void addO() {
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(true);
    }
    private void addP(){
        addPoint(-SIZE,0);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,0);
        loopIndex(true);
        addPoint(-SIZE,-SIZE);
        addIndex(0,4);
    }
    private void addQ() {
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(true);
        addPoint(0,0);
        addPoint(SIZE+0.05,-SIZE-0.025);
        addIndex(4,5);
    }
    private void addR(){
        addPoint(-SIZE,0);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,0);
        loopIndex(true);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        addIndex(0,4);
        addIndex(0,5);
    }
    private void addS() {
        addPoint(+SIZE,+SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(+SIZE,0);
        addPoint(+SIZE,-SIZE);
        addPoint(-SIZE,-SIZE);
        loopIndex(false);
    }
    private void addT() {
        addPoint(-SIZE,+SIZE);
        addPoint(0,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(0,-SIZE);
        addIndex(0,1);
        addIndex(1,2);
        addIndex(1,3);
    }
    private void addU() {
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        addPoint(+SIZE,+SIZE);
        loopIndex(false);
    }
    private void addV() {
        addPoint(-SIZE,+SIZE);
        addPoint(0,-SIZE);
        addPoint(+SIZE,+SIZE);
        loopIndex(false);
    }
    private void addW() {
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE/2,-SIZE);
        addPoint(0,+SIZE);
        addPoint(+SIZE/2,-SIZE);
        addPoint(+SIZE,+SIZE);
        loopIndex(false);
    }
    private void addX() {
        addPoint(0,0);
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        addIndex(0,1);
        addIndex(0,2);
        addIndex(0,3);
        addIndex(0,4);
    }
    private void addY() {
        addPoint(0,0);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(0,-SIZE);
        addIndex(0,1);
        addIndex(0,2);
        addIndex(0,3);
    }
    private void addZ() {
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(false);
    }

    private void add0() {
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(true);
        addIndex(1,3);
    }
    private void add1() {
        addPoint(-SIZE,+SIZE);
        addPoint(0,+SIZE);
        addPoint(+SIZE,-SIZE);
        addPoint(0,-SIZE);
        addPoint(-SIZE,-SIZE);
        addIndex(0,1);
        addIndex(2,3);
        addIndex(3,4);
        addIndex(1,3);
    }
    private void add2() {
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE/3);
        addPoint(-SIZE,-SIZE/3);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(false);
    }
    private void add3() {
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,0);
        addPoint(+SIZE,-SIZE);
        addPoint(-SIZE,-SIZE);
        loopIndex(false);
        addPoint(-SIZE,0);
        addIndex(2,5);
    }
    private void add4() {
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(+SIZE,0);
        addPoint(+SIZE,-SIZE);
        loopIndex(false);
        addPoint(+SIZE,+SIZE/2);
        addIndex(3,4);
    }
    private void add5() {
        addPoint(+SIZE,+SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(+SIZE,0);
        addPoint(+SIZE,-SIZE);
        addPoint(-SIZE,-SIZE);
        addPoint(-SIZE,-SIZE/2);
        loopIndex(false);
    }
    private void add6() {
        addPoint(+SIZE,+SIZE);
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(+SIZE,0);
        addPoint(+SIZE,-SIZE);
        addPoint(-SIZE,-SIZE);
        loopIndex(false);
        addIndex(2,5);
    }
    private void add7() {
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,-SIZE);
        loopIndex(false);
    }
    private void add8() {
        addPoint(-SIZE,+SIZE);
        addPoint(-SIZE,0);
        addPoint(-SIZE,-SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,0);
        addPoint(+SIZE,-SIZE);
        addIndex(0,1);
        addIndex(1,2);
        addIndex(3,4);
        addIndex(4,5);
        addIndex(1,4);
        addIndex(0,3);
        addIndex(2,5);
    }
    private void add9() {
        addPoint(-SIZE,0);
        addPoint(-SIZE,+SIZE);
        addPoint(+SIZE,+SIZE);
        addPoint(+SIZE,0);
        loopIndex(true);
        addPoint(+SIZE,-SIZE);
        addIndex(3,4);
    }

    // metoda na propojení posledních přidaných bodů jedním tahem
    private void loopIndex(boolean loop)
    {
        int count = vb.size() - lastIndex;
        for (int i = 0; i < count - 1; i++) {
            addIndex(i,i+1);
        }
        if (loop)
            addIndex(0, count-1);
    }

    // přidání do index bufferu relativní k počtu přidaných záznamů
    @Override
    protected void addIndex(int i1, int i2) {
        super.addIndex(i1 + lastIndex, i2 + lastIndex);
    }

    // přidání bodu a přepočítání souřadnic pro získání pozice nového písmena
    protected void addPoint(double x, double z) {
        x = x + (charCount * SIZE * 2) + (SPACING * charCount) + SIZE;
        double lineZ = (SIZE*4) * currentLine + (SPACING * currentLine * 2);
        super.addPoint(x, 0, z*2 - lineZ);
    }
}
