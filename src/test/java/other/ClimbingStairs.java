package other;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ClimbingStairs {
    public int Stairs(int step){
    int oneStepAgo = 1;
    int twoStepAgo = 1;

    for (int i = 2; i <= step ; i++) {
        int temp = oneStepAgo + twoStepAgo;
        twoStepAgo = oneStepAgo;
        oneStepAgo = temp;
     }
     System.out.println(oneStepAgo);
     return oneStepAgo;
    }

@Test 
@DisplayName ("Подъем по лестнице Climbing Stairs")
public void testClimbingStairs(){
    assertEquals(5, Stairs(4));
}
}


