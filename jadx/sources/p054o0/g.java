package p054o0;

import A.A;
import E2.l;
import L.d;
import N1.h;
import V.p;
import java.util.ArrayList;
import java.util.List;
import p005b0.c;
import p041l.n;
import p041l.o;
import p041l.y;
import p045m.a;
import p067r2.t;
import p069s0.r;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.Z;
import p077u0.k0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f9461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f9462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f9463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z f9464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f9465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9468i;

    public g(p pVar) {
        super(0);
        this.f9461b = pVar;
        h hVar = new h(7, false);
        hVar.f2612f = new long[2];
        this.f9462c = hVar;
        this.f9463d = new n(2);
        this.f9467h = true;
        this.f9468i = true;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:149:0x005a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:152:0x0015 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:154:0x0015 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:157:0x0054 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x004b */
    /* JADX WARN: Code duplicated, block: B:115:0x0246  */
    /* JADX WARN: Code duplicated, block: B:117:0x024e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0259  */
    /* JADX WARN: Code duplicated, block: B:124:0x0261  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:53:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v1, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p054o0.h
    public final boolean a(n nVar, r rVar, A a3, boolean z3) {
        n nVar2;
        h hVar;
        Object obj;
        boolean z4;
        boolean z5;
        boolean z6;
        i iVar;
        int i4;
        boolean zA = super.a(nVar, rVar, a3, z3);
        ?? F3 = this.f9461b;
        if (!F3.f3701p) {
            return true;
        }
        ?? dVar = 0;
        while (F3 != 0) {
            if (F3 instanceof k0) {
                this.f9464e = AbstractC0807f.t((k0) F3, 16);
            } else if ((F3.f3691f & 16) != 0 && (F3 instanceof AbstractC0815n)) {
                p pVar = ((AbstractC0815n) F3).f11357r;
                int i5 = 0;
                F3 = F3;
                dVar = dVar;
                while (pVar != null) {
                    if ((pVar.f3691f & 16) != 0) {
                        i5++;
                        dVar = dVar;
                        if (i5 == 1) {
                            F3 = pVar;
                        } else {
                            if (dVar == 0) {
                                dVar = new d(new p[16]);
                            }
                            if (F3 != 0) {
                                dVar.c(F3);
                                F3 = 0;
                            }
                            dVar.c(pVar);
                        }
                    }
                    pVar = pVar.f3694i;
                    F3 = F3;
                    dVar = dVar;
                }
                if (i5 == 1) {
                }
            }
            F3 = AbstractC0807f.f(dVar);
        }
        int iD = nVar.d();
        int i6 = 0;
        while (true) {
            nVar2 = this.f9463d;
            hVar = this.f9462c;
            if (i6 >= iD) {
                break;
            }
            long jA = nVar.a(i6);
            s sVar = (s) nVar.e(i6);
            if (hVar.f(jA)) {
                long j4 = sVar.f9494g;
                if (c.f(j4)) {
                    long j5 = sVar.f9490c;
                    if (c.f(j5)) {
                        List list = sVar.f9498k;
                        t tVar = t.f10570d;
                        if (list == null) {
                            list = tVar;
                        }
                        ArrayList arrayList = new ArrayList(list.size());
                        List list2 = sVar.f9498k;
                        if (list2 == null) {
                            list2 = tVar;
                        }
                        int size = list2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            int i8 = size;
                            d dVar2 = (d) list2.get(i7);
                            long j6 = jA;
                            long j7 = dVar2.f9452b;
                            if (c.f(j7)) {
                                Z z7 = this.f9464e;
                                l.b(z7);
                                arrayList.add(new d(dVar2.f9451a, z7.d1(rVar, j7), dVar2.f9453c));
                            }
                            i7++;
                            i6 = i6;
                            list2 = list2;
                            size = i8;
                            j5 = j5;
                            jA = j6;
                        }
                        i4 = i6;
                        Z z8 = this.f9464e;
                        l.b(z8);
                        long jD1 = z8.d1(rVar, j4);
                        Z z9 = this.f9464e;
                        l.b(z9);
                        s sVar2 = new s(sVar.f9488a, sVar.f9489b, z9.d1(rVar, j5), sVar.f9491d, sVar.f9492e, sVar.f9493f, jD1, sVar.f9495h, sVar.f9496i, arrayList, sVar.f9497j, sVar.f9499l);
                        sVar2.f9500m = sVar.f9500m;
                        nVar2.b(jA, sVar2);
                    } else {
                        i4 = i6;
                    }
                } else {
                    i4 = i6;
                }
            } else {
                i4 = i6;
            }
            i6 = i4 + 1;
            iD = iD;
            zA = zA;
        }
        boolean z10 = zA;
        if (nVar2.d() == 0) {
            hVar.f2611e = 0;
            this.f9469a.h();
            return true;
        }
        for (int i9 = hVar.f2611e - 1; -1 < i9; i9--) {
            long j8 = ((long[]) hVar.f2612f)[i9];
            if (nVar.f8757d) {
                int i10 = nVar.f8760g;
                long[] jArr = nVar.f8758e;
                Object[] objArr = nVar.f8759f;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    Object obj2 = objArr[i12];
                    if (obj2 != o.f8761a) {
                        if (i12 != i11) {
                            jArr[i11] = jArr[i12];
                            objArr[i11] = obj2;
                            objArr[i12] = null;
                        }
                        i11++;
                    }
                }
                nVar.f8757d = false;
                nVar.f8760g = i11;
            }
            if (a.b(nVar.f8758e, nVar.f8760g, j8) < 0) {
                hVar.k(i9);
            }
        }
        ArrayList arrayList2 = new ArrayList(nVar2.d());
        int iD2 = nVar2.d();
        for (int i13 = 0; i13 < iD2; i13++) {
            arrayList2.add(nVar2.e(i13));
        }
        i iVar2 = new i(arrayList2, a3);
        int size2 = arrayList2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i14);
            if (a3.o(((s) obj).f9488a)) {
                break;
            }
            i14++;
        }
        s sVar3 = (s) obj;
        if (sVar3 != null) {
            boolean z11 = sVar3.f9491d;
            if (z3) {
                z4 = false;
                if (!this.f9467h && (z11 || sVar3.f9495h)) {
                    Z z12 = this.f9464e;
                    l.b(z12);
                    boolean zF = q.f(sVar3, z12.f10626f);
                    z5 = true;
                    this.f9467h = !zF;
                }
                if (this.f9467h == this.f9466g && (q.d(iVar2.f9472c, 3) || q.d(iVar2.f9472c, 4) || q.d(iVar2.f9472c, 5))) {
                    iVar2.f9472c = this.f9467h ? 4 : 5;
                } else if (!q.d(iVar2.f9472c, 4) && this.f9466g && !this.f9468i) {
                    iVar2.f9472c = 3;
                } else if (q.d(iVar2.f9472c, 5) && this.f9467h && z11) {
                    iVar2.f9472c = 3;
                }
            } else {
                z4 = false;
                this.f9467h = false;
            }
            z5 = true;
            if (this.f9467h == this.f9466g) {
                if (!q.d(iVar2.f9472c, 4)) {
                    if (q.d(iVar2.f9472c, 5)) {
                        iVar2.f9472c = 3;
                    }
                } else if (q.d(iVar2.f9472c, 5)) {
                    iVar2.f9472c = 3;
                }
            } else if (!q.d(iVar2.f9472c, 4)) {
                if (q.d(iVar2.f9472c, 5)) {
                    iVar2.f9472c = 3;
                }
            } else if (q.d(iVar2.f9472c, 5)) {
                iVar2.f9472c = 3;
            }
        } else {
            z4 = false;
            z5 = true;
        }
        if (!z10 && q.d(iVar2.f9472c, 3) && (iVar = this.f9465f) != null) {
            ?? r4 = iVar.f9470a;
            int size3 = r4.size();
            ?? r5 = iVar2.f9470a;
            if (size3 != r5.size()) {
                z6 = z5;
                break;
            }
            int size4 = r5.size();
            ?? r7 = z4;
            while (true) {
                if (r7 >= size4) {
                    z6 = z4;
                    break;
                }
                if (!c.b(((s) r4.get(r7)).f9490c, ((s) r5.get(r7)).f9490c)) {
                    z6 = z5;
                    break;
                }
                r7++;
            }
        } else {
            z6 = z5;
            break;
        }
        this.f9465f = iVar2;
        return z6;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p054o0.h
    public final void c(A a3) {
        super.c(a3);
        i iVar = this.f9465f;
        if (iVar == null) {
            return;
        }
        this.f9466g = this.f9467h;
        ?? r4 = iVar.f9470a;
        int size = r4.size();
        for (int i4 = 0; i4 < size; i4++) {
            s sVar = (s) r4.get(i4);
            boolean z3 = sVar.f9491d;
            long j4 = sVar.f9488a;
            boolean zO = a3.o(j4);
            boolean z4 = this.f9467h;
            if ((!z3 && !zO) || (!z3 && !z4)) {
                h hVar = this.f9462c;
                int i5 = hVar.f2611e;
                for (int i6 = 0; i6 < i5; i6++) {
                    if (j4 == ((long[]) hVar.f2612f)[i6]) {
                        hVar.k(i6);
                        break;
                    }
                }
            }
        }
        this.f9467h = false;
        this.f9468i = q.d(iVar.f9472c, 5);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x004c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x005b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0019 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x0019 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x0055 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [V.p] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [V.p] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [V.p] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void f() {
        d dVar = this.f9469a;
        int i4 = dVar.f2478f;
        if (i4 > 0) {
            Object[] objArr = dVar.f2476d;
            int i5 = 0;
            do {
                ((g) objArr[i5]).f();
                i5++;
            } while (i5 < i4);
        }
        ?? F3 = this.f9461b;
        ?? dVar2 = 0;
        while (F3 != 0) {
            if (F3 instanceof k0) {
                ((k0) F3).f0();
            } else if ((F3.f3691f & 16) != 0 && (F3 instanceof AbstractC0815n)) {
                p pVar = ((AbstractC0815n) F3).f11357r;
                int i6 = 0;
                F3 = F3;
                dVar2 = dVar2;
                while (pVar != null) {
                    if ((pVar.f3691f & 16) != 0) {
                        i6++;
                        dVar2 = dVar2;
                        if (i6 == 1) {
                            F3 = pVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new d(new p[16]);
                            }
                            if (F3 != 0) {
                                dVar2.c(F3);
                                F3 = 0;
                            }
                            dVar2.c(pVar);
                        }
                    }
                    pVar = pVar.f3694i;
                    F3 = F3;
                    dVar2 = dVar2;
                }
                if (i6 == 1) {
                }
            }
            F3 = AbstractC0807f.f(dVar2);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x005d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:53:0x006c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:57:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x0066 */
    /* JADX WARN: Code duplicated, block: B:8:0x0010  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [V.p] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [V.p] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final boolean g(A a3) {
        d dVar;
        int i4;
        n nVar = this.f9463d;
        boolean z3 = true;
        if (nVar.d() == 0) {
            z3 = false;
        } else {
            p pVar = this.f9461b;
            if (pVar.f3701p) {
                i iVar = this.f9465f;
                l.b(iVar);
                Z z4 = this.f9464e;
                l.b(z4);
                long j4 = z4.f10626f;
                ?? F3 = pVar;
                ?? dVar2 = 0;
                while (F3 != 0) {
                    if (F3 instanceof k0) {
                        ((k0) F3).t0(iVar, j.f9475f, j4);
                    } else if ((F3.f3691f & 16) != 0 && (F3 instanceof AbstractC0815n)) {
                        p pVar2 = ((AbstractC0815n) F3).f11357r;
                        int i5 = 0;
                        F3 = F3;
                        dVar2 = dVar2;
                        while (pVar2 != null) {
                            if ((pVar2.f3691f & 16) != 0) {
                                i5++;
                                dVar2 = dVar2;
                                if (i5 == 1) {
                                    F3 = pVar2;
                                } else {
                                    if (dVar2 == 0) {
                                        dVar2 = new d(new p[16]);
                                    }
                                    if (F3 != 0) {
                                        dVar2.c(F3);
                                        F3 = 0;
                                    }
                                    dVar2.c(pVar2);
                                }
                            }
                            pVar2 = pVar2.f3694i;
                            F3 = F3;
                            dVar2 = dVar2;
                        }
                        if (i5 == 1) {
                        }
                    }
                    F3 = AbstractC0807f.f(dVar2);
                }
                if (pVar.f3701p && (i4 = (dVar = this.f9469a).f2478f) > 0) {
                    Object[] objArr = dVar.f2476d;
                    int i6 = 0;
                    do {
                        ((g) objArr[i6]).g(a3);
                        i6++;
                    } while (i6 < i4);
                }
            } else {
                z3 = false;
            }
        }
        c(a3);
        int i7 = nVar.f8760g;
        Object[] objArr2 = nVar.f8759f;
        for (int i8 = 0; i8 < i7; i8++) {
            objArr2[i8] = null;
        }
        nVar.f8760g = 0;
        nVar.f8757d = false;
        this.f9464e = null;
        return z3;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x005d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:64:0x00c5 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:76:0x006c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:78:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:80:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:83:0x0066 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:90:0x00d4 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:92:0x0092 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:94:0x0092 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:97:0x00ce */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [V.p] */
    /* JADX WARN: Type inference failed for: r0v5, types: [V.p] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [V.p] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [L.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [L.d] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [V.p] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [L.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean h(A a3, boolean z3) {
        d dVar;
        int i4;
        if (this.f9463d.d() == 0) {
            return false;
        }
        ?? F3 = this.f9461b;
        if (!F3.f3701p) {
            return false;
        }
        i iVar = this.f9465f;
        l.b(iVar);
        Z z4 = this.f9464e;
        l.b(z4);
        long j4 = z4.f10626f;
        ?? F4 = F3;
        ?? dVar2 = 0;
        while (F4 != 0) {
            if (F4 instanceof k0) {
                ((k0) F4).t0(iVar, j.f9473d, j4);
            } else if ((F4.f3691f & 16) != 0 && (F4 instanceof AbstractC0815n)) {
                p pVar = ((AbstractC0815n) F4).f11357r;
                int i5 = 0;
                F4 = F4;
                dVar2 = dVar2;
                while (pVar != null) {
                    if ((pVar.f3691f & 16) != 0) {
                        i5++;
                        dVar2 = dVar2;
                        if (i5 == 1) {
                            F4 = pVar;
                        } else {
                            if (dVar2 == 0) {
                                dVar2 = new d(new p[16]);
                            }
                            if (F4 != 0) {
                                dVar2.c(F4);
                                F4 = 0;
                            }
                            dVar2.c(pVar);
                        }
                    }
                    pVar = pVar.f3694i;
                    F4 = F4;
                    dVar2 = dVar2;
                }
                if (i5 == 1) {
                }
            }
            F4 = AbstractC0807f.f(dVar2);
        }
        if (F3.f3701p && (i4 = (dVar = this.f9469a).f2478f) > 0) {
            Object[] objArr = dVar.f2476d;
            int i6 = 0;
            do {
                g gVar = (g) objArr[i6];
                l.b(this.f9464e);
                gVar.h(a3, z3);
                i6++;
            } while (i6 < i4);
        }
        if (F3.f3701p) {
            ?? dVar3 = 0;
            while (F3 != 0) {
                if (F3 instanceof k0) {
                    ((k0) F3).t0(iVar, j.f9474e, j4);
                } else if ((F3.f3691f & 16) != 0 && (F3 instanceof AbstractC0815n)) {
                    p pVar2 = ((AbstractC0815n) F3).f11357r;
                    int i7 = 0;
                    F3 = F3;
                    dVar3 = dVar3;
                    while (pVar2 != null) {
                        if ((pVar2.f3691f & 16) != 0) {
                            i7++;
                            dVar3 = dVar3;
                            if (i7 == 1) {
                                F3 = pVar2;
                            } else {
                                if (dVar3 == 0) {
                                    dVar3 = new d(new p[16]);
                                }
                                if (F3 != 0) {
                                    dVar3.c(F3);
                                    F3 = 0;
                                }
                                dVar3.c(pVar2);
                            }
                        }
                        pVar2 = pVar2.f3694i;
                        F3 = F3;
                        dVar3 = dVar3;
                    }
                    if (i7 == 1) {
                    }
                }
                F3 = AbstractC0807f.f(dVar3);
            }
        }
        return true;
    }

    public final void i(long j4, y yVar) {
        h hVar = this.f9462c;
        int i4 = 0;
        if (hVar.f(j4) && yVar.b(this) < 0) {
            int i5 = hVar.f2611e;
            for (int i6 = 0; i6 < i5; i6++) {
                if (j4 == ((long[]) hVar.f2612f)[i6]) {
                    hVar.k(i6);
                    break;
                }
            }
            this.f9463d.c(j4);
        }
        d dVar = this.f9469a;
        int i7 = dVar.f2478f;
        if (i7 > 0) {
            Object[] objArr = dVar.f2476d;
            do {
                ((g) objArr[i4]).i(j4, yVar);
                i4++;
            } while (i4 < i7);
        }
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f9461b + ", children=" + this.f9469a + ", pointerIds=" + this.f9462c + ')';
    }
}
