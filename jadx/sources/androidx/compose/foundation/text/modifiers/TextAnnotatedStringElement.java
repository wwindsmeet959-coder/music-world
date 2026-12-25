package androidx.compose.foundation.text.modifiers;

import A.G;
import B.d;
import B.i;
import D0.C0048g;
import D0.J;
import D2.c;
import E2.l;
import G2.a;
import I0.InterfaceC0094k;
import V.p;
import java.util.List;
import p053o.AbstractC0649j;
import p067r2.t;
import p077u0.AbstractC0807f;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class TextAnnotatedStringElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f5793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f5794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0094k f5795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f5796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f5800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f5801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f5802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G f5803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f5804l;

    public TextAnnotatedStringElement(C0048g c0048g, J j4, InterfaceC0094k interfaceC0094k, c cVar, int i4, boolean z3, int i5, int i6, List list, c cVar2, G g4, c cVar3) {
        this.f5793a = c0048g;
        this.f5794b = j4;
        this.f5795c = interfaceC0094k;
        this.f5796d = cVar;
        this.f5797e = i4;
        this.f5798f = z3;
        this.f5799g = i5;
        this.f5800h = i6;
        this.f5801i = list;
        this.f5802j = cVar2;
        this.f5803k = g4;
        this.f5804l = cVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return l.a(this.f5803k, textAnnotatedStringElement.f5803k) && l.a(this.f5793a, textAnnotatedStringElement.f5793a) && l.a(this.f5794b, textAnnotatedStringElement.f5794b) && l.a(this.f5801i, textAnnotatedStringElement.f5801i) && l.a(this.f5795c, textAnnotatedStringElement.f5795c) && this.f5796d == textAnnotatedStringElement.f5796d && this.f5804l == textAnnotatedStringElement.f5804l && a.r(this.f5797e, textAnnotatedStringElement.f5797e) && this.f5798f == textAnnotatedStringElement.f5798f && this.f5799g == textAnnotatedStringElement.f5799g && this.f5800h == textAnnotatedStringElement.f5800h && this.f5802j == textAnnotatedStringElement.f5802j && l.a(null, null);
    }

    @Override // p077u0.S
    public final p f() {
        c cVar = this.f5802j;
        c cVar2 = this.f5804l;
        C0048g c0048g = this.f5793a;
        J j4 = this.f5794b;
        InterfaceC0094k interfaceC0094k = this.f5795c;
        c cVar3 = this.f5796d;
        int i4 = this.f5797e;
        boolean z3 = this.f5798f;
        int i5 = this.f5799g;
        int i6 = this.f5800h;
        List list = this.f5801i;
        G g4 = this.f5803k;
        i iVar = new i();
        iVar.f216q = c0048g;
        iVar.f217r = j4;
        iVar.f218s = interfaceC0094k;
        iVar.f219t = cVar3;
        iVar.f220u = i4;
        iVar.f221v = z3;
        iVar.f222w = i5;
        iVar.f223x = i6;
        iVar.f224y = list;
        iVar.f225z = cVar;
        iVar.f212A = g4;
        iVar.f213B = cVar2;
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    @Override // p077u0.S
    public final void g(p pVar) {
        boolean z3;
        boolean z4;
        i iVar = (i) pVar;
        G g4 = iVar.f212A;
        G g5 = this.f5803k;
        boolean zA = l.a(g5, g4);
        iVar.f212A = g5;
        if (zA) {
            J j4 = iVar.f217r;
            J j5 = this.f5794b;
            if (j5 == j4) {
                j5.getClass();
            } else if (!j5.f629a.b(j4.f629a)) {
                z3 = true;
            }
            z3 = false;
        } else {
            z3 = true;
        }
        C0048g c0048g = this.f5793a;
        boolean zA2 = l.a(iVar.f216q.f655a, c0048g.f655a);
        boolean zEquals = iVar.f216q.b().equals(c0048g.b());
        List list = iVar.f216q.f657c;
        List list2 = t.f10570d;
        if (list == null) {
            list = list2;
        }
        List list3 = c0048g.f657c;
        if (list3 != null) {
            list2 = list3;
        }
        boolean z5 = (zA2 && zEquals && list.equals(list2) && l.a(iVar.f216q.f658d, c0048g.f658d)) ? false : true;
        if (z5) {
            iVar.f216q = c0048g;
        }
        if (!zA2) {
            iVar.f215F = null;
        }
        InterfaceC0094k interfaceC0094k = this.f5795c;
        int i4 = this.f5797e;
        J j6 = this.f5794b;
        List list4 = this.f5801i;
        int i5 = this.f5800h;
        int i6 = this.f5799g;
        boolean z6 = this.f5798f;
        boolean z7 = true;
        boolean z8 = !iVar.f217r.d(j6);
        iVar.f217r = j6;
        if (!l.a(iVar.f224y, list4)) {
            iVar.f224y = list4;
            z8 = true;
        }
        if (iVar.f223x != i5) {
            iVar.f223x = i5;
            z8 = true;
        }
        if (iVar.f222w != i6) {
            iVar.f222w = i6;
            z8 = true;
        }
        if (iVar.f221v != z6) {
            iVar.f221v = z6;
            z8 = true;
        }
        if (!l.a(iVar.f218s, interfaceC0094k)) {
            iVar.f218s = interfaceC0094k;
            z8 = true;
        }
        if (a.r(iVar.f220u, i4)) {
            z7 = z8;
        } else {
            iVar.f220u = i4;
        }
        c cVar = this.f5802j;
        c cVar2 = this.f5804l;
        c cVar3 = this.f5796d;
        boolean z9 = true;
        if (iVar.f219t != cVar3) {
            iVar.f219t = cVar3;
            z4 = true;
        } else {
            z4 = false;
        }
        if (iVar.f225z != cVar) {
            iVar.f225z = cVar;
            z4 = true;
        }
        if (!l.a(null, null)) {
            z4 = true;
        }
        if (iVar.f213B != cVar2) {
            iVar.f213B = cVar2;
        } else {
            z9 = z4;
        }
        if (z5 || z7 || z9) {
            d dVarI0 = iVar.I0();
            C0048g c0048g2 = iVar.f216q;
            J j7 = iVar.f217r;
            InterfaceC0094k interfaceC0094k2 = iVar.f218s;
            int i7 = iVar.f220u;
            boolean z10 = iVar.f221v;
            int i8 = iVar.f222w;
            int i9 = iVar.f223x;
            List list5 = iVar.f224y;
            dVarI0.f170a = c0048g2;
            dVarI0.f171b = j7;
            dVarI0.f172c = interfaceC0094k2;
            dVarI0.f173d = i7;
            dVarI0.f174e = z10;
            dVarI0.f175f = i8;
            dVarI0.f176g = i9;
            dVarI0.f177h = list5;
            dVarI0.f181l = null;
            dVarI0.f183n = null;
            dVarI0.f185p = -1;
            dVarI0.f184o = -1;
        }
        if (iVar.f3701p) {
            if (z5 || (z3 && iVar.E != null)) {
                AbstractC0807f.p(iVar);
            }
            if (z5 || z7 || z9) {
                AbstractC0807f.o(iVar);
                AbstractC0807f.n(iVar);
            }
            if (z3) {
                AbstractC0807f.n(iVar);
            }
        }
    }

    public final int hashCode() {
        int iHashCode = (this.f5795c.hashCode() + ((this.f5794b.hashCode() + (this.f5793a.hashCode() * 31)) * 31)) * 31;
        c cVar = this.f5796d;
        int iB = (((p046m0.a.b(AbstractC0649j.a(this.f5797e, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f5798f) + this.f5799g) * 31) + this.f5800h) * 31;
        List list = this.f5801i;
        int iHashCode2 = (iB + (list != null ? list.hashCode() : 0)) * 31;
        c cVar2 = this.f5802j;
        int iHashCode3 = (iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0)) * 961;
        G g4 = this.f5803k;
        int iHashCode4 = (iHashCode3 + (g4 != null ? g4.hashCode() : 0)) * 31;
        c cVar3 = this.f5804l;
        return iHashCode4 + (cVar3 != null ? cVar3.hashCode() : 0);
    }
}
