package N0;

import E2.l;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p009c0.AbstractC0514p;
import p015e0.c;
import p015e0.f;
import p015e0.g;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2587a;

    public a(c cVar) {
        this.f2587a = cVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            f fVar = f.f7684b;
            c cVar = this.f2587a;
            if (l.a(cVar, fVar)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (cVar instanceof g) {
                textPaint.setStyle(Paint.Style.STROKE);
                g gVar = (g) cVar;
                textPaint.setStrokeWidth(gVar.f7685b);
                textPaint.setStrokeMiter(gVar.f7686c);
                int i4 = gVar.f7688e;
                if (AbstractC0514p.s(i4, 0)) {
                    join = Paint.Join.MITER;
                } else if (AbstractC0514p.s(i4, 1)) {
                    join = Paint.Join.ROUND;
                } else {
                    join = AbstractC0514p.s(i4, 2) ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                textPaint.setStrokeJoin(join);
                int i5 = gVar.f7687d;
                if (AbstractC0514p.r(i5, 0)) {
                    cap = Paint.Cap.BUTT;
                } else if (AbstractC0514p.r(i5, 1)) {
                    cap = Paint.Cap.ROUND;
                } else {
                    cap = AbstractC0514p.r(i5, 2) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                gVar.getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
