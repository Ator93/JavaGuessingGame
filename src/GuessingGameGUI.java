import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GuessingGameGUI extends JFrame {
    private JTextField txtGuess;
    private JLabel lblOutput;
    private JButton btnGuess;
    private JButton btnPlayAgain;
    private int computerNumber;

    // Method to check the user's guess
    public void checkGuess() {
        try {
            String guessText = txtGuess.getText();
            int userGuess = Integer.parseInt(guessText);
            String message = "";

            if (userGuess < computerNumber)
                message = userGuess + " is too low. Try again!";
            else if (userGuess > computerNumber)
                message = userGuess + " is too high. Try again!";
            else {
                message = userGuess + " is correct! You win!";
                btnGuess.setEnabled(false); // Disable the guess button
                btnPlayAgain.setVisible(true); // Show "Play Again" button
            }

            lblOutput.setText(message); // Display result
        } catch (NumberFormatException e) {
            lblOutput.setText("Invalid input! Please enter a number.");
        }

        txtGuess.setText(""); // Clear input field
    }

    // Method to start a new game
    public void newGame() {
        computerNumber = (int) (Math.random() * 100 + 1);
        lblOutput.setText("Enter a number between 1 and 100:");
        txtGuess.setText("");
        btnGuess.setEnabled(true); // Enable the guess button
        btnPlayAgain.setVisible(false); // Hide "Play Again" button
    }

    // Constructor to set up the window
    public GuessingGameGUI() {
        setTitle("Guessing Game");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Create the input field
        txtGuess = new JTextField();
        txtGuess.setBounds(150, 50, 100, 30);
        add(txtGuess);

        // Add KeyListener to allow Enter key press
        txtGuess.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    checkGuess(); // Call checkGuess() when Enter is pressed
                }
            }
        });

        // Create the "Guess" button
        btnGuess = new JButton("Guess!");
        btnGuess.setBounds(150, 100, 100, 30);
        add(btnGuess);

        // Create the output label
        lblOutput = new JLabel("Enter a number between 1 and 100:", SwingConstants.CENTER);
        lblOutput.setBounds(50, 150, 300, 30);
        add(lblOutput);

        // Add action listener for "Guess" button
        btnGuess.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkGuess();
            }
        });

        // Create the "Play Again" button
        btnPlayAgain = new JButton("Play Again");
        btnPlayAgain.setBounds(150, 200, 100, 30);
        btnPlayAgain.setVisible(false); // Initially hidden
        add(btnPlayAgain);

        // Add action listener for "Play Again" button
        btnPlayAgain.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                newGame(); // Restart the game
            }
        });

        // Start the first game
        newGame();

        setVisible(true); // Show the window
    }

    // Main method to run the program
    public static void main(String[] args) {
        new GuessingGameGUI();
    }
}
