package p080v;

import p079u2.k;
import w2.c;

/* JADX INFO: renamed from: v.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0842c extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f11597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0843d f11599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11600g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0842c(C0843d c0843d, c cVar) {
        super(cVar);
        this.f11599f = c0843d;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f11598e = obj;
        this.f11600g |= Integer.MIN_VALUE;
        return this.f11599f.f(this);
    }
}
