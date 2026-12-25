package androidx.compose.ui.draw;

import E2.l;
import V.d;
import V.p;
import Z.i;
import p005b0.f;
import p009c0.C0510l;
import p027h0.b;
import p069s0.InterfaceC0761j;
import p077u0.AbstractC0807f;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
final class PainterElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f5816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0761j f5819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0510l f5821f;

    public PainterElement(b bVar, boolean z3, d dVar, InterfaceC0761j interfaceC0761j, float f4, C0510l c0510l) {
        this.f5816a = bVar;
        this.f5817b = z3;
        this.f5818c = dVar;
        this.f5819d = interfaceC0761j;
        this.f5820e = f4;
        this.f5821f = c0510l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return l.a(this.f5816a, painterElement.f5816a) && this.f5817b == painterElement.f5817b && l.a(this.f5818c, painterElement.f5818c) && l.a(this.f5819d, painterElement.f5819d) && Float.compare(this.f5820e, painterElement.f5820e) == 0 && l.a(this.f5821f, painterElement.f5821f);
    }

    @Override // p077u0.S
    public final p f() {
        i iVar = new i();
        iVar.f5362q = this.f5816a;
        iVar.f5363r = this.f5817b;
        iVar.f5364s = this.f5818c;
        iVar.f5365t = this.f5819d;
        iVar.f5366u = this.f5820e;
        iVar.f5367v = this.f5821f;
        return iVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        i iVar = (i) pVar;
        boolean z3 = iVar.f5363r;
        b bVar = this.f5816a;
        boolean z4 = this.f5817b;
        boolean z5 = z3 != z4 || (z4 && !f.a(iVar.f5362q.h(), bVar.h()));
        iVar.f5362q = bVar;
        iVar.f5363r = z4;
        iVar.f5364s = this.f5818c;
        iVar.f5365t = this.f5819d;
        iVar.f5366u = this.f5820e;
        iVar.f5367v = this.f5821f;
        if (z5) {
            AbstractC0807f.o(iVar);
        }
        AbstractC0807f.n(iVar);
    }

    public final int hashCode() {
        int iA = p046m0.a.a(this.f5820e, (this.f5819d.hashCode() + ((this.f5818c.hashCode() + p046m0.a.b(this.f5816a.hashCode() * 31, 31, this.f5817b)) * 31)) * 31, 31);
        C0510l c0510l = this.f5821f;
        return iA + (c0510l == null ? 0 : c0510l.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f5816a + ", sizeToIntrinsics=" + this.f5817b + ", alignment=" + this.f5818c + ", contentScale=" + this.f5819d + ", alpha=" + this.f5820e + ", colorFilter=" + this.f5821f + ')';
    }
}
