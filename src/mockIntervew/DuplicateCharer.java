package mockIntervew;

public class DuplicateCharer {
    public static void main(String[] args) {
    	
        String str = "Aishwarya".toLowerCase();
        boolean[] alreadyPrinted = new boolean[256];

                for (int i = 0; i < str.length(); i++) {
                    char current = str.charAt(i);

                    for (int j = i + 1; j < str.length(); j++) {
                        if (current == str.charAt(j) && !alreadyPrinted[current]) {
                            System.out.println("Duplicate character: " + current);
                            alreadyPrinted[current] = true;
                        }
                    }
                }
            }
        }