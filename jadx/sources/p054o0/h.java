package p054o0;

import A.A;
import L.d;
import Q2.InterfaceC0162f;
import java.util.concurrent.CancellationException;
import p041l.n;
import p064q2.y;
import p065r.C0714h;
import p069s0.r;
import p080v.C0852m;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f9469a;

    public h(int i4) {
        switch (i4) {
            case 1:
                this.f9469a = new d(new C0714h[16]);
                break;
            case 2:
                this.f9469a = new d(new C0852m[16]);
                break;
            default:
                this.f9469a = new d(new g[16]);
                break;
        }
    }

    public boolean a(n nVar, r rVar, A a3, boolean z3) {
        d dVar = this.f9469a;
        int i4 = dVar.f2478f;
        if (i4 <= 0) {
            return false;
        }
        Object[] objArr = dVar.f2476d;
        int i5 = 0;
        boolean z4 = false;
        do {
            z4 = ((g) objArr[i5]).a(nVar, rVar, a3, z3) || z4;
            i5++;
        } while (i5 < i4);
        return z4;
    }

    public void b(CancellationException cancellationException) {
        d dVar = this.f9469a;
        int i4 = dVar.f2478f;
        InterfaceC0162f[] interfaceC0162fArr = new InterfaceC0162f[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            interfaceC0162fArr[i5] = ((C0714h) dVar.f2476d[i5]).f10397b;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            interfaceC0162fArr[i6].h(cancellationException);
        }
        if (!dVar.l()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:3:0x0006 */
    public void c(A a3) {
        d dVar = this.f9469a;
        int i4 = dVar.f2478f;
        while (true) {
            i4--;
            if (-1 >= i4) {
                return;
            }
            if (((g) dVar.f2476d[i4]).f9462c.f2611e == 0) {
                dVar.o(i4);
            }
        }
    }

    public void d() {
        int i4 = 0;
        while (true) {
            d dVar = this.f9469a;
            if (i4 >= dVar.f2478f) {
                return;
            }
            g gVar = (g) dVar.f2476d[i4];
            if (gVar.f9461b.f3701p) {
                i4++;
                gVar.d();
            } else {
                gVar.f();
                dVar.o(i4);
            }
        }
    }

    public void e() {
        d dVar = this.f9469a;
        int i4 = 0;
        int i5 = new K2.d(0, dVar.f2478f - 1, 1).f2463e;
        if (i5 >= 0) {
            while (true) {
                ((C0714h) dVar.f2476d[i4]).f10397b.resumeWith(y.f10150a);
                if (i4 == i5) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        dVar.h();
    }
}
