package L0;

import D0.n;
import D0.q;
import android.text.TextPaint;
import java.util.ArrayList;
import p009c0.AbstractC0514p;
import p009c0.O;
import p009c0.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f2521a = new l(false);

    public static final void a(n nVar, r rVar, AbstractC0514p abstractC0514p, float f4, O o4, O0.h hVar, p015e0.c cVar, int i4) {
        ArrayList arrayList = nVar.f684h;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            q qVar = (q) arrayList.get(i5);
            qVar.f692a.g(rVar, abstractC0514p, f4, o4, hVar, cVar, i4);
            rVar.j(0.0f, qVar.f692a.b());
        }
    }

    public static final void b(TextPaint textPaint, float f4) {
        if (Float.isNaN(f4)) {
            return;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f4 * 255));
    }
}
