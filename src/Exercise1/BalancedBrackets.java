package Exercise1;

public class BalancedBrackets {
    public static boolean isBalanced(String s) {
        if (s == null) {
            return false;
        }
        BracketStack stack = new BracketStack();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (current == '(' || current == '[' || current == '{') {
                stack.push(current);
            } else if (current == ')' || current == ']' || current == '}') {
                // Her kapanış en son açılan parantezle eşleşmeli.
                if (stack.isEmpty()) {
                    return false;
                }
                char opening = stack.pop();
                if (!isMatchingPair(opening, current)) {
                    return false;
                }
            }
            // Parantez dışındaki karakterleri atlıyoruz.
        }
        // Yığında eleman kaldıysa bir açılış parantezi kapanmamıştır.
        return stack.isEmpty();
    }

    private static boolean isMatchingPair(char opening, char closing) {
        return (opening == '(' && closing == ')')
                || (opening == '[' && closing == ']')
                || (opening == '{' && closing == '}');
    }
}
