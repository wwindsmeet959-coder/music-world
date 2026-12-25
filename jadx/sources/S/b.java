package S;

import A.z;
import I0.C0091h;
import J.A0;
import J.W;
import T.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements A0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f3047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f3048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f3049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f3050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object[] f3051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0091h f3052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z f3053j = new z(14, this);

    public b(n nVar, k kVar, String str, Object obj, Object[] objArr) {
        this.f3047d = nVar;
        this.f3048e = kVar;
        this.f3049f = str;
        this.f3050g = obj;
        this.f3051h = objArr;
    }

    @Override // J.A0
    public final void a() {
        b();
    }

    public final void b() {
        String strC;
        k kVar = this.f3048e;
        if (this.f3052i != null) {
            throw new IllegalArgumentException(("entry(" + this.f3052i + ") is not null").toString());
        }
        if (kVar != null) {
            z zVar = this.f3053j;
            Object objA = zVar.a();
            if (objA == null || kVar.a(objA)) {
                this.f3052i = kVar.d(this.f3049f, zVar);
                return;
            }
            if (objA instanceof q) {
                q qVar = (q) objA;
                if (qVar.c() == W.f1972f || qVar.c() == W.f1975i || qVar.c() == W.f1973g) {
                    strC = "MutableState containing " + qVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strC = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strC = p3.l.C(objA);
            }
            throw new IllegalArgumentException(strC);
        }
    }

    @Override // J.A0
    public final void c() {
        C0091h c0091h = this.f3052i;
        if (c0091h != null) {
            c0091h.A();
        }
    }

    @Override // J.A0
    public final void d() {
        C0091h c0091h = this.f3052i;
        if (c0091h != null) {
            c0091h.A();
        }
    }
}
