package androidx.media3.extractor.text.ssa;

import E1.b;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes.dex */
final class SsaDialogueFormat {
    public final int endTimeIndex;
    public final int length;
    public final int startTimeIndex;
    public final int styleIndex;
    public final int textIndex;

    private SsaDialogueFormat(int i4, int i5, int i6, int i7, int i8) {
        this.startTimeIndex = i4;
        this.endTimeIndex = i5;
        this.styleIndex = i6;
        this.textIndex = i7;
        this.length = i8;
    }

    public static SsaDialogueFormat fromFormatLine(String str) {
        Assertions.checkArgument(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        for (int i8 = 0; i8 < strArrSplit.length; i8++) {
            String strD0 = b.d0(strArrSplit[i8].trim());
            strD0.getClass();
            switch (strD0) {
                case "end":
                    i5 = i8;
                    break;
                case "text":
                    i7 = i8;
                    break;
                case "start":
                    i4 = i8;
                    break;
                case "style":
                    i6 = i8;
                    break;
            }
        }
        if (i4 == -1 || i5 == -1 || i7 == -1) {
            return null;
        }
        return new SsaDialogueFormat(i4, i5, i6, i7, strArrSplit.length);
    }
}
