package p057p;

import D2.e;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import p064q2.a;
import p064q2.y;
import p068s.f;
import p068s.g;
import p079u2.d;
import w2.i;

/* JADX INFO: renamed from: p.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0682h extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0684j f9855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0682h(AbstractC0684j abstractC0684j, d dVar) {
        super(2, dVar);
        this.f9855d = abstractC0684j;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0682h(this.f9855d, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0682h c0682h = (C0682h) create((InterfaceC0178w) obj, (d) obj2);
        y yVar = y.f10150a;
        c0682h.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a.e(obj);
        AbstractC0684j abstractC0684j = this.f9855d;
        f fVar = abstractC0684j.D;
        if (fVar != null) {
            g gVar = new g(fVar);
            p068s.i iVar = abstractC0684j.f9884s;
            if (iVar != null) {
                AbstractC0180y.q(abstractC0684j.w0(), null, null, new C0672b(iVar, gVar, null), 3);
            }
            abstractC0684j.D = null;
        }
        return y.f10150a;
    }
}
