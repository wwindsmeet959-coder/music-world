package androidx.media3.common.text;

import android.text.Spannable;
import android.text.style.RelativeSizeSpan;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class SpanUtil {
    private SpanUtil() {
    }

    public static void addInheritedRelativeSizeSpan(Spannable spannable, float f4, int i4, int i5, int i6) {
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) spannable.getSpans(i4, i5, RelativeSizeSpan.class)) {
            if (spannable.getSpanStart(relativeSizeSpan) <= i4 && spannable.getSpanEnd(relativeSizeSpan) >= i5) {
                f4 = relativeSizeSpan.getSizeChange() * f4;
            }
            removeIfStartEndAndFlagsMatch(spannable, relativeSizeSpan, i4, i5, i6);
        }
        spannable.setSpan(new RelativeSizeSpan(f4), i4, i5, i6);
    }

    public static void addOrReplaceSpan(Spannable spannable, Object obj, int i4, int i5, int i6) {
        for (Object obj2 : spannable.getSpans(i4, i5, obj.getClass())) {
            removeIfStartEndAndFlagsMatch(spannable, obj2, i4, i5, i6);
        }
        spannable.setSpan(obj, i4, i5, i6);
    }

    private static void removeIfStartEndAndFlagsMatch(Spannable spannable, Object obj, int i4, int i5, int i6) {
        if (spannable.getSpanStart(obj) == i4 && spannable.getSpanEnd(obj) == i5 && spannable.getSpanFlags(obj) == i6) {
            spannable.removeSpan(obj);
        }
    }
}
