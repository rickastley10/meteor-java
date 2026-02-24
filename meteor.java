import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.concurrent.ThreadLocalRandom;

public class meteor extends Canvas implements Runnable {

    /* ============================================================
       CONFIG
       ============================================================ */
    public static final int WINDOW_WIDTH  = 800;
    public static final int WINDOW_HEIGHT = 600;

    /* ============================================================
       GLOBALS
       ============================================================ */
    private BufferedImage backbuffer;
    private int[] pixels;
    private boolean running = true;
    
    // Keyboard input array
    private boolean[] keys = new boolean[256];
    
    int w = 20;
    int h = 20;
    
    int m1x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m1y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m2x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m2y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m3x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m3y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m4x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m4y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m5x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m5y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m6x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m6y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m7x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m7y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m8x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m8y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m9x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m9y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int m10x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
    int m10y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
    
    int px = 200;
    int py = 300;

    /* ============================================================
       CONSTRUCTOR
       ============================================================ */
    public meteor() {
        backbuffer = new BufferedImage(
                WINDOW_WIDTH,
                WINDOW_HEIGHT,
                BufferedImage.TYPE_INT_RGB
        );

        pixels = ((DataBufferInt) backbuffer.getRaster()
                .getDataBuffer()).getData();
                
        // Setup keyboard input
        setupKeyboard();
    }
    
    /* ============================================================
       KEYBOARD SETUP
       ============================================================ */
    private void setupKeyboard() {
        setFocusable(true);
        requestFocus();
        
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if (keyCode >= 0 && keyCode < keys.length) {
                    keys[keyCode] = true;
                }
            }
            
            @Override
            public void keyReleased(KeyEvent e) {
                int keyCode = e.getKeyCode();
                if (keyCode >= 0 && keyCode < keys.length) {
                    keys[keyCode] = false;
                }
            }
        });
    }

    /* ============================================================
       RENDERER
       ============================================================ */
    public void clearScreen(int color) {
        for (int i = 0; i < pixels.length; i++) {
            pixels[i] = color;
        }
    }

    public void drawRect(int x, int y, int w, int h, int color) {
        for (int py = 0; py < h; py++) {
            int sy = y + py;
            if (sy < 0 || sy >= WINDOW_HEIGHT) continue;

            for (int px = 0; px < w; px++) {
                int sx = x + px;
                if (sx < 0 || sx >= WINDOW_WIDTH) continue;

                pixels[sy * WINDOW_WIDTH + sx] = color;
            }
        }
    }

    public void handleInput() {
        // A key - move left (KeyEvent.VK_A = 65)
        if (keys[KeyEvent.VK_A]) {
            px = px - w;
            // Keep player on screen
            if (px < 0) px = 0;
        }
        // D key - move right
        if (keys[KeyEvent.VK_D]) {
            px = px + w;
            // Keep player on screen
            if (px > WINDOW_WIDTH - w) px = WINDOW_WIDTH - w;
        }
    }

    /* ============================================================
       GAME LOOP
       ============================================================ */
    @Override
    public void run() {
        while (running) {
            // Example draw
            clearScreen(0x202020);      // dark gray
            handleInput();
            drawRect(px, py, w, h, 0xAAAAAA);

            // Update and draw meteor 1
            m1y = m1y + h;
            if(m1y == 400) {
                m1y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m1x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m1x, m1y, w, h, 0xFFAA00); // orange
            drawRect(m1x, m1y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 2
            m2y = m2y + h;
            if(m2y == 400) {
                m2y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m2x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m2x, m2y, w, h, 0xFFAA00); // orange
            drawRect(m2x, m2y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 3
            m3y = m3y + h;
            if(m3y == 400) {
                m3y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m3x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m3x, m3y, w, h, 0xFFAA00); // orange
            drawRect(m3x, m3y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 4
            m4y = m4y + h;
            if(m4y == 400) {
                m4y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m4x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m4x, m4y, w, h, 0xFFAA00); // orange
            drawRect(m4x, m4y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 5
            m5y = m5y + h;
            if(m5y == 400) {
                m5y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m5x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m5x, m5y, w, h, 0xFFAA00); // orange
            drawRect(m5x, m5y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 6
            m6y = m6y + h;
            if(m6y == 400) {
                m6y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m6x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m6x, m6y, w, h, 0xFFAA00); // orange
            drawRect(m6x, m6y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 7
            m7y = m7y + h;
            if(m7y == 400) {
                m7y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m7x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m7x, m7y, w, h, 0xFFAA00); // orange
            drawRect(m7x, m7y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 8
            m8y = m8y + h;
            if(m8y == 400) {
                m8y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m8x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m8x, m8y, w, h, 0xFFAA00); // orange
            drawRect(m8x, m8y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 9
            m9y = m9y + h;
            if(m9y == 400) {
                m9y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m9x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m9x, m9y, w, h, 0xFFAA00); // orange
            drawRect(m9x, m9y - h, w, h, 0xFF0000); // red

            // Update and draw meteor 10
            m10y = m10y + h;
            if(m10y == 400) {
                m10y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                m10x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
            }
            drawRect(m10x, m10y, w, h, 0xFFAA00); // orange
            drawRect(m10x, m10y - h, w, h, 0xFF0000); // red

            // Collision detection
            if((m1x == px && m1y == py) ||
               (m2x == px && m2y == py) ||
               (m3x == px && m3y == py) ||
               (m4x == px && m4y == py) ||
               (m5x == px && m5y == py) ||
               (m6x == px && m6y == py) ||
               (m7x == px && m7y == py) ||
               (m8x == px && m8y == py) ||
               (m9x == px && m9y == py) ||
               (m10x == px && m10y == py)) {
                
                m1x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m1y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m2x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m2y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m3x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m3y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m4x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m4y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m5x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m5y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m6x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m6y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m7x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m7y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m8x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m8y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m9x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m9y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                m10x = ThreadLocalRandom.current().nextInt(1, 21) * 20;
                m10y = ThreadLocalRandom.current().nextInt(1, 11) * 20;
                
                px = 200;
                py = 300;
            }

            repaint();

            try {
                Thread.sleep(100); // ~20 FPS (50ms = 20fps)
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /* ============================================================
       RENDER TO SCREEN
       ============================================================ */
    @Override
    public void paint(Graphics g) {
        g.drawImage(backbuffer, 0, 0, null);
    }

    @Override
    public void update(Graphics g) {
        paint(g);
    }
    
    /* ============================================================
       MAIN
       ============================================================ */
    public static void main(String[] args) {
        JFrame frame = new JFrame("meteor");
        meteor engine = new meteor();

        frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(engine);
        frame.setVisible(true);

        new Thread(engine).start();
    }
}