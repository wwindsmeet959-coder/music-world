package C;

import J.InterfaceC0102c0;
import android.os.Build;
import androidx.compose.foundation.MagnifierElement;
import p057p.u0;
import p057p.w0;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P0.b f480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f481g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(P0.b bVar, InterfaceC0102c0 interfaceC0102c0, int i4) {
        super(1);
        this.f479e = i4;
        this.f480f = bVar;
        this.f481g = interfaceC0102c0;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f479e) {
            case 0:
                long j4 = ((P0.g) obj).f2763a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
                P0.b bVar = this.f480f;
                this.f481g.setValue(new P0.j(p3.d.f(bVar.S(fIntBitsToFloat), bVar.S(Float.intBitsToFloat((int) (j4 & 4294967295L))))));
                return p064q2.y.f10150a;
            default:
                V.n nVar = V.n.f3688a;
                d0 d0Var = new d0((D2.a) obj, 0);
                e0 e0Var = new e0(this.f480f, this.f481g, 0);
                if (p057p.i0.a()) {
                    return p057p.i0.a() ? new MagnifierElement(d0Var, null, e0Var, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, Build.VERSION.SDK_INT == 28 ? u0.f9970a : w0.f9976a) : nVar;
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }
}
