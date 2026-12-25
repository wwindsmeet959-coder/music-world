package p013d1;

import X0.c;

/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f7496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c[] f7497b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public E() {
        this(new N());
    }

    public final void a() {
        c[] cVarArr = this.f7497b;
        if (cVarArr != null) {
            c cVarF = cVarArr[0];
            c cVarF2 = cVarArr[1];
            N n4 = this.f7496a;
            if (cVarF2 == null) {
                cVarF2 = n4.f7516a.f(2);
            }
            if (cVarF == null) {
                cVarF = n4.f7516a.f(1);
            }
            f(c.a(cVarF, cVarF2));
            c cVar = this.f7497b[L.m(16)];
            if (cVar != null) {
                e(cVar);
            }
            c cVar2 = this.f7497b[L.m(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            c cVar3 = this.f7497b[L.m(64)];
            if (cVar3 != null) {
                g(cVar3);
            }
        }
    }

    public abstract N b();

    public void c(int i4, c cVar) {
        if (this.f7497b == null) {
            this.f7497b = new c[9];
        }
        for (int i5 = 1; i5 <= 256; i5 <<= 1) {
            if ((i4 & i5) != 0) {
                this.f7497b[L.m(i5)] = cVar;
            }
        }
    }

    public void d(c cVar) {
    }

    public void e(c cVar) {
    }

    public abstract void f(c cVar);

    public void g(c cVar) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public E(N n4) {
        this.f7496a = n4;
    }
}
