package R2;

import B.j;
import E2.l;
import Q2.AbstractC0174s;
import Q2.C;
import Q2.C0164h;
import Q2.C0175t;
import Q2.F;
import Q2.X;
import V2.n;
import android.os.Handler;
import android.os.Looper;
import com.google.common.util.concurrent.u;
import java.util.concurrent.CancellationException;
import p079u2.i;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC0174s implements C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f3036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f3039i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(Handler handler, String str, boolean z3) {
        this.f3036f = handler;
        this.f3037g = str;
        this.f3038h = z3;
        this.f3039i = z3 ? this : new d(handler, str, true);
    }

    @Override // Q2.AbstractC0174s
    public final void R(i iVar, Runnable runnable) {
        if (this.f3036f.post(runnable)) {
            return;
        }
        V(iVar, runnable);
    }

    @Override // Q2.AbstractC0174s
    public final boolean T(i iVar) {
        return (this.f3038h && l.a(Looper.myLooper(), this.f3036f.getLooper())) ? false : true;
    }

    public final void V(i iVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        X x3 = (X) iVar.f(C0175t.f2992e);
        if (x3 != null) {
            x3.b(cancellationException);
        }
        X2.e eVar = F.f2914a;
        X2.d.f5281f.R(iVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f3036f == this.f3036f && dVar.f3038h == this.f3038h) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f3036f) ^ (this.f3038h ? 1231 : 1237);
    }

    @Override // Q2.C
    public final void n(long j4, C0164h c0164h) {
        u uVar = new u(c0164h, this, 2);
        if (j4 > 4611686018427387903L) {
            j4 = 4611686018427387903L;
        }
        if (this.f3036f.postDelayed(uVar, j4)) {
            c0164h.t(new c(this, uVar, 0));
        } else {
            V(c0164h.f2967h, uVar);
        }
    }

    @Override // Q2.AbstractC0174s
    public final String toString() {
        d dVar;
        String str;
        X2.e eVar = F.f2914a;
        d dVar2 = n.f5124a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.f3039i;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f3037g;
        if (string == null) {
            string = this.f3036f.toString();
        }
        return this.f3038h ? j.i(string, ".immediate") : string;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
