package m3;

import E2.l;
import F.F;
import h3.p;
import h3.u;
import h3.w;
import java.util.ArrayList;
import l3.h;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f9011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f9014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f9015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9019i;

    public f(h hVar, ArrayList arrayList, int i4, F f4, u uVar, int i5, int i6, int i7) {
        l.e("call", hVar);
        l.e("request", uVar);
        this.f9011a = hVar;
        this.f9012b = arrayList;
        this.f9013c = i4;
        this.f9014d = f4;
        this.f9015e = uVar;
        this.f9016f = i5;
        this.f9017g = i6;
        this.f9018h = i7;
    }

    public static f a(f fVar, int i4, F f4, u uVar, int i5) {
        if ((i5 & 1) != 0) {
            i4 = fVar.f9013c;
        }
        int i6 = i4;
        if ((i5 & 2) != 0) {
            f4 = fVar.f9014d;
        }
        F f5 = f4;
        if ((i5 & 4) != 0) {
            uVar = fVar.f9015e;
        }
        u uVar2 = uVar;
        int i7 = fVar.f9016f;
        int i8 = fVar.f9017g;
        int i9 = fVar.f9018h;
        fVar.getClass();
        l.e("request", uVar2);
        return new f(fVar.f9011a, fVar.f9012b, i6, f5, uVar2, i7, i8, i9);
    }

    public final w b(u uVar) {
        l.e("request", uVar);
        ArrayList arrayList = this.f9012b;
        int size = arrayList.size();
        int i4 = this.f9013c;
        if (i4 >= size) {
            throw new IllegalStateException("Check failed.");
        }
        this.f9019i++;
        F f4 = this.f9014d;
        if (f4 != null) {
            if (!((l3.d) f4.f898c).b(uVar.f8330a)) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i4 - 1) + " must retain the same host and port").toString());
            }
            if (this.f9019i != 1) {
                throw new IllegalStateException(("network interceptor " + arrayList.get(i4 - 1) + " must call proceed() exactly once").toString());
            }
        }
        int i5 = i4 + 1;
        f fVarA = a(this, i5, null, uVar, 58);
        p pVar = (p) arrayList.get(i4);
        w wVarA = pVar.a(fVarA);
        if (wVarA == null) {
            throw new NullPointerException("interceptor " + pVar + " returned null");
        }
        if (f4 != null && i5 < arrayList.size() && fVarA.f9019i != 1) {
            throw new IllegalStateException(("network interceptor " + pVar + " must call proceed() exactly once").toString());
        }
        if (wVarA.f8355j != null) {
            return wVarA;
        }
        throw new IllegalStateException(("interceptor " + pVar + " returned a response with no body").toString());
    }
}
