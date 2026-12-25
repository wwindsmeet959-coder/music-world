package p057p;

import G2.a;
import P0.b;
import android.view.View;
import android.widget.Magnifier;
import p005b0.f;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f9976a = new w0();

    @Override // p057p.s0
    public final boolean a() {
        return true;
    }

    @Override // p057p.s0
    public final r0 b(View view, boolean z3, long j4, float f4, float f5, boolean z4, b bVar, float f6) {
        if (z3) {
            return new v0(new Magnifier(view));
        }
        long jZ = bVar.Z(j4);
        float fE = bVar.E(f4);
        float fE2 = bVar.E(f5);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jZ != 9205357640488583168L) {
            builder.setSize(a.H(f.e(jZ)), a.H(f.b(jZ)));
        }
        if (!Float.isNaN(fE)) {
            builder.setCornerRadius(fE);
        }
        if (!Float.isNaN(fE2)) {
            builder.setElevation(fE2);
        }
        if (!Float.isNaN(f6)) {
            builder.setInitialZoom(f6);
        }
        builder.setClippingEnabled(z4);
        return new v0(builder.build());
    }
}
