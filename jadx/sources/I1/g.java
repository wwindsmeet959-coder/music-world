package I1;

import Q2.InterfaceC0178w;
import java.io.IOException;
import p013d1.r;
import p064q2.y;
import u3.C0832f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f1804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, p079u2.d dVar) {
        super(2, dVar);
        this.f1804d = hVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new g(this.f1804d, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        h hVar = this.f1804d;
        synchronized (hVar) {
            if (!hVar.f1817o || hVar.f1818p) {
                return y.f10150a;
            }
            try {
                hVar.B();
            } catch (IOException unused) {
                hVar.f1819q = true;
            }
            try {
                if (hVar.f1814l >= 2000) {
                    hVar.G();
                }
            } catch (IOException unused2) {
                hVar.f1820r = true;
                hVar.f1815m = r.c(new C0832f());
            }
            return y.f10150a;
        }
    }
}
