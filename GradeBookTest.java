package application;
import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**The class GradeBookTest performs JUnit testing on each of the public methods used in the GradeBook class,
 * which involves checking for correct set up, score sizes, sums, minimum values, and final scores.
 * @author Lokesh Sai Dasari
 * @version 1.0.0
 */
public class GradeBookTest {

    private GradeBook g1;
    private GradeBook g2;
    private GradeBook gEmpty;

    @Before
    /**
     * setUp initializes the GradeBook objects to be used in the program 
     * @throws Exception
     */
    public void setUp() throws Exception {
        
        g1 = new GradeBook(5);
        g1.addScore(30);
        g1.addScore(65);

        // One-score book to test single-element behavior
        g2 = new GradeBook(5);
        g2.addScore(87.5);

        // Empty book to test edge cases
        gEmpty = new GradeBook(5);
    }

    @After
    /**
     * tearDown performs clean up operations by resetting resource allocation to prevent memory leaks
     * @throws Exception
     */
    public void tearDown() throws Exception {
        g1 = g2 = gEmpty = null;
    }

    @Test
    /**addScoreTest checks if the the number of scores in an array is correct
     */
    public void addScoreTest() {
        // Matches the example assertion
        assertTrue(g1.toString().equals("30.0 65.0 "));
        
        // Checks if the scoresSize is correct
        assertEquals("Expected 2 scores entered for g1", 2, g1.getScoreSize());
        assertEquals("Expected 1 score entered for g2", 1, g2.getScoreSize());
        assertEquals("Expected -1 for empty GradeBook", -1, gEmpty.getScoreSize());
        
        // Also verify add returns false when full
        GradeBook g = new GradeBook(2);
        assertTrue(g.addScore(10));
        assertTrue(g.addScore(20));
        assertFalse("Should be full now", g.addScore(30));
    }

    @Test
    /**testSum checks if the sum of all the scores in an array is correct with an error range of .0001
     */
    public void testSum() {
        // Multiple-score sum
        assertEquals(95.0, g1.sum(), 0.0001);
        // Single-score sum
        assertEquals(87.5, g2.sum(), 0.0001);
        // Empty sum
        assertEquals(0.0, gEmpty.sum(), 0.0001);
    }

    @Test
    /**testMinimum checks if the minimum score in an array is correct with an error range of .0001
     */
    public void testMinimum() {
        // Matches the example assertion
        assertEquals(30.0, g1.minimum(), 0.001);
        // Single-score minimum should be that score
        assertEquals(87.5, g2.minimum(), 0.0001);
        // Empty gradebook minimum should be 0 per spec
        assertEquals(0.0, gEmpty.minimum(), 0.0001);
    }
    @Test
    /**testFinalScore checks if the final score from an array is correct with an error range of .0001
     * for a set of two scores, one score and an empty score. 
     */
    public void testFinalScore() {
        // Two scores: The lowest score is subtracred from the total score
        assertEquals(65.0, g1.finalScore(), 0.0001);

        // One score: finalScore must be equal to that score
        assertEquals(87.5, g2.finalScore(), 0.0001);

        // No scores: finalScore is assigned a value of 0
        assertEquals(0.0, gEmpty.finalScore(), 0.0001);

        // Adds scores to the object
        GradeBook g = new GradeBook(5);
        g.addScore(10);
        g.addScore(20);
        g.addScore(5);
        g.addScore(15);
        // The finalScore should be the total, 50, with the lowest score, 5, subtracted from it. 
        assertEquals(45.0, g.finalScore(), 0.0001);
    }
}
