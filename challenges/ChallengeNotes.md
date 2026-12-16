# Challenge Submission 

Tag your instructor so they receive an issue notification: @pawaitemadisoncollege


**Don't forget to include your screenshots in the screenshots/challenge diretory.**

### Reflecting on the work

1. Which challenge did you complete?
    I did multiple small projects/puzzles from CodingBat
2. What does your commit history look like for this challenge? Does it clearly show your process and progress?
    Yes, in the begining it is at least one per problem (for warm-ups), then increasingly frequent when formatting and when problems/challenges get harder, I break them down into stages.
2. What obstacles did you overcome? 
    Formatting and organization was a bit of a hurdle in the beginning since I needed to figure out how exactly I wanted to group and display all my work. For the small projects, I created one class and made each "problem" or challenge a method. I also made a separate display method that output a nice header for each problem, so I could more cleanly call those in the launcher.

    Knowing of or finding the correct methods (without ruining the challenge!) required searching docs carefully for certain terms, and carefully and specifically crafted searches or using engines like duckduckgo so AI wouldn't automatically answer the problem. (searching "String methods that return first instance of a character")

3. What did you learn by completing this challenge?
    This was a good exercise for many of the key skills of the course, but "in the wild". I especially found meaningful practicing the design doc and javadoc commenting type skills, even on a smaller scale. There is a lot to consider of whether something belongs to a class or method, how best to not repeat yourself; for comments, breaking down exactly which part of the directions are the key aspects of the method, params, returns, etc. while still adhereing to all the conventions. It was the first time coming at all this more loosely aimed, without demos, etc. So even though the logic in the methods is less layered than what I have been doing in some of our later units (not multiple classes etc.), it still stretched me in many areas. In class we have had a lot of nice firm boundaries that have widened with care, given relevant demos. These are a lot more open and that itself is a type of challenge, when given so many options or choices. 

### Reflecting on resources

#### 1. What external resources did you use for this challenge?
List anything that meaningfully helped you understand or complete your work.

Warm-ups easy - nothing for logic help, course materials for formatting
Warm-ups mid- coding bat resources for review/learning of new methods or operators (mod, various methods on object types)


Examples: Java documentation, course materials, Stack Overflow, websites, videos, AI tools, classmates, tutors, code completion in VS Code, etc.


#### 2. How did you use these resources?
Briefly describe what you were trying to figure out and how the resource helped.
Optional: Link to your AI conversation/history.

    Detailed in #1

#### 3. What is one thing you understand better now because of the resources you used?
Refreshed how to use mod %, not sure I've used that more than once or twice in a lab with java but used to use it with python a lot. 

using a bunch of fun string methods, becoming more familiar with playing around exploring, finding, using new methods, and then knowing what methods and capabilities their are.


### AI Use

| AI use | Guidance |
| --- | --- |
| ![No AI](../images/ai-category-2.png){width=100} | You may not use AI to write, revise, or document your reflection. Your responses must be entirely your own work.




# Challenges completed/Designs

## Warm-Up 1
Simple warmup problems to get started

### diff21()
[https://codingbat.com/prob/p116624]
Given an int n, return the absolute difference between n and 21, except return double the absolute difference if n is over 21.

diff21(19) → 2
diff21(10) → 11
diff21(21) → 0

### sumDouble()
[https://codingbat.com/prob/p154485]
Given two int values, return their sum. Unless the two values are the same, then return double their sum.

sumDouble(1, 2) → 3
sumDouble(3, 2) → 5
sumDouble(2, 2) → 8

## Warm-Up 2
Medium warmup string/array loops

### doubleX()
[https://codingbat.com/prob/p186759]
Given a string, return true if the first instance of "x" in the string is immediately followed by another "x"

doubleX("axxbb") → true
doubleX("axaxax") → false
doubleX("xxxxx") → true


#### design
-convert all input to lowercase, verify all characters public String toLowerCase(Locale locale)
-find first instance of x (get its index #, i)
-get value of character in [i + 1]
- return true if character in [i + 1].equals("x")/false if !.equals("x")


-find first instance of x (get its index #, i) --> **public int indexOf(int ch)** public = availability of method, int is return type, rest is relevant to method
    details: int char is the unicode int of a single character, but I pass a string letter: 'a', for example, and compiler makes it into char (unicode int for a char)

-get value of character in [i + 1] **public char charAt(int index)**
- return true if character in [i + 1].equals("x")/false if !.equals("x")
inputString = input
string.charAt(index)
other: Character.isLetter() to verify whether it is a letter:

## Warm-Up 
### frontTimes
[https://codingbat.com/prob/p101475]
Given a string and a non-negative int n, we'll say that the front of the string is the first 3 chars, or whatever is there if the string is less than length 3. Return n copies of the front;


frontTimes("Chocolate", 2) → "ChoCho"
frontTimes("Chocolate", 3) → "ChoChoCho"
frontTimes("Abc", 3) → "AbcAbcAbc"

#### design
input = parameter string
if n>= 3: return 3* the substring [input.substring(index(0),index(2))];
else if n > 0: return n * substring (index 0, index n-length);
if n <= 0: return you didn't give us anything to print :( try again.
