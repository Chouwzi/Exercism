class IsogramChecker {

    boolean isIsogram(String phrase) {
        if (phrase.isEmpty()) {
            return true;
        }
        String lowerCasePhrase = phrase.toLowerCase();
        for (int i = 0; i < lowerCasePhrase.length(); i++) {
            char currentChar = lowerCasePhrase.charAt(i);
            if (currentChar == '-' || currentChar == ' ') { 
                continue; 
            };
            String tmpChar = String.valueOf(currentChar);
            String tmpString = lowerCasePhrase.replaceFirst(tmpChar, "");
            if (tmpString.contains(tmpChar)) {
                return false;
            }
        }
        return true;
    }

}
