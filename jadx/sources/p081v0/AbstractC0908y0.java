package p081v0;

import A.C;
import A.C0010g;
import J.C0103d;
import J.Y0;
import R.d;
import p064q2.a;
import p077u0.AbstractC0807f;
import p077u0.f0;
import w2.c;

/* JADX INFO: renamed from: v0.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0908y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f12105a = new Y0(L.f11763H);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(C c4, C0010g c0010g, c cVar) {
        C0904w0 c0904w0;
        if (cVar instanceof C0904w0) {
            c0904w0 = (C0904w0) cVar;
            int i4 = c0904w0.f12102e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0904w0.f12102e = i4 - Integer.MIN_VALUE;
            } else {
                c0904w0 = new C0904w0(cVar);
            }
        } else {
            c0904w0 = new C0904w0(cVar);
        }
        Object obj = c0904w0.f12101d;
        int i5 = c0904w0.f12102e;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a.e(obj);
            throw new B1.c();
        }
        a.e(obj);
        if (!c4.f3689d.f3701p) {
            throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
        }
        f0 f0VarW = AbstractC0807f.w(c4);
        d dVar = (d) AbstractC0807f.v(c4).f11146w;
        dVar.getClass();
        if (C0103d.P(dVar, f12105a) != null) {
            throw new ClassCastException();
        }
        c0904w0.f12102e = 1;
        b(f0VarW, c0010g, c0904w0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(f0 f0Var, C0010g c0010g, c cVar) {
        C0906x0 c0906x0;
        if (cVar instanceof C0906x0) {
            c0906x0 = (C0906x0) cVar;
            int i4 = c0906x0.f12104e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0906x0.f12104e = i4 - Integer.MIN_VALUE;
            } else {
                c0906x0 = new C0906x0(cVar);
            }
        } else {
            c0906x0 = new C0906x0(cVar);
        }
        Object obj = c0906x0.f12103d;
        int i5 = c0906x0.f12104e;
        if (i5 == 0) {
            a.e(obj);
            c0906x0.f12104e = 1;
            ((C0897t) f0Var).I(c0010g, c0906x0);
        } else {
            if (i5 == 1) {
                a.e(obj);
                throw new B1.c();
            }
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a.e(obj);
            throw new B1.c();
        }
    }
}
