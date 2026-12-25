package h3;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        E2.l.e(CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, str);
        E2.l.e("b", str2);
        int iMin = Math.min(str.length(), str2.length());
        for (int i4 = 4; i4 < iMin; i4++) {
            char cCharAt = str.charAt(i4);
            char cCharAt2 = str2.charAt(i4);
            if (cCharAt != cCharAt2) {
                if (E2.l.f(cCharAt, cCharAt2) >= 0) {
                    return 1;
                }
                return -1;
            }
        }
        int length = str.length();
        int length2 = str2.length();
        if (length == length2) {
            return 0;
        }
        if (length >= length2) {
            return 1;
        }
        return -1;
    }
}
