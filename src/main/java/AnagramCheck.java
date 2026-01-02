/*Definition = Two string are called the anagram, if they are the same frequency with
the same character, but the order of the character is difference.
 */

import java.util.HashMap;


public class AnagramCheck {
    public static void main(String[] args) {
        String a = "listen";
        String b = "silent";
        AnagramCheck obj = new AnagramCheck();
        boolean result = obj.anagramCheck(a, b);
        System.out.println(result);
    }

    public boolean anagramCheck(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < a.length(); i++) {
            char ch = a.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        for (int i = 0; i < b.length(); i++) {
            char ch = b.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) - 1);
                if (map.get(ch) == 0) {
                    map.remove(ch);
                }
            }
        }
        return map.isEmpty();
    }
}
