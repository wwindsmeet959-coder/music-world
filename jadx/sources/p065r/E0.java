package p065r;

import D2.c;
import D2.e;
import D2.f;
import E2.m;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p054o0.A;
import p054o0.j;
import p054o0.s;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.h;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class E0 extends h implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0178w f10220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f10221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f10222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ W f10223j;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.f */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: D2.c */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public E0(InterfaceC0178w interfaceC0178w, f fVar, c cVar, W w3, d dVar) {
        super(2, dVar);
        this.f10220g = interfaceC0178w;
        this.f10221h = (i) fVar;
        this.f10222i = (m) cVar;
        this.f10223j = w3;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [D2.f, w2.i] */
    /* JADX WARN: Type inference failed for: r3v0, types: [D2.c, E2.m] */
    @Override // w2.a
    public final d create(Object obj, d dVar) {
        ?? r4 = this.f10222i;
        W w3 = this.f10223j;
        E0 e4 = new E0(this.f10220g, this.f10221h, r4, w3, dVar);
        e4.f10219f = obj;
        return e4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((E0) create((A) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Type inference failed for: r0v2, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r8v0, types: [D2.f, w2.i] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        A a3;
        s sVar;
        a aVar = a.f12117d;
        int i4 = this.f10218e;
        W w3 = this.f10223j;
        InterfaceC0178w interfaceC0178w = this.f10220g;
        if (i4 != 0) {
            if (i4 == 1) {
                a3 = (A) this.f10219f;
                p064q2.a.e(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            sVar = (s) obj;
            if (sVar == null) {
                AbstractC0180y.q(interfaceC0178w, null, null, new C0(w3, null), 3);
            } else {
                sVar.a();
                AbstractC0180y.q(interfaceC0178w, null, null, new D0(w3, null), 3);
                this.f10222i.invoke(new p005b0.c(sVar.f9490c));
            }
            return y.f10150a;
        }
        p064q2.a.e(obj);
        a3 = (A) this.f10219f;
        AbstractC0180y.q(interfaceC0178w, null, null, new A0(w3, null), 3);
        this.f10219f = a3;
        this.f10218e = 1;
        obj = V0.b(a3, (3 & 1) != 0, j.f9474e, this);
        if (obj == aVar) {
            return aVar;
        }
        s sVar2 = (s) obj;
        sVar2.a();
        O o4 = V0.f10340a;
        ?? r8 = this.f10221h;
        if (r8 != o4) {
            AbstractC0180y.q(interfaceC0178w, null, null, new B0(r8, w3, sVar2, null), 3);
        }
        this.f10219f = null;
        this.f10218e = 2;
        obj = V0.e(a3, j.f9474e, this);
        if (obj == aVar) {
            return aVar;
        }
        sVar = (s) obj;
        if (sVar == null) {
            AbstractC0180y.q(interfaceC0178w, null, null, new C0(w3, null), 3);
        } else {
            sVar.a();
            AbstractC0180y.q(interfaceC0178w, null, null, new D0(w3, null), 3);
            this.f10222i.invoke(new p005b0.c(sVar.f9490c));
        }
        return y.f10150a;
    }
}
