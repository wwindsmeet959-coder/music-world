package p009c0;

import E2.l;
import p005b0.e;
import p046m0.d;

/* JADX INFO: loaded from: classes.dex */
public final class G extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f7203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0507i f7204b;

    public G(e eVar) {
        C0507i c0507iH;
        this.f7203a = eVar;
        if (d.Z(eVar)) {
            c0507iH = null;
        } else {
            c0507iH = AbstractC0514p.h();
            I.b(c0507iH, eVar);
        }
        this.f7204b = c0507iH;
    }

    @Override // p009c0.H
    public final p005b0.d a() {
        e eVar = this.f7203a;
        return new p005b0.d(eVar.f7066a, eVar.f7067b, eVar.f7068c, eVar.f7069d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof G) {
            return l.a(this.f7203a, ((G) obj).f7203a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7203a.hashCode();
    }
}
