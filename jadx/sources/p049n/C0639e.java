package p049n;

import D2.a;
import E2.m;
import p053o.h0;

/* JADX INFO: renamed from: n.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0639e extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f9042f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0639e(h0 h0Var, int i4) {
        super(0);
        this.f9041e = i4;
        this.f9042f = h0Var;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f9041e) {
            case 0:
                h0 h0Var = this.f9042f;
                Object objC = h0Var.c();
                l lVar = l.f9064f;
                return Boolean.valueOf(objC == lVar && h0Var.f9349d.getValue() == lVar);
            default:
                return Long.valueOf(this.f9042f.b());
        }
    }
}
