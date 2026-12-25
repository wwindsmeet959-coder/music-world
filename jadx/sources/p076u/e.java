package p076u;

import J.C0110g0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f10975a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u.w.<init>(int, int):void] */
    public /* synthetic */ e(w wVar) {
        this.f10975a = wVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    public float a(int i4) {
        Object obj;
        w wVar = this.f10975a;
        o oVarG = wVar.g();
        if (oVarG.f11046j.isEmpty()) {
            return 0.0f;
        }
        ?? r4 = oVarG.f11046j;
        int size = r4.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = r4.get(i5);
            if (((p) obj).f11054a == i4) {
                break;
            }
            i5++;
        }
        p pVar = (p) obj;
        if (pVar != null) {
            return pVar.f11066m;
        }
        int size2 = r4.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size2; i7++) {
            i6 += ((p) r4.get(i7)).f11067n;
        }
        return ((i4 - b()) * ((i6 / r4.size()) + oVarG.f11052p)) - ((C0110g0) wVar.f11091d.f898c).f();
    }

    public int b() {
        return ((C0110g0) this.f10975a.f11091d.f897b).f();
    }
}
