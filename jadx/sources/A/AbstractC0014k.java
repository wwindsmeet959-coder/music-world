package A;

import android.graphics.text.LineBreakConfig;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorBoundsInfo;

/* JADX INFO: renamed from: A.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0014k {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR  A[MD:():void (c)] call: android.graphics.text.LineBreakConfig.Builder.<init>():void type: CONSTRUCTOR */
    public static /* synthetic */ LineBreakConfig.Builder a() {
        return new LineBreakConfig.Builder();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0016: CONSTRUCTOR 
      (r13v0 java.lang.CharSequence)
      (r14v0 android.text.TextPaint)
      (r15v0 int)
      (r16v0 android.text.Layout$Alignment)
      (r17v0 float)
      (r18v0 float)
      (r19v0 android.text.BoringLayout$Metrics)
      (r20v0 boolean)
      (r22v0 android.text.TextUtils$TruncateAt)
      (r23v0 int)
      (r21v0 boolean)
     A[MD:(java.lang.CharSequence, android.text.TextPaint, int, android.text.Layout$Alignment, float, float, android.text.BoringLayout$Metrics, boolean, android.text.TextUtils$TruncateAt, int, boolean):void (c)] call: android.text.BoringLayout.<init>(java.lang.CharSequence, android.text.TextPaint, int, android.text.Layout$Alignment, float, float, android.text.BoringLayout$Metrics, boolean, android.text.TextUtils$TruncateAt, int, boolean):void type: CONSTRUCTOR */
    public static /* synthetic */ BoringLayout e(CharSequence charSequence, TextPaint textPaint, int i4, Layout.Alignment alignment, float f4, float f5, BoringLayout.Metrics metrics, boolean z3, boolean z4, TextUtils.TruncateAt truncateAt, int i5) {
        return new BoringLayout(charSequence, textPaint, i4, alignment, f4, f5, metrics, z3, truncateAt, i5, z4);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR  A[MD:():void (c)] call: android.view.inputmethod.EditorBoundsInfo.Builder.<init>():void type: CONSTRUCTOR */
    public static /* synthetic */ EditorBoundsInfo.Builder h() {
        return new EditorBoundsInfo.Builder();
    }
}
