package p076u;

import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class h extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f10979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f10980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f10981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f10982h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, int i4, Object obj, int i5) {
        super(2);
        this.f10979e = iVar;
        this.f10980f = i4;
        this.f10981g = obj;
        this.f10982h = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iZ = C0103d.Z(this.f10982h | 1);
        int i4 = this.f10980f;
        Object obj3 = this.f10981g;
        this.f10979e.a(i4, obj3, (C0127p) obj, iZ);
        return y.f10150a;
    }
}
