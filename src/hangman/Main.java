package hangman;

import hangman.EvilHangmanGame.GuessAlreadyMadeException;

import java.io.File;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main {

	public static void main(String[] args) throws GuessAlreadyMadeException {
		// TODO Auto-generated method stub
		File dictionary = new File(args[0]);
		int wordLength = Integer.parseInt(args[1]);
		int numOfGuesses = Integer.parseInt(args[2]);
		
		boolean win = false, lose = false;
		Set<String> wordDictionary = new HashSet<>();
		Set<Character> pastGuesses = new TreeSet<>();
		
		EvilHangman EH = new EvilHangman();
		EH.startGame(dictionary,  wordLength);
		
		String wordSoFar = EH.getDefaultKey();
		
		Scanner in = new Scanner(System.in);
		while (win == false && lose == false){
//			Scanner in = new Scanner(System.in);
			
			System.out.printf("\n\nYou have %d guesses left.", numOfGuesses);
			System.out.print("\nUsed Letters:");
			for(char c : pastGuesses){
				System.out.print(" " + c);
			}
			System.out.printf("\nWord: %s", wordSoFar);
			System.out.print("\nEnter Guess: ");
			
			String s = in.next().toLowerCase();
			char c = s.charAt(0);
//			in.close();
			
			if (Character.isAlphabetic(c) && s.length() == 1){
				if (pastGuesses.contains(c)){
					System.out.print("\nYou've already guessed that letter");
				}
				else{
					wordDictionary = EH.makeGuess(c);
					pastGuesses.add(c);
					String toAdd = EH.makeKey(wordDictionary.iterator().next(), c);
					wordSoFar = makeNewWord(wordSoFar, toAdd);
					
					int numberOfLetter = EH.findLetterNum(toAdd);
					if (EH.findLetterNum(wordSoFar) >= wordLength){
						win = true;
					}
					else if(numberOfLetter > 0){
						System.out.printf("\nYes, there is %d %c's", numberOfLetter, c);
					}
					else{
						System.out.printf("\nSorry, there are no %c's", c);
						numOfGuesses--;
					}
				}
			}
			else{
				System.out.print("\nInvalid input");
			}
			
			if(numOfGuesses < 1){
				lose = true;
			}
			
		}
		
		in.close();
		
		if (win == true){
			System.out.print("\nYou Win!");
			System.out.printf("\nThe word was: %s", wordSoFar);
		}
		else{
			System.out.print("\nYou Lose!");
			System.out.printf("\nThe word was: %s", wordDictionary.iterator().next());
		}
		
		
	}
	
	private static String makeNewWord(String oldWord, String toAdd){
		StringBuilder newWord = new StringBuilder();
		for(int i = 0; i < oldWord.length(); i++){
			if (toAdd.charAt(i) != '_'){
				newWord.append(toAdd.charAt(i));
			}
			else{
				newWord.append(oldWord.charAt(i));
			}
		}
		return newWord.toString();
		
	}
	
//	private static void rightWrongGuess(int number, char guess){
//		
//		if(number > 0){
//			System.out.printf("\nYes, there is %d %c", number, guess);
//		}
//		else{
//			System.out.printf("\nSorry, there are no %c's", guess);
//		}
//	}

}
