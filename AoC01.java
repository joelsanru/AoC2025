public class SafeDial {

    public static void main(String[] args) {
        
        int dial = 50;
        int countZero = 0;

        
        String[] rotations = {
            
        };

        for (String rotation : rotations) {
            char direction = rotation.charAt(0);
            int distance = Integer.parseInt(rotation.substring(1));

            if (direction == 'R') {
                dial = (dial + distance) % 100; 
            } else if (direction == 'L') {
                dial = (dial - distance) % 100; 
                if (dial < 0) dial += 100;       
            }

            if (dial == 0) {
                countZero++;
            }
        }

        System.out.println("Dial counter: " + countZero);
    }
}
