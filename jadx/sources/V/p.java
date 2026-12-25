package V;

import J.V;
import Q2.AbstractC0180y;
import Q2.C0175t;
import Q2.InterfaceC0178w;
import Q2.X;
import p057p.H;
import p077u0.AbstractC0807f;
import p077u0.InterfaceC0814m;
import p077u0.Z;
import p077u0.c0;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public abstract class p implements InterfaceC0814m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public V2.c f3690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3691f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f3693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f3694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c0 f3695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Z f3696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3701p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f3689d = this;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3692g = -1;

    public void A0() {
    }

    public void B0() {
    }

    public void C0() {
    }

    public void D0() {
        if (this.f3701p) {
            C0();
        } else {
            p013d1.r.r("reset() called on an unattached node");
            throw null;
        }
    }

    public void E0() {
        if (!this.f3701p) {
            p013d1.r.r("Must run markAsAttached() prior to runAttachLifecycle");
            throw null;
        }
        if (!this.f3699n) {
            p013d1.r.r("Must run runAttachLifecycle() only once after markAsAttached()");
            throw null;
        }
        this.f3699n = false;
        A0();
        this.f3700o = true;
    }

    public void F0() {
        if (!this.f3701p) {
            p013d1.r.r("node detached multiple times");
            throw null;
        }
        if (this.f3696k == null) {
            p013d1.r.r("detach invoked on a node without a coordinator");
            throw null;
        }
        if (!this.f3700o) {
            p013d1.r.r("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            throw null;
        }
        this.f3700o = false;
        B0();
    }

    public void G0(p pVar) {
        this.f3689d = pVar;
    }

    public void H0(Z z3) {
        this.f3696k = z3;
    }

    public final InterfaceC0178w w0() {
        V2.c cVar = this.f3690e;
        if (cVar != null) {
            return cVar;
        }
        V2.c cVarA = AbstractC0180y.a(((C0897t) AbstractC0807f.w(this)).getCoroutineContext().z(new Q2.Z((X) ((C0897t) AbstractC0807f.w(this)).getCoroutineContext().f(C0175t.f2992e))));
        this.f3690e = cVarA;
        return cVarA;
    }

    public boolean x0() {
        return !(this instanceof H);
    }

    public void y0() {
        if (this.f3701p) {
            p013d1.r.r("node attached multiple times");
            throw null;
        }
        if (this.f3696k == null) {
            p013d1.r.r("attach invoked on a node without a coordinator");
            throw null;
        }
        this.f3701p = true;
        this.f3699n = true;
    }

    public void z0() {
        if (!this.f3701p) {
            p013d1.r.r("Cannot detach a node that is not attached");
            throw null;
        }
        if (this.f3699n) {
            p013d1.r.r("Must run runAttachLifecycle() before markAsDetached()");
            throw null;
        }
        if (this.f3700o) {
            p013d1.r.r("Must run runDetachLifecycle() before markAsDetached()");
            throw null;
        }
        this.f3701p = false;
        V2.c cVar = this.f3690e;
        if (cVar != null) {
            AbstractC0180y.c(cVar, new V("The Modifier.Node was detached", 2));
            this.f3690e = null;
        }
    }
}
