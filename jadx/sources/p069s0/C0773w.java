package p069s0;

import D2.c;
import java.util.Map;
import p077u0.C0819s;
import p077u0.C0820t;

/* JADX INFO: renamed from: s0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0773w implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f10682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0774x f10683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f10684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f10685f;

    public C0773w(int i4, int i5, Map map, C0774x c0774x, D d4, c cVar) {
        this.f10680a = i4;
        this.f10681b = i5;
        this.f10682c = map;
        this.f10683d = c0774x;
        this.f10684e = d4;
        this.f10685f = cVar;
    }

    @Override // p069s0.I
    public final int d() {
        return this.f10681b;
    }

    @Override // p069s0.I
    public final int k() {
        return this.f10680a;
    }

    @Override // p069s0.I
    public final Map l() {
        return this.f10682c;
    }

    @Override // p069s0.I
    public final void m() {
        C0819s c0819s;
        boolean zW = this.f10683d.w();
        c cVar = this.f10685f;
        D d4 = this.f10684e;
        if (!zW || (c0819s = ((C0820t) d4.f10597d.f11148y.f2107c).f11373N) == null) {
            cVar.invoke(((C0820t) d4.f10597d.f11148y.f2107c).f11236l);
        } else {
            cVar.invoke(c0819s.f11236l);
        }
    }

    @Override // p069s0.I
    public final c n() {
        return null;
    }
}
