import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.Optional;
import java.util.Queue;
import java.util.TreeMap;
import java.util.TreeSet;
;
public class Sample1 {
    public static void main(String[] args) {
        String[] words = {"apple", "banana", "apple", "kiwi", "cherry", "banana"};
        Map<String, Integer> hashMap = new HashMap<>();
        for (String word : words) {
            hashMap.put(word, hashMap.getOrDefault(word, 0) + 1);
        }
        List<String> moreThanOnceOccuringWords = new ArrayList<>();
        List<String> onceOccuringWords = new ArrayList<>();
        for (Entry<String, Integer> e : hashMap.entrySet()) {
            if (e.getValue() > 1) {
                moreThanOnceOccuringWords.add(e.getKey());
            } else if (e.getValue() == 1) {
                onceOccuringWords.add(e.getKey());
            }
        }
        onceOccuringWords.sort(Comparator.naturalOrder());
        Map<String, Long> uniqueChars = new HashMap<>();
        for(String word : words) {
            int[] cntArr = new int[26];
            for(char c : word.toCharArray()) {
                cntArr[c - 'a']++;
            }
            uniqueChars.put(word, Arrays.stream(cntArr).filter(x -> x >= 1).count());
        }
        Optional<Long> mx = uniqueChars.values().stream().max(Comparator.naturalOrder());
        List<String> wordsWithMaxUniqueChars = new ArrayList<>();
        if (mx.isPresent()){
            for (Map.Entry<String, Long> e : uniqueChars.entrySet()) {
                if (e.getValue() == mx.get()) {
                    wordsWithMaxUniqueChars.add(e.getKey());
                }
            }
        }
        for (String word : wordsWithMaxUniqueChars) System.out.print(word + " ");
        System.out.println();
        System.out.println(uniqueChars);


        // TreeSet<Integer> s1 = new TreeSet<>(Arrays.stream(new int[] {1,2,3}).boxed().collect(Collectors.toSet()));
        // int ceil = s1.higher(3);
        // System.out.println(ceil);

        String s = "racecar";
        StringBuilder s_builder = new StringBuilder(s);
        StringBuilder t_builder = new StringBuilder(s).reverse();
        System.out.println(s_builder.equals(t_builder) ? "YES" : "NO");

        ArrayList<Integer> a1 = new ArrayList<>(Arrays.asList(1,2,3));

        System.out.println(a1.get(0));
        a1.set(1, 2);
        Queue<Integer>queue;
    }
}