import java.util.Scanner;

public class PlayfairCipher {
  static char[][] playfairMatrix = new char[5][5];
  static final String ALPHA = "ABCDEFGHIKLMNOPQRSTUVWXYZ";

  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Enter Keyword (A-Z):");
    String key = in.next().toUpperCase();

    System.out.println("Enter Plaintext (A-Z):");
    String mess = in.next().toUpperCase();

    System.out.println("Enter Dummy char (A-Z, not in plaintext):");
    char fill = Character.toUpperCase(in.next().charAt(0));
    if (fill == 'J') {
      fill = 'I';
    }

    createPlayfairMatrix(key);
    System.out.println("\nMatrix:");
    printMatrix(playfairMatrix);

    char[][] pairs = prepString(mess, fill);
    String eMess = cryptMes(pairs, 1);
    String dMess = cryptMes(toPairs(eMess), -1);

    System.out.println("\nEncrypted Message: " + eMess);
    System.out.println("Decrypted Message: " + dMess);

    in.close();
  }

  static void createPlayfairMatrix(String key) {
    for (int r = 0; r < 5; r++) {
      for (int c = 0; c < 5; c++) {
        playfairMatrix[r][c] = '\0';
      }
    }

    int pos = 0;
    String combined = (key + ALPHA).toUpperCase();
    for (int i = 0; i < combined.length() && pos < 25; i++) {
      char ch = combined.charAt(i);
      if (ch < 'A' || ch > 'Z') {
        continue;
      }
      if (ch == 'J') {
        ch = 'I';
      }
      if (getIndexChar(ch)[0] == -1) {
        playfairMatrix[pos / 5][pos % 5] = ch;
        pos++;
      }
    }
  }

  static int[] getIndexChar(char c) {
    if (c == 'J') {
      c = 'I';
    }
    for (int pos = 0; pos < 25; pos++) {
      if (playfairMatrix[pos / 5][pos % 5] == c) {
        return new int[] { pos / 5, pos % 5 };
      }
    }
    return new int[] { -1, -1 };
  }

  static void printMatrix(char[][] mat) {
    for (char[] row : mat) {
      for (char ch : row) {
        System.out.print(ch + " ");
      }
      System.out.println();
    }
  }

  static char[][] prepString(String str, char fill) {
    StringBuilder sb = new StringBuilder();
    int i = 0;

    while (i < str.length()) {
      char first = str.charAt(i);
      if (first < 'A' || first > 'Z') {
        i++;
        continue;
      }
      if (first == 'J') {
        first = 'I';
      }

      if (i + 1 >= str.length()) {
        sb.append(first).append(fill);
        i++;
      } else {
        char second = str.charAt(i + 1);
        if (second < 'A' || second > 'Z') {
          i++;
          continue;
        }
        if (second == 'J') {
          second = 'I';
        }

        if (first == second) {
          sb.append(first).append(fill);
          i++; // Consume only first char; second will be paired next
        } else {
          sb.append(first).append(second);
          i += 2; // Consume both chars
        }
      }
    }

    return toPairs(sb.toString());
  }

  static char[][] toPairs(String text) {
    char[][] pairs = new char[text.length() / 2][2];
    for (int i = 0; i < text.length(); i += 2) {
      pairs[i / 2][0] = text.charAt(i);
      pairs[i / 2][1] = text.charAt(i + 1);
    }
    return pairs;
  }

  static String cryptMes(char[][] mess, int move) {
    StringBuilder result = new StringBuilder();
    for (char[] set : mess) {
      int[] a = getIndexChar(set[0]);
      int[] b = getIndexChar(set[1]);

      if (a[0] == -1 || b[0] == -1) {
        continue;
      }

      if (a[0] != b[0] && a[1] != b[1]) {
        // Rectangle rule
        result.append(playfairMatrix[a[0]][b[1]]);
        result.append(playfairMatrix[b[0]][a[1]]);
      } else if (a[0] == b[0]) {
        // Same row
        result.append(playfairMatrix[a[0]][Math.floorMod(a[1] + move, 5)]);
        result.append(playfairMatrix[b[0]][Math.floorMod(b[1] + move, 5)]);
      } else {
        // Same column
        result.append(playfairMatrix[Math.floorMod(a[0] + move, 5)][a[1]]);
        result.append(playfairMatrix[Math.floorMod(b[0] + move, 5)][b[1]]);
      }
    }
    return result.toString();
  }
}