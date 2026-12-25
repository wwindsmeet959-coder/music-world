package p079u2;

import B.j;
import D2.e;
import E2.l;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f11431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f11432e;

    public c(g gVar, i iVar) {
        l.e(TtmlNode.LEFT, iVar);
        l.e("element", gVar);
        this.f11431d = iVar;
        this.f11432e = gVar;
    }

    @Override // p079u2.i
    public final Object A(Object obj, e eVar) {
        return eVar.invoke(this.f11431d.A(obj, eVar), this.f11432e);
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            cVar.getClass();
            int i4 = 2;
            c cVar2 = cVar;
            int i5 = 2;
            while (true) {
                i iVar = cVar2.f11431d;
                cVar2 = iVar instanceof c ? (c) iVar : null;
                if (cVar2 == null) {
                    break;
                }
                i5++;
            }
            c cVar3 = this;
            while (true) {
                i iVar2 = cVar3.f11431d;
                cVar3 = iVar2 instanceof c ? (c) iVar2 : null;
                if (cVar3 == null) {
                    break;
                }
                i4++;
            }
            if (i5 != i4) {
                return false;
            }
            c cVar4 = this;
            while (true) {
                g gVar = cVar4.f11432e;
                if (!l.a(cVar.f(gVar.getKey()), gVar)) {
                    zA = false;
                    break;
                }
                i iVar3 = cVar4.f11431d;
                if (!(iVar3 instanceof c)) {
                    l.c("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element", iVar3);
                    g gVar2 = (g) iVar3;
                    zA = l.a(cVar.f(gVar2.getKey()), gVar2);
                    break;
                }
                cVar4 = (c) iVar3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    @Override // p079u2.i
    public final g f(h hVar) {
        l.e("key", hVar);
        c cVar = this;
        while (true) {
            g gVarF = cVar.f11432e.f(hVar);
            if (gVarF != null) {
                return gVarF;
            }
            i iVar = cVar.f11431d;
            if (!(iVar instanceof c)) {
                return iVar.f(hVar);
            }
            cVar = (c) iVar;
        }
    }

    public final int hashCode() {
        return this.f11432e.hashCode() + this.f11431d.hashCode();
    }

    @Override // p079u2.i
    public final i k(h hVar) {
        l.e("key", hVar);
        g gVar = this.f11432e;
        g gVarF = gVar.f(hVar);
        i iVar = this.f11431d;
        if (gVarF != null) {
            return iVar;
        }
        i iVarK = iVar.k(hVar);
        if (iVarK == iVar) {
            return this;
        }
        return iVarK == j.f11434d ? gVar : new c(gVar, iVarK);
    }

    public final String toString() {
        return j.m(new StringBuilder("["), (String) A("", b.f11428f), ']');
    }

    @Override // p079u2.i
    public final i z(i iVar) {
        l.e("context", iVar);
        return iVar == j.f11434d ? this : (i) iVar.A(this, b.f11429g);
    }
}
