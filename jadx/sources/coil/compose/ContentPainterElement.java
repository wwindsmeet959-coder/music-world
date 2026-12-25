package coil.compose;

import E2.l;
import G1.r;
import G1.y;
import V.d;
import V.p;
import p005b0.f;
import p009c0.C0510l;
import p046m0.a;
import p069s0.InterfaceC0761j;
import p077u0.AbstractC0807f;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class ContentPainterElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f7316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f7317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0761j f7318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0510l f7320e;

    public ContentPainterElement(r rVar, d dVar, InterfaceC0761j interfaceC0761j, float f4, C0510l c0510l) {
        this.f7316a = rVar;
        this.f7317b = dVar;
        this.f7318c = interfaceC0761j;
        this.f7319d = f4;
        this.f7320e = c0510l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentPainterElement)) {
            return false;
        }
        ContentPainterElement contentPainterElement = (ContentPainterElement) obj;
        return this.f7316a.equals(contentPainterElement.f7316a) && l.a(this.f7317b, contentPainterElement.f7317b) && l.a(this.f7318c, contentPainterElement.f7318c) && Float.compare(this.f7319d, contentPainterElement.f7319d) == 0 && l.a(this.f7320e, contentPainterElement.f7320e);
    }

    @Override // p077u0.S
    public final p f() {
        y yVar = new y();
        yVar.f1390q = this.f7316a;
        yVar.f1391r = this.f7317b;
        yVar.f1392s = this.f7318c;
        yVar.f1393t = this.f7319d;
        yVar.f1394u = this.f7320e;
        return yVar;
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        y yVar = (y) pVar;
        long jH = yVar.f1390q.h();
        r rVar = this.f7316a;
        boolean zA = f.a(jH, rVar.h());
        yVar.f1390q = rVar;
        yVar.f1391r = this.f7317b;
        yVar.f1392s = this.f7318c;
        yVar.f1393t = this.f7319d;
        yVar.f1394u = this.f7320e;
        if (!zA) {
            AbstractC0807f.o(yVar);
        }
        AbstractC0807f.n(yVar);
    }

    public final int hashCode() {
        int iA = a.a(this.f7319d, (this.f7318c.hashCode() + ((this.f7317b.hashCode() + (this.f7316a.hashCode() * 31)) * 31)) * 31, 31);
        C0510l c0510l = this.f7320e;
        return iA + (c0510l == null ? 0 : c0510l.hashCode());
    }

    public final String toString() {
        return "ContentPainterElement(painter=" + this.f7316a + ", alignment=" + this.f7317b + ", contentScale=" + this.f7318c + ", alpha=" + this.f7319d + ", colorFilter=" + this.f7320e + ')';
    }
}
