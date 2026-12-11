package app;

public class StudentManager {

    public static final String[] CATEGORY_NAMES
            = {"Fail", "Pass", "Good", "Very Good", "Excellent"};

    private int capacity = 10;
    private String[] ids = new String[capacity];     // student IDs
    private String[] names = new String[capacity];   // student names
    private double[] grades = new double[capacity];  // 1D array of grades

    private int count = 0;

    private final int[][] categories = {
        {0, 60, 0}, // Fail       : 0  <= g < 60
        {60, 70, 0}, // Pass       : 60 <= g < 70
        {70, 80, 0}, // Good       : 70 <= g < 80
        {80, 90, 0}, // Very Good  : 80 <= g < 90
        {90, 101, 0} // Excellent  : 90 <= g <= 100
    };

    private ArrayBag<Double> gradeBag = new ArrayBag<>();

    // ---------- basic operations ----------
    public String addStudent(String id, String name, String gradeText) {
        id = id == null ? "" : id.trim();
        name = name == null ? "" : name.trim();
        gradeText = gradeText == null ? "" : gradeText.trim();

        if (id.isEmpty() || name.isEmpty() || gradeText.isEmpty()) {
            return "Please fill in Student ID, Name and Grade.";
        }

        double grade;
        try {
            grade = Double.parseDouble(gradeText);
        } catch (NumberFormatException e) {
            return "Grade must be a number between 0 and 100 (example: 85 or 99.9).";
        }
        if (Double.isNaN(grade) || Double.isInfinite(grade)) {
            return "Grade must be a valid number between 0 and 100.";
        }
        if (grade < 0 || grade > 100) {
            return "Grade must be between 0 and 100.";
        }
        if (indexOfId(id) != -1) {
            return "Duplicate Student ID: " + id + " already exists.";
        }

        if (count == capacity) {
            grow();
        }
        ids[count] = id;
        names[count] = name;
        grades[count] = grade;
        count++;
        gradeBag.add(grade);
        recalculateCategories();
        return null;
    }

    public int indexOfId(String id) {
        if (id == null) {
            return -1;
        }
        id = id.trim();
        for (int i = 0; i < count; i++) {
            if (ids[i].equals(id)) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeStudent(String id) {
        int index = indexOfId(id);
        if (index == -1) {
            return false;
        }
        gradeBag.remove(grades[index]);
        for (int i = index; i < count - 1; i++) {   // shift left
            ids[i] = ids[i + 1];
            names[i] = names[i + 1];
            grades[i] = grades[i + 1];
        }
        count--;
        ids[count] = null;
        names[count] = null;
        grades[count] = 0;
        recalculateCategories();
        return true;
    }

    public void clearAll() {
        capacity = 10;
        ids = new String[capacity];
        names = new String[capacity];
        grades = new double[capacity];
        count = 0;
        gradeBag = new ArrayBag<>();
        recalculateCategories();
    }

    private void grow() {
        int newCap = capacity * 2;
        String[] newIds = new String[newCap];
        String[] newNames = new String[newCap];
        double[] newGrades = new double[newCap];
        for (int i = 0; i < count; i++) {
            newIds[i] = ids[i];
            newNames[i] = names[i];
            newGrades[i] = grades[i];
        }
        ids = newIds;
        names = newNames;
        grades = newGrades;
        capacity = newCap;
    }

    // ---------- getters ----------
    public int getCount() {
        return count;
    }

    public String getId(int i) {
        return ids[i];
    }

    public String getName(int i) {
        return names[i];
    }

    public double getGrade(int i) {
        return grades[i];
    }

    // ---------- statistics ----------
    public double getAverage() {
        if (count == 0) {
            return 0;               // avoid division by zero
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += grades[i];
        }
        return sum / count;
    }

    public double getHighest() {
        if (count == 0) {
            return 0;
        }
        double max = grades[0];
        for (int i = 1; i < count; i++) {
            if (grades[i] > max) {
                max = grades[i];
            }
        }
        return max;
    }

    public double getLowest() {
        if (count == 0) {
            return 0;
        }
        double min = grades[0];
        for (int i = 1; i < count; i++) {
            if (grades[i] < min) {
                min = grades[i];
            }
        }
        return min;
    }

    private void recalculateCategories() {
        for (int c = 0; c < categories.length; c++) {
            categories[c][2] = 0;
        }
        for (int i = 0; i < count; i++) {
            for (int c = 0; c < categories.length; c++) {
                if (grades[i] >= categories[c][0] && grades[i] < categories[c][1]) {
                    categories[c][2]++;
                    break;
                }
            }
        }
    }

    public int getCategoryCount(int categoryIndex) {
        return categories[categoryIndex][2];
    }

    // ---------- ArrayBag based operations ----------
    public int frequencyOfGrade(double grade) {
        return gradeBag.frequencyOf(grade);
    }

    public boolean containsGrade(double grade) {
        return gradeBag.contains(grade);
    }

    public int bagSize() {
        return gradeBag.size();
    }

    public boolean bagIsEmpty() {
        return gradeBag.isEmpty();
    }
}
