package androidx.compose.foundation.text.modifiers;

import A.G;
import B.e;
import B.m;
import D0.J;
import E2.l;
import G2.a;
import I0.InterfaceC0094k;
import V.p;
import p053o.AbstractC0649j;
import p077u0.AbstractC0807f;
import p077u0.S;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class TextStringSimpleElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f5806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0094k f5807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f5810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G f5812h;

    public TextStringSimpleElement(String str, J j4, InterfaceC0094k interfaceC0094k, int i4, boolean z3, int i5, int i6, G g4) {
        this.f5805a = str;
        this.f5806b = j4;
        this.f5807c = interfaceC0094k;
        this.f5808d = i4;
        this.f5809e = z3;
        this.f5810f = i5;
        this.f5811g = i6;
        this.f5812h = g4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        return l.a(this.f5812h, textStringSimpleElement.f5812h) && l.a(this.f5805a, textStringSimpleElement.f5805a) && l.a(this.f5806b, textStringSimpleElement.f5806b) && l.a(this.f5807c, textStringSimpleElement.f5807c) && a.r(this.f5808d, textStringSimpleElement.f5808d) && this.f5809e == textStringSimpleElement.f5809e && this.f5810f == textStringSimpleElement.f5810f && this.f5811g == textStringSimpleElement.f5811g;
    }

    @Override // p077u0.S
    public final p f() {
        m mVar = new m();
        mVar.f234q = this.f5805a;
        mVar.f235r = this.f5806b;
        mVar.f236s = this.f5807c;
        mVar.f237t = this.f5808d;
        mVar.f238u = this.f5809e;
        mVar.f239v = this.f5810f;
        mVar.f240w = this.f5811g;
        mVar.f241x = this.f5812h;
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p077u0.S
    public final void g(p pVar) {
        boolean z3;
        boolean z4;
        m mVar = (m) pVar;
        G g4 = mVar.f241x;
        G g5 = this.f5812h;
        boolean zA = l.a(g5, g4);
        mVar.f241x = g5;
        boolean z5 = true;
        J j4 = this.f5806b;
        if (zA) {
            J j5 = mVar.f235r;
            if (j4 == j5) {
                j4.getClass();
            } else if (!j4.f629a.b(j5.f629a)) {
                z3 = true;
            }
            z3 = false;
        } else {
            z3 = true;
        }
        String str = mVar.f234q;
        String str2 = this.f5805a;
        if (l.a(str, str2)) {
            z4 = false;
        } else {
            mVar.f234q = str2;
            mVar.f233B = null;
            z4 = true;
        }
        boolean z6 = !mVar.f235r.d(j4);
        mVar.f235r = j4;
        int i4 = mVar.f240w;
        int i5 = this.f5811g;
        if (i4 != i5) {
            mVar.f240w = i5;
            z6 = true;
        }
        int i6 = mVar.f239v;
        int i7 = this.f5810f;
        if (i6 != i7) {
            mVar.f239v = i7;
            z6 = true;
        }
        boolean z7 = mVar.f238u;
        boolean z8 = this.f5809e;
        if (z7 != z8) {
            mVar.f238u = z8;
            z6 = true;
        }
        InterfaceC0094k interfaceC0094k = mVar.f236s;
        InterfaceC0094k interfaceC0094k2 = this.f5807c;
        if (!l.a(interfaceC0094k, interfaceC0094k2)) {
            mVar.f236s = interfaceC0094k2;
            z6 = true;
        }
        int i8 = mVar.f237t;
        int i9 = this.f5808d;
        if (a.r(i8, i9)) {
            z5 = z6;
        } else {
            mVar.f237t = i9;
        }
        if (z4 || z5) {
            e eVarI0 = mVar.I0();
            String str3 = mVar.f234q;
            J j6 = mVar.f235r;
            InterfaceC0094k interfaceC0094k3 = mVar.f236s;
            int i10 = mVar.f237t;
            boolean z9 = mVar.f238u;
            int i11 = mVar.f239v;
            int i12 = mVar.f240w;
            eVarI0.f186a = str3;
            eVarI0.f187b = j6;
            eVarI0.f188c = interfaceC0094k3;
            eVarI0.f189d = i10;
            eVarI0.f190e = z9;
            eVarI0.f191f = i11;
            eVarI0.f192g = i12;
            eVarI0.f195j = null;
            eVarI0.f199n = null;
            eVarI0.f200o = null;
            eVarI0.f202q = -1;
            eVarI0.f203r = -1;
            eVarI0.f201p = p3.l.B(0, 0, 0, 0);
            eVarI0.f197l = d.f(0, 0);
            eVarI0.f196k = false;
        }
        if (mVar.f3701p) {
            if (z4 || (z3 && mVar.f232A != null)) {
                AbstractC0807f.p(mVar);
            }
            if (z4 || z5) {
                AbstractC0807f.o(mVar);
                AbstractC0807f.n(mVar);
            }
            if (z3) {
                AbstractC0807f.n(mVar);
            }
        }
    }

    public final int hashCode() {
        int iB = (((p046m0.a.b(AbstractC0649j.a(this.f5808d, (this.f5807c.hashCode() + ((this.f5806b.hashCode() + (this.f5805a.hashCode() * 31)) * 31)) * 31, 31), 31, this.f5809e) + this.f5810f) * 31) + this.f5811g) * 31;
        G g4 = this.f5812h;
        return iB + (g4 != null ? g4.hashCode() : 0);
    }
}
