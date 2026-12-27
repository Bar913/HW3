package il.ac.tau.cs.software1.collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, List<String>> helper = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character ch : map.keySet()) {
				if (!(helper.containsKey(ch))) {
					helper.put(ch, new ArrayList<>());
				}
				Set<String> set = map.get(ch);
				for (String st : set) {
					helper.get(ch).add(st);
				}
			}
		}
		Map<Character, Integer> res = new HashMap<>();
		for (Character ch : helper.keySet()) {
			List<String> strings = helper.get(ch);
			int max = 0;
			for (String str : strings){
				int counter = 0;
				for (String temp : strings){
					if (str.equals(temp)){
						counter++;
					}
				}
				if (counter > max){
					max = counter;
				}
			}
			res.put(ch, max);
		}
		return res;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> temp = new ArrayList<>(lst);
    	Collections.sort(temp, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				if (Math.cos(b % p) > Math.cos(a % p)){
					return -1;
				}
				else if (Math.cos(b % p) < Math.cos(a % p)){
					return 1;
				}
				else{
					return 0;
				}
			}
		});
		return temp;	
	}
}
