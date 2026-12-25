package k3;

import E2.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import p016e1.f;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f8676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f8679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f8680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8681f;

    public c(e eVar, String str) {
        l.e("taskRunner", eVar);
        l.e("name", str);
        this.f8676a = eVar;
        this.f8677b = str;
        this.f8680e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = i3.b.f8574a;
        synchronized (this.f8676a) {
            if (b()) {
                this.f8676a.d(this);
            }
        }
    }

    public final boolean b() {
        a aVar = this.f8679d;
        if (aVar != null && aVar.f8671b) {
            this.f8681f = true;
        }
        ArrayList arrayList = this.f8680e;
        boolean z3 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((a) arrayList.get(size)).f8671b) {
                a aVar2 = (a) arrayList.get(size);
                if (e.f8685i.isLoggable(Level.FINE)) {
                    f.e(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z3 = true;
            }
        }
        return z3;
    }

    public final void c(a aVar, long j4) {
        l.e("task", aVar);
        synchronized (this.f8676a) {
            if (!this.f8678c) {
                if (d(aVar, j4, false)) {
                    this.f8676a.d(this);
                }
            } else if (aVar.f8671b) {
                if (e.f8685i.isLoggable(Level.FINE)) {
                    f.e(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.f8685i.isLoggable(Level.FINE)) {
                    f.e(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean d(a aVar, long j4, boolean z3) {
        l.e("task", aVar);
        c cVar = aVar.f8672c;
        if (cVar != this) {
            if (cVar != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            aVar.f8672c = this;
        }
        d dVar = this.f8676a.f8686a;
        long jNanoTime = System.nanoTime();
        long j5 = jNanoTime + j4;
        ArrayList arrayList = this.f8680e;
        int iIndexOf = arrayList.indexOf(aVar);
        if (iIndexOf != -1) {
            if (aVar.f8673d <= j5) {
                if (e.f8685i.isLoggable(Level.FINE)) {
                    f.e(aVar, this, "already scheduled");
                }
                return false;
            }
            arrayList.remove(iIndexOf);
        }
        aVar.f8673d = j5;
        if (e.f8685i.isLoggable(Level.FINE)) {
            f.e(aVar, this, z3 ? "run again after ".concat(f.i(j5 - jNanoTime)) : "scheduled after ".concat(f.i(j5 - jNanoTime)));
        }
        Iterator it = arrayList.iterator();
        int size = 0;
        while (true) {
            if (!it.hasNext()) {
                size = -1;
                break;
            }
            if (((a) it.next()).f8673d - jNanoTime > j4) {
                break;
            }
            size++;
        }
        if (size == -1) {
            size = arrayList.size();
        }
        arrayList.add(size, aVar);
        return size == 0;
    }

    public final void e() {
        byte[] bArr = i3.b.f8574a;
        synchronized (this.f8676a) {
            this.f8678c = true;
            if (b()) {
                this.f8676a.d(this);
            }
        }
    }

    public final String toString() {
        return this.f8677b;
    }
}
