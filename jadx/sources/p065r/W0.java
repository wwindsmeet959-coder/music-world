package p065r;

import D2.a;
import p064q2.e;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class W0 extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Y0 f10345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f10346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f10347f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f10348g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f10349h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Y0 f10350i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10351j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(Y0 y3, c cVar) {
        super(cVar);
        this.f10350i = y3;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f10349h = obj;
        this.f10351j |= Integer.MIN_VALUE;
        return this.f10350i.a(null, null, this);
    }
}
