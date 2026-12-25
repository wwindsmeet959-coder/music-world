package p081v0;

import B0.i;
import B0.n;
import java.util.List;
import p041l.l;
import p041l.s;
import p041l.t;

/* JADX INFO: loaded from: classes.dex */
public final class G0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f11748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f11749b;

    public G0(n nVar, s sVar) {
        this.f11748a = nVar.f295d;
        int[] iArr = l.f8755a;
        this.f11749b = new t();
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar2 = (n) listH.get(i4);
            if (sVar.b(nVar2.f298g)) {
                this.f11749b.a(nVar2.f298g);
            }
        }
    }
}
