package U2;

import androidx.media3.common.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d[] f3602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f3605g;

    public final d a() {
        d dVarB;
        z zVar;
        synchronized (this) {
            try {
                d[] dVarArrC = this.f3602d;
                if (dVarArrC == null) {
                    dVarArrC = c();
                    this.f3602d = dVarArrC;
                } else if (this.f3603e >= dVarArrC.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrC, dVarArrC.length * 2);
                    E2.l.d("copyOf(...)", objArrCopyOf);
                    this.f3602d = (d[]) objArrCopyOf;
                    dVarArrC = (d[]) objArrCopyOf;
                }
                int i4 = this.f3604f;
                do {
                    dVarB = dVarArrC[i4];
                    if (dVarB == null) {
                        dVarB = b();
                        dVarArrC[i4] = dVarB;
                    }
                    i4++;
                    if (i4 >= dVarArrC.length) {
                        i4 = 0;
                    }
                } while (!dVarB.a(this));
                this.f3604f = i4;
                this.f3603e++;
                zVar = this.f3605g;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zVar != null) {
            zVar.v(1);
        }
        return dVarB;
    }

    public abstract d b();

    public abstract d[] c();

    public final void d(d dVar) {
        z zVar;
        int i4;
        p079u2.d[] dVarArrB;
        synchronized (this) {
            try {
                int i5 = this.f3603e - 1;
                this.f3603e = i5;
                zVar = this.f3605g;
                if (i5 == 0) {
                    this.f3604f = 0;
                }
                E2.l.c("null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>", dVar);
                dVarArrB = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (p079u2.d dVar2 : dVarArrB) {
            if (dVar2 != null) {
                dVar2.resumeWith(p064q2.y.f10150a);
            }
        }
        if (zVar != null) {
            zVar.v(-1);
        }
    }

    public final z f() {
        z zVar;
        synchronized (this) {
            zVar = this.f3605g;
            if (zVar == null) {
                int i4 = this.f3603e;
                zVar = new z(1, Log.LOG_LEVEL_OFF, S2.a.f3184e);
                zVar.j(Integer.valueOf(i4));
                this.f3605g = zVar;
            }
        }
        return zVar;
    }
}
