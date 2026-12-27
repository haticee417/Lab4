package Exercise2;

public class EquationReverser {
    // Sadece parametreyle çalıştığı için metodu nesne oluşturmadan çağırabiliriz.
    public static String reverseEquation(String equation) {
        TokenStack stack = new TokenStack();
        int i = 0;

        while (i < equation.length()) {
            char current = equation.charAt(i);
            if (Character.isDigit(current)) {
                // 123 gibi bir sayının basamaklarını ayırmadan tek parça alıyoruz.
                int start = i;
                while (i < equation.length() && Character.isDigit(equation.charAt(i))) {
                    i++;
                }
                stack.push(equation.substring(start, i));
            } else {
                // Geçerli ifadede sayı dışında kalan karakter işlem işaretidir.
                stack.push(String.valueOf(current));
                i++;
            }
        }

        // Son eklenen parça ilk çıktığı için sıralama tersine döner.
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }
}
