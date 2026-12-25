package p081v0;

import J.C0136u;
import J.InterfaceC0129q;
import R.a;
import androidx.lifecycle.EnumC0420n;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.N;
import androidx.lifecycle.r;
import com.ar.music.app.R;
import p080v.M;

/* JADX INFO: loaded from: classes.dex */
public final class j1 implements InterfaceC0129q, r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0897t f11939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0136u f11940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public N f11942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f11943h = AbstractC0867d0.f11888a;

    public j1(C0897t c0897t, C0136u c0136u) {
        this.f11939d = c0897t;
        this.f11940e = c0136u;
    }

    public final void a() {
        if (!this.f11941f) {
            this.f11941f = true;
            this.f11939d.getView().setTag(R.id.wrapped_composition_tag, null);
            N n4 = this.f11942g;
            if (n4 != null) {
                n4.i(this);
            }
        }
        this.f11940e.l();
    }

    public final void d(a aVar) {
        this.f11939d.setOnViewTreeOwnersAvailable(new M(this, aVar, 7));
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        if (enumC0420n == EnumC0420n.ON_DESTROY) {
            a();
        } else {
            if (enumC0420n != EnumC0420n.ON_CREATE || this.f11941f) {
                return;
            }
            d(this.f11943h);
        }
    }
}
