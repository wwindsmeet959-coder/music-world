package p065r;

import D2.c;
import D2.e;
import D2.f;
import E2.m;
import Q2.InterfaceC0178w;
import p018f.b;
import p054o0.C;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class F0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f10226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C f10227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f10228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f10229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ W f10230i;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.f */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.c */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public F0(C c4, f fVar, c cVar, W w3, d dVar) {
        super(2, dVar);
        this.f10227f = c4;
        this.f10228g = (i) fVar;
        this.f10229h = (m) cVar;
        this.f10230i = w3;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [D2.f, w2.i] */
    /* JADX WARN: Type inference failed for: r3v0, types: [D2.c, E2.m] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        ?? r4 = this.f10229h;
        W w3 = this.f10230i;
        F0 f4 = new F0(this.f10227f, this.f10228g, r4, w3, dVar);
        f4.f10226e = obj;
        return f4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((F0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [D2.f, w2.i] */
    /* JADX WARN: Type inference failed for: r6v0, types: [D2.c, E2.m] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f10225d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            E0 e4 = new E0((InterfaceC0178w) this.f10226e, this.f10228g, this.f10229h, this.f10230i, null);
            this.f10225d = 1;
            if (b.d(this.f10227f, e4, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return y.f10150a;
    }
}
