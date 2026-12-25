package p090y;

import D2.e;
import J.InterfaceC0102c0;
import Q2.AbstractC0180y;
import V2.c;
import p054o0.C;
import p064q2.y;
import p065r.C0731p0;
import p065r.F0;
import p065r.O;
import p065r.V0;
import p065r.W;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f12632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f12633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f12634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p068s.i f12635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f12636i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c cVar, InterfaceC0102c0 interfaceC0102c0, p068s.i iVar, InterfaceC0102c0 interfaceC0102c1, d dVar) {
        super(2, dVar);
        this.f12633f = cVar;
        this.f12634g = interfaceC0102c0;
        this.f12635h = iVar;
        this.f12636i = interfaceC0102c1;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        w0 w0Var = new w0(this.f12633f, this.f12634g, this.f12635h, this.f12636i, dVar);
        w0Var.f12632e = obj;
        return w0Var;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((w0) create((C) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f12631d;
        y yVar = y.f10150a;
        if (i4 == 0) {
            p064q2.a.e(obj);
            C c4 = (C) this.f12632e;
            v0 v0Var = new v0(this.f12633f, this.f12634g, this.f12635h, null);
            C0731p0 c0731p0 = new C0731p0(this.f12636i, 4);
            this.f12631d = 1;
            O o4 = V0.f10340a;
            Object objE = AbstractC0180y.e(new F0(c4, v0Var, c0731p0, new W(c4), null), this);
            if (objE != aVar) {
                objE = yVar;
            }
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        return yVar;
    }
}
