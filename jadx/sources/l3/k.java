package l3;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import p3.n;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k3.c f8914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k3.b f8915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f8916d;

    public k(k3.e eVar, TimeUnit timeUnit) {
        E2.l.e("taskRunner", eVar);
        this.f8913a = timeUnit.toNanos(5L);
        this.f8914b = eVar.e();
        this.f8915c = new k3.b(this, B.j.n(new StringBuilder(), i3.b.f8580g, " ConnectionPool"));
        this.f8916d = new ConcurrentLinkedQueue();
    }

    public final boolean a(h3.a aVar, h hVar, ArrayList arrayList, boolean z3) {
        E2.l.e("call", hVar);
        Iterator it = this.f8916d.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            j jVar = (j) it.next();
            E2.l.d("connection", jVar);
            synchronized (jVar) {
                if (z3) {
                    if (!(jVar.f8902g != null)) {
                        continue;
                    }
                }
                if (jVar.h(aVar, arrayList)) {
                    hVar.b(jVar);
                    return true;
                }
            }
        }
    }

    public final int b(j jVar, long j4) {
        byte[] bArr = i3.b.f8574a;
        ArrayList arrayList = jVar.f8911p;
        int i4 = 0;
        while (i4 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i4);
            if (reference.get() != null) {
                i4++;
            } else {
                String str = "A connection to " + jVar.f8897b.f8367a.f8177h + " was leaked. Did you forget to close a response body?";
                n nVar = n.f10053a;
                n.f10053a.j(str, ((f) reference).f8879a);
                arrayList.remove(i4);
                jVar.f8905j = true;
                if (arrayList.isEmpty()) {
                    jVar.f8912q = j4 - this.f8913a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
