package G0;

import E0.B;
import E0.z;
import E2.l;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* JADX INFO: loaded from: classes.dex */
public final class c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i4, int i5, int i6, int i7, int i8, CharSequence charSequence, int i9, int i10, boolean z3, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i9)) != layout.getLineCount() - 1) {
            return;
        }
        z zVar = B.f779a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fO = p046m0.d.O(layout, lineForOffset, paint) + p046m0.d.N(layout, lineForOffset, paint);
            if (fO == 0.0f) {
                return;
            }
            l.b(canvas);
            canvas.translate(fO, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z3) {
        return 0;
    }
}
