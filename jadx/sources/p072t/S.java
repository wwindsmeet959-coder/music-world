package p072t;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p013d1.A;
import p013d1.InterfaceC0552e;
import p013d1.K;
import p013d1.N;

/* JADX INFO: loaded from: classes.dex */
public final class S implements Runnable, InterfaceC0552e, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WindowInsets f10803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m0 f10805f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10806g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10807h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N f10808i;

    public S(m0 m0Var) {
        this.f10804e = !m0Var.f10901r ? 1 : 0;
        this.f10805f = m0Var;
    }

    public final N a(View view, N n4) {
        this.f10808i = n4;
        m0 m0Var = this.f10805f;
        m0Var.getClass();
        K k4 = n4.f7516a;
        m0Var.f10899p.f(AbstractC0778b.k(k4.f(8)));
        if (this.f10806g) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f10807h) {
            m0Var.f10900q.f(AbstractC0778b.k(k4.f(8)));
            m0.a(m0Var, n4);
        }
        return m0Var.f10901r ? N.f7515b : n4;
    }

    public final void b(A a3) {
        this.f10806g = false;
        this.f10807h = false;
        N n4 = this.f10808i;
        if (a3.f7489a.a() != 0 && n4 != null) {
            m0 m0Var = this.f10805f;
            m0Var.getClass();
            K k4 = n4.f7516a;
            m0Var.f10900q.f(AbstractC0778b.k(k4.f(8)));
            m0Var.f10899p.f(AbstractC0778b.k(k4.f(8)));
            m0.a(m0Var, n4);
        }
        this.f10808i = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f10806g) {
            this.f10806g = false;
            this.f10807h = false;
            N n4 = this.f10808i;
            if (n4 != null) {
                m0 m0Var = this.f10805f;
                m0Var.getClass();
                m0Var.f10900q.f(AbstractC0778b.k(n4.f7516a.f(8)));
                m0.a(m0Var, n4);
                this.f10808i = null;
            }
        }
    }
}
