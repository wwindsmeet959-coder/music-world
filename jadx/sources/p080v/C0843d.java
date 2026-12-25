package p080v;

import V.o;
import p013d1.S;
import p064q2.y;
import p079u2.k;
import p083v2.a;
import w2.c;

/* JADX INFO: renamed from: v.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0843d implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f11602b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(c cVar) {
        C0842c c0842c;
        k kVar;
        if (cVar instanceof C0842c) {
            c0842c = (C0842c) cVar;
            int i4 = c0842c.f11600g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0842c.f11600g = i4 - Integer.MIN_VALUE;
            } else {
                c0842c = new C0842c(this, cVar);
            }
        } else {
            c0842c = new C0842c(this, cVar);
        }
        Object obj = c0842c.f11598e;
        a aVar = a.f12117d;
        int i5 = c0842c.f11600g;
        y yVar = y.f10150a;
        if (i5 == 0) {
            p064q2.a.e(obj);
            if (!this.f11601a) {
                k kVar2 = this.f11602b;
                c0842c.f11597d = kVar2;
                c0842c.f11600g = 1;
                k kVar3 = new k(S.m(c0842c), a.f12118e);
                this.f11602b = kVar3;
                if (kVar3.a() == aVar) {
                    return aVar;
                }
                kVar = kVar2;
            }
            return yVar;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kVar = c0842c.f11597d;
        p064q2.a.e(obj);
        if (kVar != null) {
            kVar.resumeWith(yVar);
        }
        return yVar;
    }
}
