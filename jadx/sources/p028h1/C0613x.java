package p028h1;

import G1.p;
import p079u2.d;
import w2.c;

/* JADX INFO: renamed from: h1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0613x extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f8160f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0613x(p pVar, d dVar) {
        super(dVar);
        this.f8160f = pVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8158d = obj;
        this.f8159e |= Integer.MIN_VALUE;
        return this.f8160f.emit(null, this);
    }
}
