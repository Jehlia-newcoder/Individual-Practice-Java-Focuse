

//Put the validation in the LetterChecker class, NOT in the exception classes. 
//Exception classes should only handle exception-related behavior (constructors, custom methods).
//Exception classes should be dumb - they just carry error information.

// throws vs throw vs try-catch
// throws: Declares that a method might throw this exception. It's like a warning label.
// throw: Actually creates and throws the exception object.
// try-catch: Handles the exception when it occurs.

// Key Principles
// Separation of Concerns:
// Validation logic goes in validator classes (LetterChecker)
// Exception definition goes in exception classes
// Exception handling goes in try-catch blocks
// Exception Hierarchy: Only create separate exception classes if you need to handle them differently:
// try {
//     LetterChecker.checkLetter(letter);
// } catch (LetterJException e) {
//     // Handle J errors specifically
//     System.out.println("Jedi mind trick failed because of J");
// } catch (LetterNException e) {
//     // Handle N errors specifically  
//     System.out.println("Naboo protocol violated because of N");
// }
// Keep it Simple: Start with one general exception class. 
// Only create specific exceptions when you actually need different handling logic.

// Exception class
class InvalidLetterException extends Exception {
    public InvalidLetterException(String message) {
        super(message);
    }
}

// Validation class (where the logic goes)
class LetterChecker {
    public static void checkLetter(char letter) throws InvalidLetterException {
        // Validation logic here
        if (letter == 'J' || letter == 'j') {
            throw new InvalidLetterException("⚡ Letter J is forbidden! (Jedi don't like J's)");
        }
        if (letter == 'N' || letter == 'n') {
            throw new InvalidLetterException("🌌 Letter N is prohibited! (No Nightsisters allowed)");
        }
    }
}

// Main class
public class StarWarsLetterValidator {
    public static void main(String[] args) {
        char testLetter = 'J';
        
        try {
            LetterChecker.checkLetter(testLetter);
            System.out.println("✅ Letter " + testLetter + " is acceptable!");
        } catch (InvalidLetterException e) {
            System.out.println("❌ Error: " + e.getMessage());
            e.printStackTrace(); // Shows full error details
        }
        
        System.out.println("The force is with this program! 🪐");
    }
}

