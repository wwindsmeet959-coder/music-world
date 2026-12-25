package p080v;

import C.C0028l;
import D2.c;
import E2.m;
import I0.C0091h;
import p041l.x;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class O extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f11570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f11571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0028l f11572h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(int i4, int i5, x xVar, C0028l c0028l) {
        super(1);
        this.f11569e = i4;
        this.f11570f = i5;
        this.f11571g = xVar;
        this.f11572h = c0028l;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        Object c0845f;
        C0847h c0847h = (C0847h) obj;
        C0091h c0091h = c0847h.f11608c;
        int i4 = this.f11569e;
        int i5 = c0847h.f11606a;
        int iMax = Math.max(i4, i5);
        int iMin = Math.min(this.f11570f, (c0847h.f11607b + i5) - 1);
        if (iMax <= iMin) {
            while (true) {
                c cVar = (c) c0091h.f1744e;
                if (cVar == null || (c0845f = cVar.invoke(Integer.valueOf(iMax - i5))) == null) {
                    c0845f = new C0845f(iMax);
                }
                this.f11571g.f(iMax, c0845f);
                C0028l c0028l = this.f11572h;
                ((Object[]) c0028l.f509g)[iMax - c0028l.f507e] = c0845f;
                if (iMax == iMin) {
                    break;
                }
                iMax++;
            }
        }
        return y.f10150a;
    }
}
