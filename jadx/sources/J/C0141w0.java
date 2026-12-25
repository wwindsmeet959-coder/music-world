package J;

import D0.C0042a;
import I0.C0091h;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import java.util.List;

/* JADX INFO: renamed from: J.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0141w0 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public T.h f2147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f2149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0147z0 f2150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0145y0 f2151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ X f2152i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0141w0(C0147z0 c0147z0, C0145y0 c0145y0, X x3, p079u2.d dVar) {
        super(2, dVar);
        this.f2150g = c0147z0;
        this.f2151h = c0145y0;
        this.f2152i = x3;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        C0141w0 c0141w0 = new C0141w0(this.f2150g, this.f2151h, this.f2152i, dVar);
        c0141w0.f2149f = obj;
        return c0141w0;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0141w0) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x011a A[Catch: all -> 0x011d, TryCatch #6 {all -> 0x011d, blocks: (B:53:0x0116, B:55:0x011a, B:58:0x011f), top: B:102:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0140 A[Catch: all -> 0x0143, TryCatch #1 {all -> 0x0143, blocks: (B:69:0x013c, B:71:0x0140, B:74:0x0145), top: B:94:0x013c }] */
    /* JADX WARN: Code duplicated, block: B:94:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        T2.Q q4;
        M.b bVar;
        P.b bVar2;
        Q2.X x3;
        Throwable th;
        T.h hVar;
        List listW;
        C0147z0 c0147z0;
        C0147z0 c0147z1;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f2148e;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = this.f2147d;
            x3 = (Q2.X) this.f2149f;
            try {
                p064q2.a.e(obj);
                hVar.a();
                c0147z1 = this.f2150g;
                synchronized (c0147z1.f2180b) {
                    try {
                        if (c0147z1.f2181c == x3) {
                            c0147z1.f2181c = null;
                        }
                        c0147z1.t();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                T2.Q q5 = C0147z0.f2177v;
                W.b(this.f2150g.f2199u);
                return p064q2.y.f10150a;
            } catch (Throwable th3) {
                th = th3;
                hVar.a();
                c0147z0 = this.f2150g;
                synchronized (c0147z0.f2180b) {
                    try {
                        if (c0147z0.f2181c == x3) {
                            c0147z0.f2181c = null;
                        }
                        c0147z0.t();
                        T2.Q q6 = C0147z0.f2177v;
                        W.b(this.f2150g.f2199u);
                        throw th;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
        p064q2.a.e(obj);
        Q2.X xJ = AbstractC0180y.j(((InterfaceC0178w) this.f2149f).n());
        C0147z0 c0147z2 = this.f2150g;
        synchronized (c0147z2.f2180b) {
            Throwable th5 = c0147z2.f2182d;
            if (th5 != null) {
                throw th5;
            }
            if (((EnumC0135t0) c0147z2.f2196r.getValue()).compareTo(EnumC0135t0.f2115e) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (c0147z2.f2181c != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            c0147z2.f2181c = xJ;
            c0147z2.t();
        }
        C0042a c0042a = new C0042a(1, this.f2150g);
        C0091h c0091h = T.p.f3299a;
        T.p.f(T.o.f3297g);
        synchronized (T.p.f3300b) {
            T.p.f3305g = p067r2.l.R((List) T.p.f3305g, c0042a);
        }
        T.h hVar2 = new T.h(c0042a);
        T2.Q q7 = C0147z0.f2177v;
        W w3 = this.f2150g.f2199u;
        do {
            q4 = C0147z0.f2177v;
            bVar = (M.b) q4.getValue();
            bVar2 = (P.b) bVar;
            O.c cVar = bVar2.f2754f;
            if (!cVar.containsKey(w3)) {
                boolean zIsEmpty = bVar2.isEmpty();
                Q.b bVar3 = Q.b.f2890a;
                if (zIsEmpty) {
                    bVar2 = new P.b(w3, w3, cVar.a(w3, new P.a(bVar3, bVar3)));
                } else {
                    Object obj2 = bVar2.f2753e;
                    Object obj3 = cVar.get(obj2);
                    E2.l.b(obj3);
                    bVar2 = new P.b(bVar2.f2752d, w3, cVar.a(obj2, new P.a(((P.a) obj3).f2749a, w3)).a(w3, new P.a(obj2, bVar3)));
                }
            }
            if (bVar == bVar2) {
                break;
            }
        } while (!q4.h(bVar, bVar2));
        try {
            C0147z0 c0147z3 = this.f2150g;
            synchronized (c0147z3.f2180b) {
                listW = c0147z3.w();
            }
            int size = listW.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((C0136u) listW.get(i5)).q();
            }
            C0139v0 c0139v0 = new C0139v0(this.f2151h, this.f2152i, null);
            this.f2149f = xJ;
            this.f2147d = hVar2;
            this.f2148e = 1;
            if (AbstractC0180y.e(c0139v0, this) == aVar) {
                return aVar;
            }
            x3 = xJ;
            hVar = hVar2;
            hVar.a();
            c0147z1 = this.f2150g;
            synchronized (c0147z1.f2180b) {
                if (c0147z1.f2181c == x3) {
                    c0147z1.f2181c = null;
                }
                c0147z1.t();
                T2.Q q8 = C0147z0.f2177v;
                W.b(this.f2150g.f2199u);
                return p064q2.y.f10150a;
            }
        } catch (Throwable th6) {
            x3 = xJ;
            th = th6;
            hVar = hVar2;
            hVar.a();
            c0147z0 = this.f2150g;
            synchronized (c0147z0.f2180b) {
                if (c0147z0.f2181c == x3) {
                    c0147z0.f2181c = null;
                }
                c0147z0.t();
            }
            T2.Q q9 = C0147z0.f2177v;
            W.b(this.f2150g.f2199u);
            throw th;
        }
    }
}
