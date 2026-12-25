package p081v0;

import B0.i;
import B0.n;
import B0.q;
import B0.t;
import D2.e;
import E2.m;
import J.C0127p;
import android.graphics.Matrix;
import android.view.View;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class C extends m implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C f11684f = new C(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C f11685g = new C(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C f11686h = new C(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C f11687i = new C(2, 3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(int i4, int i5) {
        super(i4);
        this.f11688e = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11688e) {
            case 0:
                n nVar = (n) obj2;
                i iVar = ((n) obj).f295d;
                t tVar = q.f330n;
                Object objValueOf = iVar.f284d.get(tVar);
                if (objValueOf == null) {
                    objValueOf = Float.valueOf(0.0f);
                }
                float fFloatValue = ((Number) objValueOf).floatValue();
                Object objValueOf2 = nVar.f295d.f284d.get(tVar);
                if (objValueOf2 == null) {
                    objValueOf2 = Float.valueOf(0.0f);
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf2).floatValue()));
            case 1:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                }
                return y.f10150a;
            case 2:
                ((InterfaceC0875h0) obj).J((Matrix) obj2);
                return y.f10150a;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                return y.f10150a;
        }
    }
}
