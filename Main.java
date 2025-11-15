import java.util.LinkedList;
import java.util.Random;
import java.util.Scanner;

public class Main {

    // Размеры игрового поля
    private static final int WIDTH = 20;
    private static final int HEIGHT = 10;

    // Направления змейки
    private static final int UP = 1;
    private static final int DOWN = 2;
    private static final int LEFT = 3;
    private static final int RIGHT = 4;

    private LinkedList<int[]> snake;  // Змейка
    private int direction;  // Направление змейки
    private int[] food;  // Координаты еды
    private boolean gameOver;  // Флаг окончания игры

    public Main() {
        snake = new LinkedList<>();
        snake.add(new int[] {WIDTH / 2, HEIGHT / 2});  // Начальная позиция змейки
        direction = RIGHT;  // Начальное направление
        food = new int[] {-1, -1};  // Изначально еда не на поле
        gameOver = false;
    }

    // Метод для отрисовки игрового поля
    private void draw() {
        System.out.println("+" + "-".repeat(WIDTH) + "+");
        for (int y = 0; y < HEIGHT; y++) {
            StringBuilder line = new StringBuilder("|");
            for (int x = 0; x < WIDTH; x++) {
                if (x == food[0] && y == food[1]) {
                    line.append("♥");  // Eда
                } else if (isSnake(x, y)) {
                    line.append("♦");  // Тело змейки
                } else {
                    line.append(" ");  // Пустое место
                }
            }
            line.append("|");
            System.out.println(line);
        }
        System.out.println("+" + "-".repeat(WIDTH) + "+");
    }

    // Проверка, находится ли клетка на змейке
    private boolean isSnake(int x, int y) {
        for (int[] segment : snake) {
            if (segment[0] == x && segment[1] == y) {
                return true;
            }
        }
        return false;
    }

    // Метод для обновления состояния игры
    private void update() {
        if (gameOver) return;

        // Получаем голову змейки
        int[] head = snake.getFirst();
        int newHeadX = head[0];
        int newHeadY = head[1];

        // Обновляем позицию головы в зависимости от направления
        switch (direction) {
            case UP:
                newHeadY--;
                break;
            case DOWN:
                newHeadY++;
                break;
            case LEFT:
                newHeadX--;
                break;
            case RIGHT:
                newHeadX++;
                break;
        }

        // Проверка на выход за границы
        if (newHeadX < 0 || newHeadX >= WIDTH || newHeadY < 0 || newHeadY >= HEIGHT) {
            gameOver = true;
            return;
        }

        // Проверка на столкновение с телом змейки
        for (int i = 1; i < snake.size(); i++) {
            if (snake.get(i)[0] == newHeadX && snake.get(i)[1] == newHeadY) {
                gameOver = true;
                return;
            }
        }

        // Добавляем новый сегмент головы змейки
        snake.addFirst(new int[] {newHeadX, newHeadY});

        // Если змейка съела еду
        if (newHeadX == food[0] && newHeadY == food[1]) {
            food = generateFood();  // Генерируем новую еду
        } else {
            snake.removeLast();  // Убираем последний сегмент (змейка двигается)
        }
    }

    // Метод для генерации еды в случайном месте
    private int[] generateFood() {
        Random rand = new Random();
        int x, y;
        do {
            x = rand.nextInt(WIDTH);
            y = rand.nextInt(HEIGHT);
        } while (isSnake(x, y));  // Еда не должна появляться на змейке
        return new int[] {x, y};
    }

    // Метод для обработки ввода от игрока
    private void handleInput() {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().toUpperCase();

        switch (input) {
            case "W":  // Вверх
                if (direction != DOWN) direction = UP;
                break;
            case "S":  // Вниз
                if (direction != UP) direction = DOWN;
                break;
            case "A":  // Влево
                if (direction != RIGHT) direction = LEFT;
                break;
            case "D":  // Вправо
                if (direction != LEFT) direction = RIGHT;
                break;
            default:
                System.out.println("Неверная команда. Используйте W, A, S, D.");
        }
    }

    // Основной метод для запуска игры
    public void play() {
        // Генерируем начальную еду
        food = generateFood();

        // Главный игровой цикл
        while (!gameOver) {
            draw();  // Отрисовываем поле
            System.out.println("Используйте WASD для управления.");
            handleInput();  // Получаем ввод от игрока
            update();  // Обновляем состояние игры

            try {
                Thread.sleep(200);  // Задержка между обновлениями (приблизительная "скорость" игры)
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        // Окончание игры
        draw();
        System.out.println("Игра окончена! Вы проиграли.");
    }

    public static void main(String[] args) {
        Main game = new Main();
        game.play();  // Запуск игры
    }
}
