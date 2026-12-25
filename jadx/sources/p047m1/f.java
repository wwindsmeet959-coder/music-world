package p047m1;

import L0.h;
import L0.k;
import java.util.ArrayList;
import java.util.List;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f8960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8961e;

    public f(List list, int i4, Throwable th) {
        l.w("initCallbacks cannot be null", list);
        this.f8960d = new ArrayList(list);
        this.f8961e = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f8960d;
        int size = arrayList.size();
        int i4 = 0;
        if (this.f8961e != 1) {
            while (i4 < size) {
                ((h) arrayList.get(i4)).f2518b.f30e = k.f2521a;
                i4++;
            }
            return;
        }
        while (i4 < size) {
            h hVar = (h) arrayList.get(i4);
            hVar.f2517a.setValue(Boolean.TRUE);
            hVar.f2518b.f30e = new L0.l(true);
            i4++;
        }
    }
}
