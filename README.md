# Keyword-Search
Single-Threaded vs Multi-Threaded

**Features**

- Seach for one or more keywords in a text file
- Compare
    - Single-threaded search
    - Multi-threaded search (i.e. each keyword searched on its own thread)
- Reports:
    - Number of lines containing each keyword
    - Totla execution time

**How To Compile & Run**

  1) Compile:
       - javac threads.java
  2) Run:
     1) Single-Threaded:
         - java threads s keyword1 keyword2 keyword3

     2) Multi-Threaded:
         - java threads m keyword1 keyword2 keyword3

**How it works**

1) Single-Threaded Mode (s)
     - Loops through each keyword
     - Calls searchForKeyword() sequentially

2) Multi-Threaded Mode (m)
     - Creates a searchThreads() object for each keyword
     - Starts all threads
     - Waits for them using join()

3) searchForKeyword()
     - Opens bible.txt
     - Reads line by line
     - Increments count whenever the keyword appears (case-insensitive)
  
**Notes & Limitations**

- File name is hardcoded as bible.txt even though a filename parameter exists.
- Multi-threaded searches re-open the file per thread (not shared).
- Prints "line that contain" (singular); should be plural.
- Does not handle missing file gracefully beyond a simple error message.
