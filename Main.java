import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        new Main().execute();
    }

    public void execute() {
        try {
            String inputText = "Садок вишневий коло хати?\n" +
                    "Хрущі над вишнями гудуть.\n" +
                    "Співають ідучи дівчата?\n" +
                    "А матері вечерять ждуть!";
            int targetLength = 4;

            StringBuffer textBuf = new StringBuffer(inputText);

            if (textBuf == null) {
                throw new NullPointerException("Текст не може бути null.");
            }
            if (targetLength <= 0) {
                throw new IllegalArgumentException("Довжина слова має бути додатною.");
            }

            List<StringBuffer> uniqueNormalized = new ArrayList<>();
            List<StringBuffer> uniqueOriginal = new ArrayList<>();

            int start = 0;
            int i = 0;
            int n = textBuf.length();

            while (i < n) {
                char ch = textBuf.charAt(i);
                if (ch == '.' || ch == '!' || ch == '?') {
                    boolean isQuestion = (ch == '?');
                    StringBuffer sentence = new StringBuffer();
                    copyRange(textBuf, start, i + 1, sentence);

                    if (isQuestion) {
                        List<StringBuffer> words = extractWordsOfLength(sentence, targetLength);
                        for (StringBuffer w : words) {
                            StringBuffer norm = toLowerBuffer(w);
                            if (!containsBuffer(uniqueNormalized, norm)) {
                                uniqueNormalized.add(norm);
                                uniqueOriginal.add(cloneBuffer(w));
                            }
                        }
                    }
                    start = i + 1;
                }
                i++;
            }

            if (uniqueOriginal.isEmpty()) {
                System.out.println("У питальних реченнях не знайдено слів довжини " + targetLength + ".");
            } else {
                System.out.println("Слова довжини " + targetLength + " у всіх питальних реченнях :");
                for (StringBuffer w : uniqueOriginal) {
                    System.out.println(w.toString());
                }
            }

        } catch (IllegalArgumentException iae) {
            System.err.println("Помилка вхідних даних: " + iae.getMessage());
        } catch (Exception ex) {
            System.err.println("Сталася неочікувана помилка: " + ex.getMessage());
            ex.printStackTrace(System.err);
        }
    }

    private static void copyRange(StringBuffer src, int from, int to, StringBuffer dst) {
        int a = Math.max(0, from);
        int b = Math.min(src.length(), to);
        for (int k = a; k < b; k++) {
            dst.append(src.charAt(k));
        }
    }

    private static StringBuffer cloneBuffer(StringBuffer src) {
        StringBuffer copy = new StringBuffer();
        for (int k = 0; k < src.length(); k++) {
            copy.append(src.charAt(k));
        }
        return copy;
    }

    private static boolean containsBuffer(List<StringBuffer> list, StringBuffer value) {
        for (StringBuffer item : list) {
            if (equalsByContent(item, value)) {
                return true;
            }
        }
        return false;
    }

    private static boolean equalsByContent(StringBuffer a, StringBuffer b) {
        if (a.length() != b.length()) {
            return false;
        }
        for (int k = 0; k < a.length(); k++) {
            if (a.charAt(k) != b.charAt(k)) {
                return false;
            }
        }
        return true;
    }

    private static StringBuffer toLowerBuffer(StringBuffer src) {
        StringBuffer out = new StringBuffer();
        for (int k = 0; k < src.length(); k++) {
            out.append(Character.toLowerCase(src.charAt(k)));
        }
        return out;
    }

    private static List<StringBuffer> extractWordsOfLength(StringBuffer sentence, int targetLen) {
        List<StringBuffer> result = new ArrayList<>();
        StringBuffer current = new StringBuffer();

        for (int k = 0; k < sentence.length(); k++) {
            char ch = sentence.charAt(k);
            if (Character.isLetter(ch) || ch == '\'' || ch == '’') {
                current.append(ch);
            } else {
                if (current.length() == targetLen) {
                    result.add(cloneBuffer(current));
                }
                current.setLength(0);
            }
        }

        if (current.length() == targetLen) {
            result.add(cloneBuffer(current));
        }

        return result;
    }
}
