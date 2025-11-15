import java.util.*;
import java.io.*;
import java.util.concurrent.*;


class SearchThreads extends Thread {

	private final String keyword;
	private final String filename;
	private int lineCount = 0;

	public SearchThreads(String keyword, String filename) {
		this.keyword = keyword;
		this.filename = filename;
	}
	
	public void run() {
		lineCount = threads.searchForKeyword(keyword, filename);
		System.out.println("Found " + lineCount + " line that contain " + keyword);
	}

	public int getLineCount() {
		return lineCount;
	}
}

public class threads {

	public static void main(String[] args) {
		if (args.length < 2) {
			System.out.println("Error");
			return;
		}
	

		String mode = args[0].toLowerCase();
		String filename = "bible.txt";

		String[] keywords = new String[args.length - 1];
		for (int i = 1; i < args.length; i++) {
			keywords[i - 1] = args[i];
		}

		long startTime = System.nanoTime();

		if(mode.equals("s")) {
			System.out.println("----- Single Thread -----");
			for(int i = 0; i < keywords.length; i++) {
				String key = keywords[i];
				int count = searchForKeyword(key,filename);
				System.out.println("Found " + count + " lines that contain " + key);
			}

		
		} else if (mode.equals("m")) {
		
			System.out.println("----- Multi Threads -----");

			SearchThreads[] searchThreads = new SearchThreads[keywords.length];
			for (int i = 0; i < keywords.length; i++) {
				searchThreads[i] = new SearchThreads(keywords[i], filename);
				searchThreads[i].start();
			}
			for (int i = 0; i < searchThreads.length; i++) {
				try{ 
					searchThreads[i].join();
				} catch (InterruptedException e) {
					System.out.println("Interrupted multi thread");
				}
			}

		} else {
			System.out.println("Invalid mode");
			return;
		}

		long endTime = System.nanoTime();
		System.out.printf("Execution Time %.3f seconds: " , ((endTime - startTime) / 1e9));

		
	}

	public static int searchForKeyword(String keyword, String filename) { 
		int count = 0;
		
		try {		
			BufferedReader reader = new BufferedReader(new FileReader("bible.txt"));
			String line = reader.readLine();

			while ((line != null)) {
				if (line.toLowerCase().contains(keyword.toLowerCase())) {
					count++;
				}
				line = reader.readLine();
			}

			reader.close();

		} catch (IOException e){
			System.out.println("IO Error");
		}
		return count;
	}		
		
}
        		

		
