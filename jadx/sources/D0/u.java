package D0;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f712b = 0;

    static {
        P0.n[] nVarArr = P0.m.f2775b;
        f711a = P0.m.f2776c;
    }

    public static final t a(t tVar, int i4, int i5, long j4, O0.n nVar, v vVar, O0.e eVar, int i6, int i7, O0.o oVar) {
        long j5;
        int i8 = i4;
        int i9 = i5;
        O0.n nVar2 = nVar;
        v vVar2 = vVar;
        O0.e eVar2 = eVar;
        int i10 = i6;
        int i11 = i7;
        O0.o oVar2 = oVar;
        if (O0.g.a(i4, Integer.MIN_VALUE) || O0.g.a(i4, tVar.f702a)) {
            if (p3.l.U(j4)) {
                j5 = j4;
            } else {
                j5 = j4;
                if (P0.m.a(j5, tVar.f704c)) {
                }
            }
            if ((nVar2 == null || nVar2.equals(tVar.f705d)) && ((O0.i.a(i9, Integer.MIN_VALUE) || O0.i.a(i9, tVar.f703b)) && ((vVar2 == null || vVar2.equals(tVar.f706e)) && ((eVar2 == null || eVar2.equals(tVar.f707f)) && ((i10 == 0 || i10 == tVar.f708g) && ((android.support.v4.media.session.b.J(i11, Integer.MIN_VALUE) || android.support.v4.media.session.b.J(i11, tVar.f709h)) && (oVar2 == null || oVar2.equals(tVar.f710i)))))))) {
                return tVar;
            }
        } else {
            j5 = j4;
        }
        long j6 = p3.l.U(j4) ? tVar.f704c : j5;
        if (nVar2 == null) {
            nVar2 = tVar.f705d;
        }
        if (O0.g.a(i4, Integer.MIN_VALUE)) {
            i8 = tVar.f702a;
        }
        if (O0.i.a(i9, Integer.MIN_VALUE)) {
            i9 = tVar.f703b;
        }
        v vVar3 = tVar.f706e;
        if (vVar3 != null && vVar2 == null) {
            vVar2 = vVar3;
        }
        if (eVar2 == null) {
            eVar2 = tVar.f707f;
        }
        if (i10 == 0) {
            i10 = tVar.f708g;
        }
        if (android.support.v4.media.session.b.J(i11, Integer.MIN_VALUE)) {
            i11 = tVar.f709h;
        }
        if (oVar2 == null) {
            oVar2 = tVar.f710i;
        }
        return new t(i8, i9, j6, nVar2, vVar2, eVar2, i10, i11, oVar2);
    }
}
