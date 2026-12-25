package p057p;

import A.A;
import A.J;
import D2.e;
import J.C0103d;
import J.C0110g0;
import J.G;
import S.o;
import androidx.media3.common.util.Log;
import p064q2.y;
import p065r.C0732q;
import p065r.InterfaceC0729o0;
import p068s.i;
import p083v2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class C0 implements InterfaceC0729o0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final A f9742i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0110g0 f9743a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9747e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0110g0 f9744b = C0103d.M(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f9745c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0110g0 f9746d = C0103d.M(Log.LOG_LEVEL_OFF);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0732q f9748f = new C0732q(new J(23, this));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G f9749g = C0103d.F(new B0(this, 1));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G f9750h = C0103d.F(new B0(this, 0));

    static {
        A0 a3 = A0.f9733e;
        r rVar = r.f9950i;
        A a4 = o.f3082a;
        f9742i = new A(a3, rVar, 7);
    }

    public C0(int i4) {
        this.f9743a = C0103d.M(i4);
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean a() {
        return ((Boolean) this.f9750h.getValue()).booleanValue();
    }

    @Override // p065r.InterfaceC0729o0
    public final Object b(j0 j0Var, e eVar, c cVar) {
        Object objB = this.f9748f.b(j0Var, eVar, cVar);
        return objB == a.f12117d ? objB : y.f10150a;
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean c() {
        return this.f9748f.c();
    }

    @Override // p065r.InterfaceC0729o0
    public final boolean d() {
        return ((Boolean) this.f9749g.getValue()).booleanValue();
    }

    @Override // p065r.InterfaceC0729o0
    public final float e(float f4) {
        return this.f9748f.e(f4);
    }
}
