package p049n;

import D2.a;
import D2.c;
import E2.m;
import p009c0.M;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class p extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f9075f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a aVar, boolean z3) {
        super(1);
        this.f9074e = z3;
        this.f9075f = aVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        ((M) obj).e(!this.f9074e && ((Boolean) this.f9075f.a()).booleanValue());
        return y.f10150a;
    }
}
