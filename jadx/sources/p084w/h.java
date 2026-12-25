package p084w;

import D2.a;
import D2.e;
import E2.m;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p064q2.y;
import p077u0.Z;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class h extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f12193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f12194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Z f12195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f12196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h3.e f12197h;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.a */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(i iVar, Z z3, a aVar, h3.e eVar, d dVar) {
        super(2, dVar);
        this.f12194e = iVar;
        this.f12195f = z3;
        this.f12196g = (m) aVar;
        this.f12197h = eVar;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [D2.a, E2.m] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        ?? r4 = this.f12196g;
        h3.e eVar = this.f12197h;
        h hVar = new h(this.f12194e, this.f12195f, r4, eVar, dVar);
        hVar.f12193d = obj;
        return hVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [D2.a, E2.m] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f12193d;
        Z z3 = this.f12195f;
        ?? r4 = this.f12196g;
        i iVar = this.f12194e;
        AbstractC0180y.q(interfaceC0178w, null, null, new f(iVar, z3, r4, null), 3);
        return AbstractC0180y.q(interfaceC0178w, null, null, new g(iVar, this.f12197h, null), 3);
    }
}
