package AOC;

public class day8 {
    public String getPassword(String seed, int passwordStart, int passwordLong) {
        String combinaisons = seed;
        int i = 0;
        while (combinaisons.length() < passwordStart + passwordLong) {
            combinaisons = addValue(i, combinaisons);
            i++;
        }

        return combinaisons.substring(passwordStart-1, passwordStart + passwordLong-1);
    }

    public String addValue(int index, String chaine) {
        String valueToAdd = chaine.substring(index, (index * 2) + 1);
        String reverseValue = new StringBuilder(valueToAdd).reverse().toString();

        return chaine + reverseValue;
    }
}
