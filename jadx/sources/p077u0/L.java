package p077u0;

import D2.c;
import java.util.Map;
import p069s0.I;

/* JADX INFO: loaded from: classes.dex */
public final class L implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f11229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f11230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N f11231e;

    public L(int i4, int i5, Map map, c cVar, N n4) {
        this.f11227a = i4;
        this.f11228b = i5;
        this.f11229c = map;
        this.f11230d = cVar;
        this.f11231e = n4;
    }

    @Override // p069s0.I
    public final int d() {
        return this.f11228b;
    }

    @Override // p069s0.I
    public final int k() {
        return this.f11227a;
    }

    @Override // p069s0.I
    public final Map l() {
        return this.f11229c;
    }

    @Override // p069s0.I
    public final void m() {
        this.f11230d.invoke(this.f11231e.f11236l);
    }

    @Override // p069s0.I
    public final c n() {
        return null;
    }
}
