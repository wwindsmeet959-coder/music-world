package A;

import android.net.http.HttpEngine;
import android.net.http.UrlResponseInfo;
import android.text.GraphemeClusterSegmentFinder;
import android.text.SegmentFinder;
import android.text.TextPaint;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.SelectGesture;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class t {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.net.http.HttpEngine) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ HttpEngine h(Object obj) {
        return (HttpEngine) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.net.http.UrlResponseInfo) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ UrlResponseInfo k(Object obj) {
        return (UrlResponseInfo) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r1v0 java.lang.CharSequence), (r2v0 android.text.TextPaint) A[MD:(java.lang.CharSequence, android.text.TextPaint):void (c)] call: android.text.GraphemeClusterSegmentFinder.<init>(java.lang.CharSequence, android.text.TextPaint):void type: CONSTRUCTOR */
    public static /* synthetic */ GraphemeClusterSegmentFinder l(CharSequence charSequence, TextPaint textPaint) {
        return new GraphemeClusterSegmentFinder(charSequence, textPaint);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.text.SegmentFinder) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ SegmentFinder m(Object obj) {
        return (SegmentFinder) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.view.inputmethod.HandwritingGesture) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ HandwritingGesture n(Object obj) {
        return (HandwritingGesture) obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.view.inputmethod.SelectGesture) (r0v0 java.lang.Object) */
    public static /* bridge */ /* synthetic */ SelectGesture o(Object obj) {
        return (SelectGesture) obj;
    }

    public static /* synthetic */ void t() {
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: INSTANCE_OF (r0v0 java.lang.Object) android.view.inputmethod.SelectGesture */
    public static /* bridge */ /* synthetic */ boolean x(Object obj) {
        return obj instanceof SelectGesture;
    }
}
