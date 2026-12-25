package p079u2;

import D2.e;
import p018f.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f11427d;

    public a(h hVar) {
        this.f11427d = hVar;
    }

    @Override // p079u2.i
    public final Object A(Object obj, e eVar) {
        return eVar.invoke(obj, this);
    }

    @Override // p079u2.i
    public g f(h hVar) {
        return b.i(this, hVar);
    }

    @Override // p079u2.g
    public final h getKey() {
        return this.f11427d;
    }

    @Override // p079u2.i
    public i k(h hVar) {
        return b.k(this, hVar);
    }

    @Override // p079u2.i
    public final i z(i iVar) {
        return b.n(this, iVar);
    }
}
