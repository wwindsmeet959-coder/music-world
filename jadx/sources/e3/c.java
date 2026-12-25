package e3;

import A.G;
import I0.E;
import f3.t;
import f3.u;
import f3.w;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f7709d = new b(new h(false, false, false, false, false, true, "    ", false, false, "type", false, true, false, false, false, a.f7707e), g3.a.f7971a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f7710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f7711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G f7712c = new G(26);

    public c(h hVar, E e4) {
        this.f7710a = hVar;
        this.f7711b = e4;
    }

    public final Object a(String str, KSerializer kSerializer) {
        E2.l.e("deserializer", kSerializer);
        E2.l.e("string", str);
        E2.l.e("json", this);
        E2.l.e("source", str);
        t tVar = !this.f7710a.f7749o ? new t(str) : new u(str);
        Object objF = new f3.q(this, w.OBJ, tVar, kSerializer.getDescriptor()).f(kSerializer);
        if (tVar.e() == 10) {
            return objF;
        }
        t.n(tVar, "Expected EOF after parsing, but had " + tVar.f7956e.charAt(tVar.f7952a - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String b(KSerializer kSerializer, Object obj) {
        char[] cArr;
        E2.l.e("serializer", kSerializer);
        N1.h hVar = new N1.h(4, false);
        f3.b bVar = f3.b.f7905c;
        synchronized (bVar) {
            p067r2.j jVar = (p067r2.j) bVar.f6100b;
            cArr = null;
            char[] cArr2 = (char[]) (jVar.isEmpty() ? null : jVar.removeLast());
            if (cArr2 != null) {
                bVar.f6099a -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        hVar.f2612f = cArr;
        try {
            f3.l.g(this, hVar, kSerializer, obj);
            return hVar.toString();
        } finally {
            hVar.j();
        }
    }
}
