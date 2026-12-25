package D0;

import I0.AbstractC0095l;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.N;
import p009c0.O;
import p009c0.S;

/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f599a = p3.l.M(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f600b = p3.l.M(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f601c = C0518u.f7298g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O0.l f602d;

    static {
        long j4 = C0518u.f7293b;
        f602d = j4 != 16 ? new O0.c(j4) : O0.j.f2701a;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static final B a(B b4, long j4, AbstractC0514p abstractC0514p, float f4, long j5, I0.y yVar, I0.s sVar, I0.t tVar, AbstractC0095l abstractC0095l, String str, long j6, O0.a aVar, O0.m mVar, K0.b bVar, long j7, O0.h hVar, O o4, p015e0.c cVar) {
        O0.m mVar2;
        long j8;
        O0.l cVar2;
        O0.a aVar2 = aVar;
        if (!p3.l.U(j5) && !P0.m.a(j5, b4.f584b)) {
            mVar2 = mVar;
            j8 = j7;
        } else if ((abstractC0514p != null || j4 == 16 || C0518u.d(j4, b4.f583a.b())) && ((sVar == null || sVar.equals(b4.f586d)) && ((yVar == null || yVar.equals(b4.f585c)) && ((abstractC0095l == null || abstractC0095l == b4.f588f) && (p3.l.U(j6) || P0.m.a(j6, b4.f590h)))))) {
            if ((hVar == null || hVar.equals(b4.f595m)) && E2.l.a(abstractC0514p, b4.f583a.c()) && ((abstractC0514p == null || f4 == b4.f583a.a()) && ((tVar == null || tVar.equals(b4.f587e)) && ((str == null || str.equals(b4.f589g)) && (aVar2 == null || aVar2.equals(b4.f591i)))))) {
                mVar2 = mVar;
                if ((mVar2 == null || mVar2.equals(b4.f592j)) && (bVar == null || bVar.equals(b4.f593k))) {
                    j8 = j7;
                    if ((j8 == 16 || C0518u.d(j8, b4.f594l)) && (o4 == null || o4.equals(b4.f596n))) {
                        if (cVar == null || cVar.equals(b4.f597o)) {
                            return b4;
                        }
                    }
                }
            } else {
                mVar2 = mVar;
            }
            j8 = j7;
        } else {
            mVar2 = mVar;
            j8 = j7;
        }
        O0.j jVar = O0.j.f2701a;
        if (abstractC0514p != null) {
            if (abstractC0514p instanceof S) {
                long jX = E1.b.X(f4, ((S) abstractC0514p).f7255e);
                if (jX != 16) {
                    cVar2 = new O0.c(jX);
                } else {
                    cVar2 = jVar;
                }
            } else {
                if (!(abstractC0514p instanceof N)) {
                    throw new B1.c();
                }
                cVar2 = new O0.b((N) abstractC0514p, f4);
            }
        } else if (j4 != 16) {
            cVar2 = new O0.c(j4);
        } else {
            cVar2 = jVar;
        }
        O0.l lVar = b4.f583a;
        lVar.getClass();
        boolean z3 = cVar2 instanceof O0.b;
        if (z3 && (lVar instanceof O0.b)) {
            O0.b bVar2 = (O0.b) cVar2;
            O0.k kVar = new O0.k(lVar, 0);
            float fFloatValue = ((O0.b) cVar2).f2684b;
            if (Float.isNaN(fFloatValue)) {
                fFloatValue = ((Number) kVar.a()).floatValue();
            }
            cVar2 = new O0.b(bVar2.f2683a, fFloatValue);
        } else if (!z3 || (lVar instanceof O0.b)) {
            if (z3 || !(lVar instanceof O0.b)) {
                O0.k kVar2 = new O0.k(lVar, 1);
                if (cVar2.equals(jVar)) {
                    cVar2 = (O0.l) kVar2.a();
                }
            } else {
                cVar2 = lVar;
            }
        }
        AbstractC0095l abstractC0095l2 = abstractC0095l == null ? b4.f588f : abstractC0095l;
        long j9 = !p3.l.U(j5) ? j5 : b4.f584b;
        I0.y yVar2 = yVar == null ? b4.f585c : yVar;
        I0.s sVar2 = sVar == null ? b4.f586d : sVar;
        I0.t tVar2 = tVar == null ? b4.f587e : tVar;
        String str2 = str == null ? b4.f589g : str;
        long j10 = !p3.l.U(j6) ? j6 : b4.f590h;
        if (aVar2 == null) {
            aVar2 = b4.f591i;
        }
        if (mVar2 == null) {
            mVar2 = b4.f592j;
        }
        K0.b bVar3 = bVar == null ? b4.f593k : bVar;
        if (j8 == 16) {
            j8 = b4.f594l;
        }
        return new B(cVar2, j9, yVar2, sVar2, tVar2, abstractC0095l2, str2, j10, aVar2, mVar2, bVar3, j8, hVar == null ? b4.f595m : hVar, o4 == null ? b4.f596n : o4, cVar == null ? b4.f597o : cVar);
    }
}
