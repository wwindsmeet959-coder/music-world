package I1;

import E2.l;
import java.util.ArrayList;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1790d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c() {
        this.f1788b = new Object();
        this.f1789c = new ArrayList();
        this.f1790d = new ArrayList();
        this.f1787a = true;
    }

    public void a(boolean z3) {
        h hVar = (h) this.f1790d;
        synchronized (hVar) {
            try {
                if (this.f1787a) {
                    throw new IllegalStateException("editor is closed");
                }
                if (l.a(((d) this.f1788b).f1797g, this)) {
                    h.b(hVar, this, z3);
                }
                this.f1787a = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public z b(int i4) {
        z zVar;
        h hVar = (h) this.f1790d;
        synchronized (hVar) {
            if (this.f1787a) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.f1789c)[i4] = true;
            Object obj = ((d) this.f1788b).f1794d.get(i4);
            f fVar = hVar.f1821s;
            z zVar2 = (z) obj;
            if (!fVar.e(zVar2)) {
                S1.e.a(fVar.j(zVar2));
            }
            zVar = (z) obj;
        }
        return zVar;
    }

    public int[] c() {
        synchronized (this) {
            try {
                if (!this.f1787a) {
                    return null;
                }
                long[] jArr = (long[]) this.f1788b;
                int length = jArr.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length) {
                    int i6 = i5 + 1;
                    int i7 = 1;
                    boolean z3 = jArr[i4] > 0;
                    boolean[] zArr = (boolean[]) this.f1789c;
                    if (z3 != zArr[i5]) {
                        int[] iArr = (int[]) this.f1790d;
                        if (!z3) {
                            i7 = 2;
                        }
                        iArr[i5] = i7;
                    } else {
                        ((int[]) this.f1790d)[i5] = 0;
                    }
                    zArr[i5] = z3;
                    i4++;
                    i5 = i6;
                }
                this.f1787a = false;
                return (int[]) ((int[]) this.f1790d).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public c(int i4) {
        this.f1788b = new long[i4];
        this.f1789c = new boolean[i4];
        this.f1790d = new int[i4];
    }

    public c(h hVar, d dVar) {
        this.f1790d = hVar;
        this.f1788b = dVar;
        hVar.getClass();
        this.f1789c = new boolean[2];
    }
}
