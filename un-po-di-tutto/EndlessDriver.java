import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class EndlessDriver extends JPanel implements ActionListener, KeyListener {
    // Dimensioni finestra
    static final int WIDTH = 800;
    static final int HEIGHT = 600;
    static final int CAR_WIDTH = 50;
    static final int CAR_HEIGHT = 90;
    static final int ROAD_WIDTH = 400;

    // Stato del gioco
    private int carX = WIDTH / 2;
    private int carY = HEIGHT - 150;
    private int speed = 5;
    private int score = 0;
    private int highScore = 0;
    private int distance = 0;
    private boolean gameOver = false;
    private boolean paused = false;
    private int roadOffset = 0;
    private int difficulty = 1;

    // Input
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;

    // Ostacoli (auto nemiche)
    private List<Rectangle> obstacles = new ArrayList<>();
    private Random random = new Random();
    private int spawnTimer = 0;
    private int spawnInterval = 60;

    // Decorazioni laterali
    private List<Rectangle> trees = new ArrayList<>();
    private List<Rectangle> buildings = new ArrayList<>();

    private Timer timer;

    public EndlessDriver() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(new Color(30, 30, 40));
        setFocusable(true);
        addKeyListener(this);

        // Genera decorazioni iniziali
        generateDecorations(0, HEIGHT);

        timer = new Timer(16, this); // ~60 FPS
        timer.start();
    }

    private void generateDecorations(int startY, int endY) {
        for (int y = startY; y < endY; y += 200) {
            // Alberi a sinistra
            int treeX = random.nextInt(150);
            trees.add(new Rectangle(treeX, y, 30, 50));
            // Alberi a destra
            int treeX2 = WIDTH - 150 + random.nextInt(120);
            trees.add(new Rectangle(treeX2, y, 30, 50));
            // Edifici a volte
            if (random.nextBoolean()) {
                int bx = random.nextInt(100);
                buildings.add(new Rectangle(bx, y + 80, 60, 100));
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) {
            // Ricomincia con INVIO gestito da keyPressed
            repaint();
            return;
        }
        if (paused) {
            repaint();
            return;
        }
        update();
        repaint();
    }

    private void update() {
        // Movimento orizzontale
        if (leftPressed) carX -= 7;
        if (rightPressed) carX += 7;

        // Accelerazione / freno
        if (upPressed) speed = Math.min(speed + 1, 15);
        if (downPressed) speed = Math.max(speed - 1, 2);

        // Limiti strada
        int roadLeft = (WIDTH - ROAD_WIDTH) / 2;
        int roadRight = roadLeft + ROAD_WIDTH;
        carX = Math.max(roadLeft + 5, Math.min(carX, roadRight - CAR_WIDTH - 5));

        // Scorrimento strada e decorazioni
        roadOffset = (roadOffset + speed) % 100;
        distance += speed;

        // Sposta decorazioni verso il basso
        for (Rectangle r : trees) r.y += speed;
        for (Rectangle r : buildings) r.y += speed;
        trees.removeIf(r -> r.y > HEIGHT);
        buildings.removeIf(r -> r.y > HEIGHT);
        generateDecorations(-200, 0);

        // Spawn ostacoli
        spawnTimer++;
        spawnInterval = Math.max(25, 70 - difficulty * 5);
        if (spawnTimer >= spawnInterval) {
            spawnTimer = 0;
            int obsX = roadLeft + random.nextInt(ROAD_WIDTH - CAR_WIDTH);
            // Evita spawn troppo vicini
            boolean ok = true;
            for (Rectangle o : obstacles) {
                if (Math.abs(o.y - (-CAR_HEIGHT)) < 120 && Math.abs(o.x - obsX) < 100) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                obstacles.add(new Rectangle(obsX, -CAR_HEIGHT, CAR_WIDTH, CAR_HEIGHT));
            }
        }

        // Muovi ostacoli
        for (Rectangle o : obstacles) o.y += speed;
        obstacles.removeIf(o -> o.y > HEIGHT);

        // Collisioni
        Rectangle carRect = new Rectangle(carX, carY, CAR_WIDTH, CAR_HEIGHT);
        for (Rectangle o : obstacles) {
            if (carRect.intersects(o)) {
                gameOver = true;
                highScore = Math.max(highScore, score);
                return;
            }
        }

        // Aumenta difficoltà ogni 500 punti
        score = distance / 10;
        difficulty = 1 + score / 500;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int roadLeft = (WIDTH - ROAD_WIDTH) / 2;

        // Erba
        g2.setColor(new Color(34, 90, 34));
        g2.fillRect(0, 0, WIDTH, HEIGHT);

        // Strada
        g2.setColor(new Color(60, 60, 60));
        g2.fillRect(roadLeft, 0, ROAD_WIDTH, HEIGHT);

        // Bordi strada
        g2.setColor(Color.WHITE);
        g2.fillRect(roadLeft - 5, 0, 5, HEIGHT);
        g2.fillRect(roadLeft + ROAD_WIDTH, 0, 5, HEIGHT);

        // Linee centrali tratteggiate
        g2.setColor(new Color(255, 220, 0));
        for (int y = -100 + roadOffset; y < HEIGHT; y += 100) {
            g2.fillRect(WIDTH / 2 - 5, y, 10, 50);
        }

        // Decorazioni laterali
        g2.setColor(new Color(20, 60, 20));
        for (Rectangle t : trees) {
            g2.fillOval(t.x, t.y, t.width, t.height);
        }
        g2.setColor(new Color(80, 80, 120));
        for (Rectangle b : buildings) {
            g2.fillRect(b.x, b.y, b.width, b.height);
        }

        // Ostacoli (auto nemiche)
        for (Rectangle o : obstacles) {
            drawCar(g2, o.x, o.y, new Color(200, 50, 50));
        }

        // Auto del giocatore
        drawCar(g2, carX, carY, new Color(50, 150, 255));

        // HUD
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString("Punti: " + score, 20, 30);
        g2.drawString("Record: " + highScore, 20, 60);
        g2.drawString("Velocità: " + speed, 20, 90);

        if (paused && !gameOver) {
            drawCenteredText(g2, "IN PAUSA", HEIGHT / 2, Color.YELLOW, 40);
        }

        if (gameOver) {
            g2.setColor(new Color(0, 0, 0, 180));
            g2.fillRect(0, 0, WIDTH, HEIGHT);
            drawCenteredText(g2, "GAME OVER", HEIGHT / 2 - 40, new Color(255, 80, 80), 50);
            drawCenteredText(g2, "Punti: " + score, HEIGHT / 2 + 20, Color.WHITE, 30);
            drawCenteredText(g2, "Premi INVIO per ricominciare", HEIGHT / 2 + 70, Color.WHITE, 20);
        }
    }

    private void drawCar(Graphics2D g2, int x, int y, Color color) {
        // Corpo
        g2.setColor(color);
        g2.fillRoundRect(x, y, CAR_WIDTH, CAR_HEIGHT, 15, 15);
        // Tetto
        g2.setColor(color.darker());
        g2.fillRoundRect(x + 8, y + 20, CAR_WIDTH - 16, CAR_HEIGHT - 40, 10, 10);
        // Parabrezza
        g2.setColor(new Color(150, 200, 255, 200));
        g2.fillRoundRect(x + 10, y + 25, CAR_WIDTH - 20, 15, 5, 5);
        g2.fillRoundRect(x + 10, y + CAR_HEIGHT - 40, CAR_WIDTH - 20, 15, 5, 5);
        // Ruote
        g2.setColor(Color.BLACK);
        g2.fillRect(x - 3, y + 12, 5, 18);
        g2.fillRect(x + CAR_WIDTH - 2, y + 12, 5, 18);
        g2.fillRect(x - 3, y + CAR_HEIGHT - 30, 5, 18);
        g2.fillRect(x + CAR_WIDTH - 2, y + CAR_HEIGHT - 30, 5, 18);
    }

    private void drawCenteredText(Graphics2D g2, String text, int y, Color color, int size) {
        g2.setColor(color);
        g2.setFont(new Font("Arial", Font.BOLD, size));
        FontMetrics fm = g2.getFontMetrics();
        int x = (WIDTH - fm.stringWidth(text)) / 2;
        g2.drawString(text, x, y);
    }

    private void resetGame() {
        carX = WIDTH / 2;
        speed = 5;
        score = 0;
        distance = 0;
        gameOver = false;
        paused = false;
        obstacles.clear();
        trees.clear();
        buildings.clear();
        generateDecorations(0, HEIGHT);
        spawnTimer = 0;
        difficulty = 1;
        roadOffset = 0;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) leftPressed = true;
        if (key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) rightPressed = true;
        if (key == KeyEvent.VK_UP || key == KeyEvent.VK_W) upPressed = true;
        if (key == KeyEvent.VK_DOWN || key == KeyEvent.VK_S) downPressed = true;
        if (key == KeyEvent.VK_P) paused = !paused;
        if (key == KeyEvent.VK_ENTER && gameOver) resetGame();
        if (key == KeyEvent.VK_ESCAPE) System.exit(0);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_A) leftPressed = false;
        if (key == KeyEvent.VK_RIGHT || key == KeyEvent.VK_D) rightPressed = false;
        if (key == KeyEvent.VK_UP || key == KeyEvent.VK_W) upPressed = false;
        if (key == KeyEvent.VK_DOWN || key == KeyEvent.VK_S) downPressed = false;
    }

    @Override public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("🏎️ Endless Driver");
            EndlessDriver game = new EndlessDriver();
            frame.add(game);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);
            frame.setVisible(true);
            game.requestFocusInWindow();
        });
    }
}