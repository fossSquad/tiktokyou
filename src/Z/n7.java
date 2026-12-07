package Z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-9a3bd5816f49de565e4b1b1e12a9f081c139b58e946e6e3e4ea0fe81ad4e3139 */
/* loaded from: D:\Miha\Projects\reverse\tiktokyou\build\extract\TikTok_You-5.2_47.9.3\apk\assets\tty\bundled\classes.dex */
public abstract class n7 {

// Finds caption time spans for each phrase: a local alignment (Smith-Waterman style, +2 match, -1 gap or
    // mismatch) of the phrase's words against the caption tokens, with fuzzy word equality (bounded Levenshtein:
    // words of at least 4 characters, distance 1, or 2 for words of 7+ characters). Each phrase is matched up to
    // 10 times; used tokens are excluded. Spans closer than 1 s are merged.
    public static ArrayList a(wk captions, String[] phrases) {
        ArrayList spans = new ArrayList();
        if (captions.a.isEmpty()) {
            return spans;
        }
        for (String phrase : phrases) {
            ArrayList words = new ArrayList();
            Matcher matcher = wk.f.matcher(phrase);
            while (matcher.find()) {
                words.add(wk.a(matcher.group()));
            }
            boolean[] used = new boolean[captions.a.size()];
            for (int attempt = 0; attempt < 10; attempt++) {
                ArrayList tokens = captions.a;
                int wordCount = words.size();
                int[] range = null;
                if (wordCount != 0) {
                    int tokenCount = tokens.size();
                    HashMap fuzzyCache = new HashMap();
                    int[] prevScore = new int[wordCount + 1];
                    int[] prevMatches = new int[wordCount + 1];
                    int[] prevStart = new int[wordCount + 1];
                    int[] curScore = new int[wordCount + 1];
                    int[] curMatches = new int[wordCount + 1];
                    int[] curStart = new int[wordCount + 1];
                    int bestMatches = 0;
                    int bestScore = 0;
                    int bestStart = -1;
                    int bestEnd = -1;
                    for (int row = 1; row <= tokenCount; row++) {
                        int tokenIndex = row - 1;
                        if (used[tokenIndex]) {
                            Arrays.fill(prevScore, 0);
                            Arrays.fill(prevMatches, 0);
                            Arrays.fill(prevStart, -1);
                            continue;
                        }
                        boolean[] equal = (boolean[]) fuzzyCache.get(tokens.get(tokenIndex));
                        if (equal == null) {
                            equal = new boolean[wordCount];
                            for (int w = 0; w < wordCount; w++) {
                                String token = (String) tokens.get(tokenIndex);
                                String word = (String) words.get(w);
                                boolean same;
                                if (token.equals(word)) {
                                    same = true;
                                } else {
                                    int shorter = Math.min(token.length(), word.length());
                                    if (shorter < 4) {
                                        same = false;
                                    } else {
                                        int maxDistance = shorter >= 7 ? 2 : 1;
                                        if (Math.abs(token.length() - word.length()) > maxDistance) {
                                            same = false;
                                        } else {
                                            int[] previous = new int[word.length() + 1];
                                            int[] current = new int[word.length() + 1];
                                            for (int k = 0; k <= word.length(); k++) {
                                                previous[k] = k;
                                            }
                                            int distance;
                                            int i = 1;
                                            while (true) {
                                                if (i > token.length()) {
                                                    distance = previous[word.length()];
                                                    break;
                                                }
                                                current[0] = i;
                                                int rowMin = i;
                                                for (int j = 1; j <= word.length(); j++) {
                                                    int cost = token.charAt(i - 1) == word.charAt(j - 1) ? 0 : 1;
                                                    int value = Math.min(Math.min(current[j - 1] + 1, previous[j] + 1), previous[j - 1] + cost);
                                                    current[j] = value;
                                                    rowMin = Math.min(rowMin, value);
                                                }
                                                if (rowMin > maxDistance) {
                                                    distance = maxDistance + 1;
                                                    break;
                                                }
                                                i++;
                                                int[] swap = current;
                                                current = previous;
                                                previous = swap;
                                            }
                                            same = distance <= maxDistance;
                                        }
                                    }
                                }
                                equal[w] = same;
                            }
                            fuzzyCache.put((String) tokens.get(tokenIndex), equal);
                        }
                        curScore[0] = 0;
                        int rowBest = bestScore;
                        for (int col = 1; col <= wordCount; col++) {
                            int w = col - 1;
                            boolean match = equal[w];
                            int diagonal = prevScore[w] + (match ? 2 : -1);
                            int up = prevScore[col] - 1;
                            int score = Math.max(0, Math.max(diagonal, Math.max(up, curScore[w] - 1)));
                            if (score == 0) {
                                curMatches[col] = 0;
                                curStart[col] = -1;
                            } else if (score == diagonal) {
                                curMatches[col] = prevMatches[w] + (match ? 1 : 0);
                                curStart[col] = prevScore[w] == 0 ? tokenIndex : prevStart[w];
                            } else if (score == up) {
                                curMatches[col] = prevMatches[col];
                                curStart[col] = prevStart[col];
                            } else {
                                curMatches[col] = curMatches[w];
                                curStart[col] = curStart[w];
                            }
                            curScore[col] = score;
                            if (score > rowBest && match && score == diagonal) {
                                bestMatches = curMatches[col];
                                bestStart = curStart[col];
                                rowBest = score;
                                bestEnd = tokenIndex;
                            }
                        }
                        bestScore = rowBest;
                        int[] swap = prevScore;
                        prevScore = curScore;
                        curScore = swap;
                        swap = prevMatches;
                        prevMatches = curMatches;
                        curMatches = swap;
                        swap = prevStart;
                        prevStart = curStart;
                        curStart = swap;
                    }
                    int required = wordCount;
                    if (wordCount > 3) {
                        required = Math.max(3, (int) Math.ceil(wordCount * 0.5f));
                    }
                    if (bestStart >= 0 && bestMatches >= required) {
                        range = new int[]{bestStart, bestEnd};
                    }
                }
                if (range == null) {
                    break;
                }
                long start = ((long[]) captions.b.get(range[0]))[0];
                long end = ((long[]) captions.b.get(range[1]))[1];
                spans.add(new long[]{start, end});
                for (int k = range[0]; k <= range[1]; k++) {
                    used[k] = true;
                }
            }
        }
        Collections.sort(spans, new Comparator() {
            @Override
            public final int compare(Object first, Object second) {
                return Long.compare(((long[]) first)[0], ((long[]) second)[0]);
            }
        });
        ArrayList merged = new ArrayList();
        int count = spans.size();
        for (int i = 0; i < count; i++) {
            long[] span = (long[]) spans.get(i);
            long[] last = merged.isEmpty() ? null : (long[]) merged.get(merged.size() - 1);
            if (last != null && span[0] <= last[1] + 1000) {
                last[1] = Math.max(last[1], span[1]);
            } else {
                merged.add(new long[]{span[0], span[1]});
            }
        }
        return merged;
    }
}
