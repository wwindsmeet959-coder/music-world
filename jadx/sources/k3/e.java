package k3;

import B.j;
import E2.l;
import androidx.room.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f8684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Logger f8685i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8686a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8689d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8687b = 10000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8690e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f8691f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f8692g = new q(1, this);

    static {
        String str = i3.b.f8580g + " TaskRunner";
        l.e("name", str);
        f8684h = new e(new d(new i3.a(str, true)));
        Logger logger = Logger.getLogger(e.class.getName());
        l.d("getLogger(TaskRunner::class.java.name)", logger);
        f8685i = logger;
    }

    public e(d dVar) {
        this.f8686a = dVar;
    }

    public static final void a(e eVar, a aVar) {
        eVar.getClass();
        byte[] bArr = i3.b.f8574a;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(aVar.f8670a);
        try {
            long jA = aVar.a();
            synchronized (eVar) {
                eVar.b(aVar, jA);
            }
        } finally {
            synchronized (eVar) {
                eVar.b(aVar, -1L);
                threadCurrentThread.setName(name);
            }
        }
    }

    public final void b(a aVar, long j4) {
        byte[] bArr = i3.b.f8574a;
        c cVar = aVar.f8672c;
        l.b(cVar);
        if (cVar.f8679d != aVar) {
            throw new IllegalStateException("Check failed.");
        }
        boolean z3 = cVar.f8681f;
        cVar.f8681f = false;
        cVar.f8679d = null;
        this.f8690e.remove(cVar);
        if (j4 != -1 && !z3 && !cVar.f8678c) {
            cVar.d(aVar, j4, true);
        }
        if (cVar.f8680e.isEmpty()) {
            return;
        }
        this.f8691f.add(cVar);
    }

    public final a c() {
        boolean z3;
        this = this;
        byte[] bArr = i3.b.f8574a;
        while (true) {
            ArrayList arrayList = this.f8691f;
            if (arrayList.isEmpty()) {
                return null;
            }
            d dVar = this.f8686a;
            long jNanoTime = System.nanoTime();
            Iterator it = arrayList.iterator();
            long jMin = Long.MAX_VALUE;
            a aVar = null;
            while (true) {
                if (!it.hasNext()) {
                    z3 = false;
                    break;
                }
                a aVar2 = (a) ((c) it.next()).f8680e.get(0);
                long jMax = Math.max(0L, aVar2.f8673d - jNanoTime);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (aVar != null) {
                        z3 = true;
                        break;
                    }
                    aVar = aVar2;
                }
            }
            ArrayList arrayList2 = this.f8690e;
            if (aVar != null) {
                byte[] bArr2 = i3.b.f8574a;
                aVar.f8673d = -1L;
                c cVar = aVar.f8672c;
                l.b(cVar);
                cVar.f8680e.remove(aVar);
                arrayList.remove(cVar);
                cVar.f8679d = aVar;
                arrayList2.add(cVar);
                if (z3 || (!this.f8688c && !arrayList.isEmpty())) {
                    q qVar = this.f8692g;
                    l.e("runnable", qVar);
                    ((ThreadPoolExecutor) dVar.f8683e).execute(qVar);
                }
                return aVar;
            }
            if (this.f8688c) {
                if (jMin < this.f8689d - jNanoTime) {
                    notify();
                }
                return null;
            }
            this.f8688c = true;
            this.f8689d = jNanoTime + jMin;
            try {
                try {
                    long j4 = jMin / 1000000;
                    long j5 = jMin - (1000000 * j4);
                    if (j4 > 0 || jMin > 0) {
                        wait(j4, (int) j5);
                    }
                } catch (InterruptedException unused) {
                    for (int size = arrayList2.size() - 1; -1 < size; size--) {
                        ((c) arrayList2.get(size)).b();
                    }
                    int i4 = -1;
                    for (int size2 = arrayList.size() - 1; i4 < size2; size2--) {
                        c cVar2 = (c) arrayList.get(size2);
                        cVar2.b();
                        if (cVar2.f8680e.isEmpty()) {
                            arrayList.remove(size2);
                        }
                        i4 = -1;
                    }
                }
                this.f8688c = false;
            } catch (Throwable th) {
                this.f8688c = false;
                throw th;
            }
        }
    }

    public final void d(c cVar) {
        l.e("taskQueue", cVar);
        byte[] bArr = i3.b.f8574a;
        if (cVar.f8679d == null) {
            boolean zIsEmpty = cVar.f8680e.isEmpty();
            ArrayList arrayList = this.f8691f;
            if (zIsEmpty) {
                arrayList.remove(cVar);
            } else {
                l.e("<this>", arrayList);
                if (!arrayList.contains(cVar)) {
                    arrayList.add(cVar);
                }
            }
        }
        boolean z3 = this.f8688c;
        d dVar = this.f8686a;
        if (z3) {
            notify();
            return;
        }
        q qVar = this.f8692g;
        l.e("runnable", qVar);
        ((ThreadPoolExecutor) dVar.f8683e).execute(qVar);
    }

    public final c e() {
        int i4;
        synchronized (this) {
            i4 = this.f8687b;
            this.f8687b = i4 + 1;
        }
        return new c(this, j.g(i4, "Q"));
    }
}
