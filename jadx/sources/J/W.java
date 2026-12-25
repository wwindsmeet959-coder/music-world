package J;

/* JADX INFO: loaded from: classes.dex */
public final class W implements p079u2.h, M0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ W f1971e = new W(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final W f1972f = new W(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final W f1973g = new W(2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final W f1974h = new W(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final W f1975i = new W(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1976d;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [J.W.<clinit>():void] */
    public /* synthetic */ W(int i4) {
        this.f1976d = i4;
    }

    public static final void b(W w3) {
        T2.Q q4;
        M.b bVar;
        P.b bVar2;
        T2.Q q5 = C0147z0.f2177v;
        do {
            q4 = C0147z0.f2177v;
            bVar = (M.b) q4.getValue();
            bVar2 = (P.b) bVar;
            O.c cVarA = bVar2.f2754f;
            P.a aVar = (P.a) cVarA.get(w3);
            if (aVar != null) {
                int iHashCode = w3 != null ? w3.hashCode() : 0;
                O.m mVar = cVarA.f2654d;
                O.m mVarV = mVar.v(iHashCode, w3, 0);
                if (mVar != mVarV) {
                    cVarA = mVarV == null ? O.c.f2653f : new O.c(mVarV, cVarA.f2655e - 1);
                }
                Q.b bVar3 = Q.b.f2890a;
                Object obj = aVar.f2749a;
                boolean z3 = obj != bVar3;
                Object obj2 = aVar.f2750b;
                if (z3) {
                    Object obj3 = cVarA.get(obj);
                    E2.l.b(obj3);
                    cVarA = cVarA.a(obj, new P.a(((P.a) obj3).f2749a, obj2));
                }
                if (obj2 != bVar3) {
                    Object obj4 = cVarA.get(obj2);
                    E2.l.b(obj4);
                    cVarA = cVarA.a(obj2, new P.a(obj, ((P.a) obj4).f2750b));
                }
                Object obj5 = obj != bVar3 ? bVar2.f2752d : obj2;
                if (obj2 != bVar3) {
                    obj = bVar2.f2753e;
                }
                bVar2 = new P.b(obj5, obj, cVarA);
            }
            if (bVar == bVar2) {
                return;
            }
        } while (!q4.h(bVar, bVar2));
    }

    @Override // J.M0
    public boolean a(Object obj, Object obj2) {
        switch (this.f1976d) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return E2.l.a(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f1976d) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
        }
    }
}
