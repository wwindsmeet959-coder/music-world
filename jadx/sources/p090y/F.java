package p090y;

import B0.i;
import D0.C0048g;
import D0.I;
import D2.c;
import E2.l;
import E2.m;
import J0.C;
import J0.C0148a;
import J0.k;
import J0.w;
import p046m0.d;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class F extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f12300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0914b0 f12302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ w f12303h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(boolean z3, boolean z4, C0914b0 c0914b0, i iVar, w wVar) {
        super(1);
        this.f12300e = z3;
        this.f12301f = z4;
        this.f12302g = c0914b0;
        this.f12303h = wVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        C0048g c0048g = (C0048g) obj;
        if (this.f12300e || !this.f12301f) {
            return Boolean.FALSE;
        }
        C0914b0 c0914b0 = this.f12302g;
        C c4 = c0914b0.f12398e;
        A a3 = c0914b0.f12413t;
        y yVar = null;
        if (c4 != null) {
            w wVarS = c0914b0.f12397d.s(p067r2.m.u(new k(), new C0148a(c0048g, 1)));
            c4.a(null, wVarS);
            a3.invoke(wVarS);
            yVar = y.f10150a;
        }
        if (yVar == null) {
            w wVar = this.f12303h;
            String str = wVar.f2271a.f655a;
            int i4 = I.f626c;
            long j4 = wVar.f2272b;
            int i5 = (int) (j4 >> 32);
            int i6 = (int) (j4 & 4294967295L);
            l.e("<this>", str);
            l.e("replacement", c0048g);
            if (i6 < i5) {
                throw new IndexOutOfBoundsException("End index (" + i6 + ") is less than start index (" + i5 + ").");
            }
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) str, 0, i5);
            sb.append((CharSequence) c0048g);
            sb.append((CharSequence) str, i6, str.length());
            String string = sb.toString();
            int length = c0048g.f655a.length() + i5;
            a3.invoke(new w(string, 4, d.p(length, length)));
        }
        return Boolean.TRUE;
    }
}
