package p081v0;

import A.z;
import I0.C0091h;
import S.k;
import S.l;

/* JADX INFO: renamed from: v0.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0877i0 implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0879j0 f11929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f11930b;

    public C0877i0(l lVar, C0879j0 c0879j0) {
        this.f11929a = c0879j0;
        this.f11930b = lVar;
    }

    @Override // S.k
    public final boolean a(Object obj) {
        return this.f11930b.a(obj);
    }

    @Override // S.k
    public final Object b(String str) {
        return this.f11930b.b(str);
    }

    @Override // S.k
    public final C0091h d(String str, z zVar) {
        return this.f11930b.d(str, zVar);
    }
}
