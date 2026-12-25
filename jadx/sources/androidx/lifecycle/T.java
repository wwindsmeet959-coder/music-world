package androidx.lifecycle;

import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p070s1.b f6224a = new p070s1.b();

    @p064q2.c
    public void a(Closeable closeable) {
        E2.l.e("closeable", closeable);
        p070s1.b bVar = this.f6224a;
        if (bVar != null) {
            if (bVar.f10701d) {
                p070s1.b.a(closeable);
                return;
            }
            synchronized (bVar.f10698a) {
                bVar.f10700c.add(closeable);
            }
        }
    }

    public final void b(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        E2.l.e("key", str);
        E2.l.e("closeable", autoCloseable);
        p070s1.b bVar = this.f6224a;
        if (bVar != null) {
            if (bVar.f10701d) {
                p070s1.b.a(autoCloseable);
                return;
            }
            synchronized (bVar.f10698a) {
                autoCloseable2 = (AutoCloseable) bVar.f10699b.put(str, autoCloseable);
            }
            p070s1.b.a(autoCloseable2);
        }
    }

    public final void c() {
        p070s1.b bVar = this.f6224a;
        if (bVar != null && !bVar.f10701d) {
            bVar.f10701d = true;
            synchronized (bVar.f10698a) {
                try {
                    Iterator it = bVar.f10699b.values().iterator();
                    while (it.hasNext()) {
                        p070s1.b.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = bVar.f10700c.iterator();
                    while (it2.hasNext()) {
                        p070s1.b.a((AutoCloseable) it2.next());
                    }
                    bVar.f10700c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        e();
    }

    public final <T extends AutoCloseable> T d(String str) {
        T t4;
        E2.l.e("key", str);
        p070s1.b bVar = this.f6224a;
        if (bVar == null) {
            return null;
        }
        synchronized (bVar.f10698a) {
            t4 = (T) bVar.f10699b.get(str);
        }
        return t4;
    }

    public void e() {
    }
}
