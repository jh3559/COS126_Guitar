public class GuitarHero {

    // My guitar hero.
    public static void main(String[] args) {

        // setting up the keyboard and basic constants
        Keyboard keyboard = new Keyboard();
        double CONCERT_A = 440.0;
        String keyboardString = "q2we4r5ty7u8i9op-[=zxdcfvgbnjmk,.;/' ";
        int n = keyboardString.length();
        GuitarString[] guitar = new GuitarString[n];
        for (int i = 0; i < n; i++) {
            guitar[i] = new GuitarString(CONCERT_A * Math.pow(2, (i - 24) / 12.0));
        }


        while (true) {

            // check if the user has played a key; if so, process it
            if (keyboard.hasNextKeyPlayed()) {

                // the key the user played
                char key = keyboard.nextKeyPlayed();
                int index = keyboardString.indexOf(key);

                // pluck the corresponding string, do nothing if an irrelevant key
                // is played
                if (index >= 0) guitar[index].pluck();
            }

            // compute the superposition of the samples
            double sample = 0.0;
            for (int i = 0; i < n; i++) {
                sample += guitar[i].sample();
            }

            // play the sample on standard audio
            StdAudio.play(sample);

            // advance the simulation of each guitar string by one step
            for (int i = 0; i < n; i++) {
                guitar[i].tic();
            }
        }
    }
}
