package androidx.compose.foundation;

import E2.l;
import V.p;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.N;
import p009c0.P;
import p057p.C0690p;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0514p f5678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P f5680d;

    public BackgroundElement(long j4, N n4, float f4, P p4, int i4) {
        j4 = (i4 & 1) != 0 ? C0518u.f7299h : j4;
        n4 = (i4 & 2) != 0 ? null : n4;
        this.f5677a = j4;
        this.f5678b = n4;
        this.f5679c = f4;
        this.f5680d = p4;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && C0518u.d(this.f5677a, backgroundElement.f5677a) && l.a(this.f5678b, backgroundElement.f5678b) && this.f5679c == backgroundElement.f5679c && l.a(this.f5680d, backgroundElement.f5680d);
    }

    @Override // p077u0.S
    public final p f() {
        C0690p c0690p = new C0690p();
        c0690p.f9934q = this.f5677a;
        c0690p.f9935r = this.f5678b;
        c0690p.f9936s = this.f5679c;
        c0690p.f9937t = this.f5680d;
        c0690p.f9938u = 9205357640488583168L;
        return c0690p;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        C0690p c0690p = (C0690p) pVar;
        c0690p.f9934q = this.f5677a;
        c0690p.f9935r = this.f5678b;
        c0690p.f9936s = this.f5679c;
        c0690p.f9937t = this.f5680d;
    }

    public final int hashCode() {
        int i4 = C0518u.f7300i;
        int iHashCode = Long.hashCode(this.f5677a) * 31;
        AbstractC0514p abstractC0514p = this.f5678b;
        return this.f5680d.hashCode() + p046m0.a.a(this.f5679c, (iHashCode + (abstractC0514p != null ? abstractC0514p.hashCode() : 0)) * 31, 31);
    }
}
