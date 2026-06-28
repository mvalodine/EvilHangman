package hangman;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class EvilHangman implements EvilHangmanGame {
	private Set<String> wordDictionary = new HashSet<>();
//	private Set<Character> guesses = new TreeSet<Character>();
	private String defaultKey;
	private Map<String, Set<String>> pMap = new HashMap<>();
	
	
//	public Set<Character> getGuesses(){
//		return guesses;
//	}
	
	public String getDefaultKey(){
		return defaultKey;
	}
	
	
	@Override
	public void startGame(File dictionary, int wordLength) {
		// TODO Auto-generated method stub
		try {
			fillDictionary(dictionary, wordLength);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		StringBuilder defaultKeyBuilder = new StringBuilder();
		
		for (int i = 0; i < wordLength ; i++){
			defaultKeyBuilder.append('_');
		}
		
		defaultKey = defaultKeyBuilder.toString();
	}
	
	private void fillDictionary(File dictionary, int wordlength) throws FileNotFoundException{
		
		Scanner scnr = new Scanner(dictionary);
		String word;
		while (scnr.hasNext()){
			word = scnr.next();
			if (word.length() == wordlength){
				wordDictionary.add(word.toLowerCase());
			}
		}
		scnr.close();
	}
	

	@Override
	public Set<String> makeGuess(char guess) throws GuessAlreadyMadeException {
		// TODO Auto-generated method stub
//		if (guesses.contains(guess)){
//			throw new GuessAlreadyMadeException();
//		}
		pMap =  new HashMap<>();
		
		for(String word : wordDictionary){
			String key = makeKey(word, guess);

			if (!pMap.containsKey(key)){
				pMap.put(key, new HashSet<String>());
			}
			pMap.get(key).add(word);
		}
			
		return chooseSet();
	}	
	
	public String makeKey(String word, char guess){
		StringBuilder key = new StringBuilder();
		for(int i = 0; i < word.length(); i++){
			if(word.charAt(i) == guess){
				key.append(word.charAt(i));
			}
			else{
				key.append('_');
			}
		}
		return key.toString();
	}
	
	private Set<String> chooseSet(){
		
		
		Map<String, Set<String>> tempMap = new HashMap<>();
		
		//look for biggest set
		int max = 0;
		for(String key : pMap.keySet()){
			if (pMap.get(key).size() > max){
				max = pMap.get(key).size();
			}
		}
		
		for(String key : pMap.keySet()){
			if (pMap.get(key).size() == max){
				tempMap.put(key, pMap.get(key));
			}
		}
		
		pMap = new HashMap<>(tempMap);
		tempMap = new HashMap<>();
		
		if (pMap.size() == 1){
//			System.out.println("Biggest: " + pMap.toString());
			wordDictionary = pMap.get(pMap.keySet().iterator().next());
			return wordDictionary;
		}
		
		//look for no letters
		for(String key : pMap.keySet()){
			if (key.equals(defaultKey)){
//				System.out.println("No Letters: " + pMap.toString());
				wordDictionary = pMap.get(key);
				return wordDictionary;
			}
		}
		
//		System.out.println("After No Letters: " + pMap.toString());
		
		//look for least number of occurrences
		int min = findLetterNum(pMap.keySet().iterator().next());
		for(String key : pMap.keySet()){
			int number = findLetterNum(key);
			if (number < min){
				min = number;
			}
		}
		
		System.out.println("Min: " + min);
		
		for(String key : pMap.keySet()){
			if (findLetterNum(key) == min){
				tempMap.put(key, pMap.get(key));
			}
		}
		
		pMap = new HashMap<>(tempMap);
		tempMap = new HashMap<>();
		
		if (pMap.size() == 1){
//			System.out.println("Least Number of Letters: " + pMap.toString());
			wordDictionary = pMap.get(pMap.keySet().iterator().next());
			return wordDictionary;
		}
		
		//loop to find right most letters
		
		int position = defaultKey.length() - 1;
//		System.out.println("After Least Occurrences: " + pMap.toString() );
		while(pMap.size() > 1){
			for(String key : pMap.keySet()){
				if (key.charAt(position) != '_'){
					tempMap.put(key,pMap.get(key));
				}
			}
			
			if (tempMap.size() > 0){
				pMap = new HashMap<>(tempMap);
				tempMap = new HashMap<>();
			}
			position--;
		}
		
		Set<String> possibilities = pMap.keySet();
		Iterator<String> iter = possibilities.iterator();
		
		if(iter.hasNext())
		{
			wordDictionary = pMap.get(iter.next());
		}
		else
		{
			System.out.println("YOU SUCK!!!!!");
		}
		
//		wordDictionary = setsOfPossibilities.get(setsOfPossibilities.keySet().iterator().next());
		
		return wordDictionary;
	}
	
	public int findLetterNum(String key){
		int counter = 0;
		for (int i = 0; i < key.length(); i++){
			if (key.charAt(i) != '_'){
				counter++;
			}
		}
//		System.out.println("Counter: " + counter);
		return counter;
	}
}
