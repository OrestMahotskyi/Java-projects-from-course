public class CharacterFinder {
    public int findIndexOf(String str, char characterToFind) {
        if (str == null) {
            return -1;
        }
        int index = -1;
        for(int i =0; i < str.length(); i++) {
            if(str.charAt(i) == characterToFind) {
                index = i;
                break;
            }
        }
        return index;
    }
    public int findLastIndexOf(String str, char characterToFind) {
        if(str == null) {
            return -1;
        }
        int lastIndex = -1;
        for(int i = str.length() - 1;i>= 0; i-- ) {
            if(str.charAt(i) == characterToFind) {
                lastIndex = i;
                return lastIndex;
            }
        }
        return lastIndex;
    }

    public static void main(String[] args) {
        CharacterFinder characterFinder = new CharacterFinder();
        int index = characterFinder.findIndexOf("orest", 'e');
        System.out.println(index);

        int lastIndex = characterFinder.findLastIndexOf("orest", 'o');
        System.out.println(lastIndex);
    }
}
