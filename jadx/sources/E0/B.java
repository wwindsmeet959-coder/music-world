package E0;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f779a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f780b;

    static {
        long j4 = 0;
        f780b = (j4 & 4294967295L) | (j4 << 32);
    }

    public static final TextDirectionHeuristic a(int i4) {
        if (i4 == 0) {
            return TextDirectionHeuristics.LTR;
        }
        if (i4 == 1) {
            return TextDirectionHeuristics.RTL;
        }
        if (i4 == 2) {
            return TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
        if (i4 == 3) {
            return TextDirectionHeuristics.FIRSTSTRONG_RTL;
        }
        if (i4 != 4) {
            return i4 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE;
        }
        return TextDirectionHeuristics.ANYRTL_LTR;
    }
}
