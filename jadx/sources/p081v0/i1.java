package p081v0;

import D2.e;
import E2.m;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.F0;
import J.H0;
import J.W;
import R.a;
import R.f;
import U.b;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.ar.music.app.R;
import java.util.Set;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f11932f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f11933g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(j1 j1Var, a aVar, int i4) {
        super(2);
        this.f11931e = i4;
        this.f11932f = j1Var;
        this.f11933g = aVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11931e) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    AndroidCompositionLocals_androidKt.a(this.f11932f.f11939d, this.f11933g, c0127p, 0);
                }
                break;
            default:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    j1 j1Var = this.f11932f;
                    Object tag = j1Var.f11939d.getTag(R.id.inspection_slot_table_set);
                    Set set = (tag instanceof Set) && (!(tag instanceof F2.a) || (tag instanceof F2.e)) ? (Set) tag : null;
                    C0897t c0897t = j1Var.f11939d;
                    if (set == null) {
                        Object parent = c0897t.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof F2.a) && !(tag2 instanceof F2.e))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(c0127p2.f2062c);
                        c0127p2.f2075p = true;
                        c0127p2.f2047B = true;
                        c0127p2.f2062c.g();
                        c0127p2.f2050G.g();
                        H0 h4 = c0127p2.f2051H;
                        F0 f4 = h4.f1884a;
                        h4.f1888e = f4.f1874l;
                        h4.f1889f = f4.f1875m;
                    }
                    boolean zI = c0127p2.i(j1Var);
                    Object objL = c0127p2.L();
                    W w3 = C0119l.f2024a;
                    if (zI || objL == w3) {
                        objL = new g1(j1Var, null);
                        c0127p2.f0(objL);
                    }
                    C0103d.g((e) objL, c0127p2, c0897t);
                    boolean zI2 = c0127p2.i(j1Var);
                    Object objL2 = c0127p2.L();
                    if (zI2 || objL2 == w3) {
                        objL2 = new h1(j1Var, null);
                        c0127p2.f0(objL2);
                    }
                    C0103d.g((e) objL2, c0127p2, c0897t);
                    C0103d.a(b.f3536a.a(set), f.b(-1193460702, new i1(j1Var, this.f11933g, 0), c0127p2), c0127p2, 56);
                }
                break;
        }
        return y.f10150a;
    }
}
