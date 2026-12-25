package p072t;

import E2.l;
import P0.k;
import V.g;

/* JADX INFO: renamed from: t.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0800y extends AbstractC0778b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f10939c;

    public C0800y(g gVar) {
        this.f10939c = gVar;
    }

    @Override // p072t.AbstractC0778b
    public final int c(int i4, k kVar) {
        return this.f10939c.a(0, i4, kVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0800y) && l.a(this.f10939c, ((C0800y) obj).f10939c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f10939c.f3679a);
    }

    public final String toString() {
        return "HorizontalCrossAxisAlignment(horizontal=" + this.f10939c + ')';
    }
}
