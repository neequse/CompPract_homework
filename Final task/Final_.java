import helpers.student;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;


public class Final_ {
    private static int[] p = {15, 2};
    void main() {
        int emptyLines, wrongLines;
        Path path = Path.of("Final task", "grades.csv");
        ArrayList<student> students = new ArrayList<>();
        String error = "";

        try (BufferedReader grades = new BufferedReader(Files.newBufferedReader(path, StandardCharsets.UTF_8))) {
            String heading = grades.readLine();
            if (heading == null) {
                System.out.println("Файл пуст!");
                return;
            }
            String line;
            int emp=0, wrl=0;
            while ((line = grades.readLine()) != null) {
                try {
                    if (line.trim().isEmpty()) emp++;
                    else students.add(parse(line));

                } catch (IllegalArgumentException e) { 
                if (e.getMessage().startsWith("Неверный формат строки: ")) {
                    System.out.println("Есть строки с неверным форматом");
                    wrl++;
                } else if (e.getMessage().startsWith("Строка содержит пустые поля: ")) {
                    System.out.println("Есть строки с неверным форматом");
                    wrl++;
                } else if (e instanceof NumberFormatException) wrl++;
                else error = e.toString();
            }
        }
            emptyLines = emp;
            wrongLines = wrl;
        } catch (IOException e) {
            if (e instanceof NoSuchFileException) System.out.println("Файл не найден: " + path);
            else System.out.println("Ошибка чтения файла: " + e.getMessage());
            return;
        }

        if (!error.isEmpty()) System.out.println("В ходе работы программы произошла ошибка при работе с файлом: \n" + "---> " + error);
        else {

            int totalLines = 1 + emptyLines + students.size() + wrongLines;
            System.out.println("Количество строк: " + totalLines);
            System.out.println("Количество строк с данными: " + students.size());
            System.out.println("Количество пустых строк: " + emptyLines);
            System.out.println("Количество некорректных строк: " + wrongLines);
            

            System.out.println("Данные файла:");
            System.out.printf("%-" + p[0] + "s %-" + p[1] + "s %-" + p[1] + "s %-" + p[1] + "s\n", "Фамилия", "М", "Ф", "И");
            for (student s : students) print(s);
            
            int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE, passed = 0;
            String nameBest = "", nameWorst = "";
            String[] names = names(students);
            int[] totalScore = totalScore(students);
            if (totalScore.length != names.length || names.length != students.size()) System.err.print("Размеры массивов не совпадают!");
            else for (int i = 0; i < students.size(); i++) {
                int currentScore = totalScore[i];
                String currentName = names[i];
                if (max < currentScore) {
                    max = currentScore;
                    nameBest = currentName;
                }
                if (min > currentScore) {
                    min = currentScore;
                    nameWorst = currentName;
                }
                if (currentScore > 20) passed++;
            }
            System.out.println("Студент с наилучшими результатами: " + nameBest + " — " + max);
            System.out.println("Студент с наихудшими результатами: " + nameWorst + " — " + min);
            System.out.println("Количество прошедших порог (20 баллов): " + passed + "/" + students.size());

            int[][] scores = scores(students);
            int[] math = new int[scores.length];
            int[] phys = new int[scores.length];
            int[] comp = new int[scores.length];
            for (int row = 0; row < scores.length; row++) {
                math[row] = scores[row][0];
                phys[row] = scores[row][1];
                comp[row] = scores[row][2];
            }
            float avgMath = getAvg(math);
            float avgPhys = getAvg(phys);
            float avgComp = getAvg(comp);
            
            @SuppressWarnings("unchecked")
            Map.Entry<String, Float>[] subj = new Map.Entry[] {
                Map.entry("math", avgMath),
                Map.entry("physics", avgPhys),
                Map.entry("informatics", avgComp)
            };
            Arrays.sort(subj, (a, b) -> Float.compare(a.getValue(), b.getValue()));


            System.out.printf("Предмет с самой высокой средней оценкой: " + subj[2].getKey() + "\n");
            System.out.printf("Предмет с самой низкой средней оценкой: " + subj[0].getKey() + "\n");
            
            System.out.println("Таблица предметов со средними баллами: ");
            for (int i = 2; i >= 0; i--) System.out.printf("%-15s %.2f%n", subj[i].getKey(), subj[i].getValue());

            String totalSummary = String.format(
                "Максимальный суммарный балл: %d%n" +
                "Минимальный суммарный балл: %d%n" +
                "Студент с максимальным суммарным баллом: %s%n" +
                "Студент с минимальным суммарным баллом: %s%n" +
                "Количество студентов с суммарным баллом выше порога (порог = 20): %d%n",
                max, min, nameBest, nameWorst, passed
            );

            String subjectSummary = String.format(
                Locale.US,
                "Средняя оценка по каждому предмету (по столбцам): %.2f, %.2f, %.2f%n" +
                "Название предмета с самой высокой средней оценкой: %s%n" +
                "Название предмета с самой низкой средней оценкой: %s%n",
                avgMath, avgPhys, avgComp, subj[2].getKey(), subj[0].getKey()
            );

            try {
                Files.writeString(path.resolveSibling("total_summary.txt"), totalSummary, StandardCharsets.UTF_8);
                Files.writeString(path.resolveSibling("subject_summary.txt"), subjectSummary, StandardCharsets.UTF_8);
            } catch (IOException e) {
                System.out.println("Ошибка записи итоговых файлов: " + e.getMessage());
            }
        }
    }



    public static student parse(String line) {
        if (line.chars().filter(ch -> ch == ';').count() != 3) throw new IllegalArgumentException("Неверный формат строки: " + line);
        int i = line.indexOf(';', 0);
        int j = line.indexOf(';', i+1);
        int k = line.indexOf(';', j+1);
        String name = line.substring(0, i).trim();
        String mathGrades = line.substring(i+1, j).trim();
        String physicsGrades = line.substring(j+1, k).trim();
        String CSGrades = line.substring(k+1, line.length()).trim();
        if (name.isEmpty() || mathGrades.isEmpty() || physicsGrades.isEmpty() || CSGrades.isEmpty()) throw new IllegalArgumentException("Строка содержит пустые поля: " + line);
        return new student(name,  Integer.parseInt(mathGrades), Integer.parseInt(physicsGrades), Integer.parseInt(CSGrades));
    }

    private static void print(student s) {
        System.out.printf("%-"+p[0]+"s %-"+p[1]+"d %-"+p[1]+"d %-"+p[1]+"d%n", s.name(), s.mathGrades(), s.physicsGrades(), s.CSGrades());
    }


    public static String[] names(ArrayList<student> S) {
        String[] names = new String[S.size()];
        for(int i=0; i<S.size(); i++) names[i] = S.get(i).name();  
        return names;
    }
    public static int[] totalScore(ArrayList<student> S) {
        int[] totalScore = new int[S.size()];
        for(int i=0; i<S.size(); i++) {
            student s = S.get(i);
            totalScore[i] = s.mathGrades() + s.physicsGrades() + s.CSGrades();
        }
        return totalScore;
    }
    public static int[][] scores(ArrayList<student> S) {
        int[][] scores = new int[S.size()][3];
        for(int i=0; i<S.size(); i++) {
            student s = S.get(i);
            scores[i] = new int[]{s.mathGrades(), s.physicsGrades(), s.CSGrades()};
        }
        return scores;
    }

    private static float getAvg(int[] arr) {
        int sum = 0;
        for (int x : arr) sum += x;
        return (float) sum/arr.length;
    }
}
