package p057p;

import P0.b;
import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f9970a = new u0();

    @Override // p057p.s0
    public final boolean a() {
        return false;
    }

    @Override // p057p.s0
    public final r0 b(View view, boolean z3, long j4, float f4, float f5, boolean z4, b bVar, float f6) {
        return new t0(new Magnifier(view));
    }
}
