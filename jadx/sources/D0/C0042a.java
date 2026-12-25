package D0;

import J.C0103d;
import J.C0127p;
import J.C0147z0;
import J.EnumC0135t0;
import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.InterfaceC0162f;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p009c0.AbstractC0514p;
import p009c0.M;
import p065r.C0723l0;
import p065r.C0727n0;
import p072t.P;
import p077u0.C0806e;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p077u0.Z;
import p077u0.h0;
import p081v0.AbstractC0860a;
import p081v0.C0897t;
import p090y.m0;

/* JADX INFO: renamed from: D0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0042a extends E2.m implements D2.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f635f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0042a(int i4, Object obj) {
        super(2);
        this.f634e = i4;
        this.f635f = obj;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v24, resolved type: java.util.Set[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [D2.c, E2.m] */
    /* JADX WARN: Type inference failed for: r0v37, types: [D2.f, E2.m, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v22, types: [D2.e, E2.m] */
    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        boolean zF;
        int i4;
        int i5;
        S.k kVar;
        Collection collectionQ;
        long j4 = -9187201950435737472L;
        char c4 = 7;
        int i6 = 6;
        InterfaceC0162f interfaceC0162fT = null;
        switch (this.f634e) {
            case 0:
                p005b0.d dVarH = AbstractC0514p.H((RectF) obj);
                p005b0.d dVarH2 = AbstractC0514p.H((RectF) obj2);
                switch (((C.r) this.f635f).f524d) {
                    case 4:
                        zF = dVarH.f(dVarH2);
                        break;
                    default:
                        long jA = dVarH.a();
                        dVarH2.getClass();
                        zF = p005b0.c.d(jA) >= dVarH2.f7062a && p005b0.c.d(jA) < dVarH2.f7064c && p005b0.c.e(jA) >= dVarH2.f7063b && p005b0.c.e(jA) < dVarH2.f7065d;
                        break;
                }
                return Boolean.valueOf(zF);
            case 1:
                Set set = (Set) obj;
                C0147z0 c0147z0 = (C0147z0) this.f635f;
                synchronized (c0147z0.f2180b) {
                    try {
                        if (((EnumC0135t0) c0147z0.f2196r.getValue()).compareTo(EnumC0135t0.f2118h) >= 0) {
                            p041l.D d4 = c0147z0.f2185g;
                            if (set instanceof L.f) {
                                p041l.D d5 = ((L.f) set).f2489d;
                                Object[] objArr = d5.f8716b;
                                long[] jArr = d5.f8715a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i7 = 0;
                                    while (true) {
                                        long j5 = jArr[i7];
                                        if ((((~j5) << c4) & j5 & j4) != j4) {
                                            int i8 = 8 - ((~(i7 - length)) >>> 31);
                                            for (int i9 = 0; i9 < i8; i9++) {
                                                if ((j5 & 255) < 128) {
                                                    Object obj3 = objArr[(i7 << 3) + i9];
                                                    if (!(obj3 instanceof T.z) || ((T.z) obj3).d(1)) {
                                                        d4.a(obj3);
                                                    }
                                                }
                                                j5 >>= 8;
                                            }
                                            i4 = 1;
                                            if (i8 == 8) {
                                            }
                                        } else {
                                            i4 = 1;
                                        }
                                        if (i7 != length) {
                                            i7 += i4;
                                            j4 = -9187201950435737472L;
                                            c4 = 7;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof T.z) || ((T.z) obj4).d(1)) {
                                        d4.a(obj4);
                                    }
                                }
                            }
                            interfaceC0162fT = c0147z0.t();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (interfaceC0162fT != null) {
                    ((C0164h) interfaceC0162fT).resumeWith(p064q2.y.f10150a);
                }
                return p064q2.y.f10150a;
            case 2:
                Set set2 = (Set) obj;
                if (set2 instanceof L.f) {
                    p041l.D d6 = ((L.f) set2).f2489d;
                    Object[] objArr2 = d6.f8716b;
                    long[] jArr2 = d6.f8715a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j6 = jArr2[i10];
                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                int i12 = 0;
                                while (true) {
                                    if (i12 < i11) {
                                        if ((j6 & 255) < 128) {
                                            Object obj5 = objArr2[(i10 << 3) + i12];
                                            if (!(obj5 instanceof T.z) || ((T.z) obj5).d(4)) {
                                            }
                                        }
                                        j6 >>= 8;
                                        i12++;
                                    } else {
                                        i5 = 1;
                                        if (i11 == 8) {
                                        }
                                    }
                                }
                            } else {
                                i5 = 1;
                            }
                            if (i10 != length2) {
                                i10 += i5;
                            }
                        }
                        ((S2.e) this.f635f).l(set2);
                    }
                } else {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj6 : set3) {
                            if (!(obj6 instanceof T.z) || ((T.z) obj6).d(4)) {
                                ((S2.e) this.f635f).l(set2);
                            }
                        }
                    }
                }
                return p064q2.y.f10150a;
            case 3:
                S.b bVar = (S.b) obj;
                List list = (List) ((E2.m) this.f635f).invoke(bVar, obj2);
                int size = list.size();
                for (int i13 = 0; i13 < size; i13++) {
                    Object obj7 = list.get(i13);
                    if (obj7 != null && (kVar = bVar.f3048e) != null && !kVar.a(obj7)) {
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
            case 4:
                Collection collection = (Set) obj;
                while (true) {
                    T.w wVar = (T.w) this.f635f;
                    AtomicReference atomicReference = wVar.f3331b;
                    Object obj8 = atomicReference.get();
                    if (obj8 == null) {
                        collectionQ = collection;
                    } else if (obj8 instanceof Set) {
                        collectionQ = p067r2.m.u(obj8, collection);
                    } else {
                        if (!(obj8 instanceof List)) {
                            C0103d.z("Unexpected notification");
                            throw null;
                        }
                        collectionQ = p067r2.l.Q((Collection) obj8, p016e1.f.l(collection));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj8, collectionQ)) {
                            if (T.w.a(wVar)) {
                                wVar.f3330a.invoke(new A.z(16, wVar));
                            }
                            return p064q2.y.f10150a;
                        }
                    } while (atomicReference.get() == obj8);
                }
                break;
            case 5:
                V.q qVar = (V.q) obj;
                V.q qVarC = (V.o) obj2;
                if (qVarC instanceof V.l) {
                    ?? r0 = ((V.l) qVarC).f3686c;
                    E2.A.d(3, r0);
                    V.n nVar = V.n.f3688a;
                    C0127p c0127p = (C0127p) this.f635f;
                    qVarC = V.a.c(c0127p, (V.q) r0.b(nVar, c0127p, 0));
                }
                return qVar.c(qVarC);
            case 6:
                float fFloatValue = ((Number) obj2).floatValue();
                ((p054o0.s) obj).a();
                ((E2.t) this.f635f).f878d = fFloatValue;
                return p064q2.y.f10150a;
            case 7:
                float fFloatValue2 = ((Number) obj).floatValue();
                float fFloatValue3 = ((Number) obj2).floatValue();
                C0727n0 c0727n0 = (C0727n0) this.f635f;
                AbstractC0180y.q(c0727n0.w0(), null, null, new C0723l0(c0727n0, fFloatValue2, fFloatValue3, null), 3);
                return Boolean.TRUE;
            case 8:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    List list2 = (List) this.f635f;
                    int size2 = list2.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        D2.e eVar = (D2.e) list2.get(i14);
                        int i15 = c0127p2.f2059P;
                        InterfaceC0812k.f11355c.getClass();
                        C0810i c0810i = C0811j.f11348c;
                        c0127p2.Z();
                        if (c0127p2.f2058O) {
                            c0127p2.m(c0810i);
                        } else {
                            c0127p2.i0();
                        }
                        C0809h c0809h = C0811j.f11352g;
                        if (c0127p2.f2058O || !E2.l.a(c0127p2.L(), Integer.valueOf(i15))) {
                            p046m0.a.h(i15, c0127p2, i15, c0809h);
                        }
                        eVar.invoke(c0127p2, 0);
                        c0127p2.q(true);
                    }
                }
                return p064q2.y.f10150a;
            case 9:
                return Integer.valueOf(((V.g) this.f635f).a(0, ((Number) obj).intValue(), (P0.k) obj2));
            case 10:
                C0127p c0127p3 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    ((R.a) this.f635f).b(P.f10801a, c0127p3, 6);
                }
                return p064q2.y.f10150a;
            case 11:
                p009c0.r rVar = (p009c0.r) obj;
                p019f0.b bVar2 = (p019f0.b) obj2;
                Z z3 = (Z) this.f635f;
                if (z3.f11290o.E()) {
                    h0 snapshotObserver = ((C0897t) p077u0.G.a(z3.f11290o)).getSnapshotObserver();
                    M m4 = Z.f11280H;
                    snapshotObserver.a(z3, C0806e.f11314h, new h3.e(z3, rVar, bVar2, i6));
                    z3.f11288F = false;
                } else {
                    z3.f11288F = true;
                }
                return p064q2.y.f10150a;
            case 12:
                C0127p c0127p4 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p4.C()) {
                    c0127p4.Q();
                } else {
                    ((AbstractC0860a) this.f635f).a(c0127p4, 0);
                }
                return p064q2.y.f10150a;
            default:
                ((m0) this.f635f).e(((p005b0.c) obj2).f7060a);
                return p064q2.y.f10150a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: D2.e */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0042a(D2.e eVar) {
        super(2);
        this.f634e = 3;
        this.f635f = (E2.m) eVar;
    }
}
