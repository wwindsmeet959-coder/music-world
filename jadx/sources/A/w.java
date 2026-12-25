package A;

import C.X;
import C.b0;
import G1.C0082c;
import I0.AbstractC0095l;
import I0.C0084a;
import I0.C0085b;
import I0.C0088e;
import I0.C0089f;
import I0.C0090g;
import I0.C0091h;
import I0.C0092i;
import I0.C0096m;
import J.C0107f;
import J.C0109g;
import J.C0116j0;
import J.C0136u;
import J.C0147z0;
import J.EnumC0135t0;
import J.Y0;
import J0.C0148a;
import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.C0173q;
import Q2.EnumC0179x;
import T2.Q;
import android.content.ClipDescription;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import p009c0.AbstractC0514p;
import p009c0.C0507i;
import p009c0.C0512n;
import p013d1.AbstractC0558k;
import p013d1.AbstractC0563p;
import p028h1.C0603m;
import p053o.d0;
import p053o.f0;
import p053o.g0;
import p053o.h0;
import p057p.q0;
import p065r.C0714h;
import p065r.C0727n0;
import p065r.C0735s;
import p065r.C0738t0;
import p065r.C0739u;
import p065r.C0744w0;
import p065r.T;
import p069s0.P;
import p072t.S;
import p072t.m0;
import p077u0.AbstractC0807f;
import p081v0.AbstractC0871f0;
import p081v0.C0874h;
import p081v0.InterfaceC0865c0;
import p081v0.N0;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f106g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Object obj, Object obj2, int i4) {
        super(1);
        this.f104e = i4;
        this.f105f = obj;
        this.f106g = obj2;
    }

    private final Object d(Object obj) {
        I1.c cVar = (I1.c) this.f105f;
        Object obj2 = cVar.f1788b;
        C0164h c0164h = (C0164h) this.f106g;
        synchronized (obj2) {
            ((ArrayList) cVar.f1789c).remove(c0164h);
        }
        return p064q2.y.f10150a;
    }

    private final Object e(Object obj) {
        Throwable th = (Throwable) obj;
        C0147z0 c0147z0 = (C0147z0) this.f105f;
        Object obj2 = c0147z0.f2180b;
        Throwable th2 = (Throwable) this.f106g;
        synchronized (obj2) {
            if (th2 == null) {
                th2 = null;
            } else if (th != null) {
                try {
                    if (th instanceof CancellationException) {
                        th = null;
                    }
                    if (th != null) {
                        p064q2.a.a(th2, th);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            c0147z0.f2182d = th2;
            Q q4 = c0147z0.f2196r;
            EnumC0135t0 enumC0135t0 = EnumC0135t0.f2114d;
            q4.getClass();
            q4.i(null, enumC0135t0);
        }
        return p064q2.y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:200:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:203:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:205:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:228:0x0527  */
    /* JADX WARN: Code duplicated, block: B:231:0x0538  */
    /* JADX WARN: Code duplicated, block: B:233:0x0547  */
    /* JADX WARN: Code duplicated, block: B:256:0x0598  */
    /* JADX WARN: Code duplicated, block: B:259:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:261:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:265:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:267:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:271:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:273:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:274:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:276:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:278:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:280:0x0600  */
    /* JADX WARN: Code duplicated, block: B:281:0x0602  */
    /* JADX WARN: Code duplicated, block: B:283:0x060a  */
    /* JADX WARN: Code duplicated, block: B:288:0x0613  */
    /* JADX WARN: Code duplicated, block: B:291:0x0624  */
    /* JADX WARN: Code duplicated, block: B:293:0x0633  */
    /* JADX WARN: Code duplicated, block: B:371:0x079f  */
    /* JADX WARN: Code duplicated, block: B:389:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:390:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:410:0x085f  */
    /* JADX WARN: Code duplicated, block: B:466:0x04db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x054a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:480:0x05bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x060e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x0636 A[SYNTHETIC] */
    @Override // D2.c
    public final Object invoke(Object obj) throws Throwable {
        boolean z3;
        C0914b0 c0914b0;
        boolean z4;
        InterfaceC0865c0 interfaceC0865c0;
        p064q2.i iVar;
        Object k4;
        Object objB;
        ArrayList arrayList;
        int size;
        int i4;
        I0.y yVar;
        int size2;
        I0.y yVar2;
        I0.y yVar3;
        int i5;
        int size3;
        int i6;
        Object obj2;
        I0.y yVar4;
        int iF;
        int i7;
        Object obj3;
        int size4;
        int i8;
        Object obj4;
        int size5;
        int i9;
        Object obj5;
        I0.L l4;
        Typeface typefaceJ;
        int i10;
        String str;
        Typeface typeface;
        Typeface typefaceK;
        String strConcat;
        p064q2.y yVar5;
        p064q2.y yVar6;
        int i11 = 3;
        int i12 = 4;
        int i13 = 2;
        int i14 = 0;
        int i15 = 1;
        switch (this.f104e) {
            case 0:
                N2.i iVar2 = (N2.i) obj;
                E2.u uVar = (E2.u) this.f105f;
                if (uVar.f879d == -1) {
                    uVar.f879d = iVar2.b().f2462d;
                }
                ((E2.u) this.f106g).f879d = iVar2.b().f2463e + 1;
                return "";
            case 1:
                p054o0.s sVar = (p054o0.s) obj;
                long j4 = sVar.f9490c;
                C.r rVar = (C.r) this.f106g;
                G g4 = (G) this.f105f;
                X x3 = (X) g4.f30e;
                if (!x3.h() || x3.j().f2271a.f655a.length() == 0 || (c0914b0 = x3.f424d) == null || c0914b0.d() == null) {
                    z3 = false;
                } else {
                    g4.C(x3.j(), j4, false, rVar);
                    z3 = true;
                }
                if (z3) {
                    sVar.a();
                }
                return p064q2.y.f10150a;
            case 2:
                p061q.i iVar3 = (p061q.i) obj;
                X x4 = (X) this.f105f;
                boolean zB = D0.I.b(x4.j().f2272b);
                C0116j0 c0116j0 = x4.f430j;
                boolean z5 = !zB && ((Boolean) c0116j0.getValue()).booleanValue();
                p090y.r rVar2 = new p090y.r(1);
                p061q.n nVar = (p061q.n) this.f106g;
                p061q.i.b(iVar3, rVar2, z5, new b0(nVar, x4, 0));
                p061q.i.b(iVar3, new p090y.r(2), !zB, new b0(nVar, x4, 1));
                if (!((Boolean) c0116j0.getValue()).booleanValue() || (interfaceC0865c0 = x4.f426f) == null) {
                    z4 = false;
                } else {
                    ClipDescription primaryClipDescription = ((C0874h) interfaceC0865c0).f11925a.getPrimaryClipDescription();
                    if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                p061q.i.b(iVar3, new p090y.r(3), z4, new b0(nVar, x4, 2));
                p061q.i.b(iVar3, new p090y.r(4), D0.I.c(x4.j().f2272b) != x4.j().f2271a.f655a.length(), new b0(nVar, x4, i11));
                return p064q2.y.f10150a;
            case 3:
                D2.c cVar = (D2.c) obj;
                C0096m c0096m = (C0096m) this.f105f;
                I0.r rVar3 = c0096m.f1752d;
                I0.J j5 = (I0.J) this.f106g;
                C0085b c0085b = c0096m.f1749a;
                J j6 = c0096m.f1754f;
                rVar3.getClass();
                AbstractC0095l abstractC0095l = j5.f1711a;
                if (abstractC0095l instanceof I0.o) {
                    List list = ((I0.o) abstractC0095l).f1757f;
                    I0.y yVar7 = j5.f1712b;
                    int i16 = j5.f1713c;
                    ArrayList arrayList2 = new ArrayList(list.size());
                    int size6 = list.size();
                    for (int i17 = 0; i17 < size6; i17++) {
                        Object obj6 = list.get(i17);
                        C0084a c0084a = (C0084a) obj6;
                        if (E2.l.a(c0084a.f1720b, yVar7) && I0.s.a(c0084a.f1721c, i16)) {
                            arrayList2.add(obj6);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(list.size());
                        int size7 = list.size();
                        for (int i18 = 0; i18 < size7; i18++) {
                            Object obj7 = list.get(i18);
                            if (I0.s.a(((C0084a) obj7).f1721c, i16)) {
                                arrayList3.add(obj7);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            list = arrayList3;
                        }
                        int iCompareTo = yVar7.compareTo(I0.y.f1769e);
                        int i19 = yVar7.f1776d;
                        if (iCompareTo < 0) {
                            int size8 = list.size();
                            I0.y yVar8 = null;
                            I0.y yVar9 = null;
                            for (int i20 = 0; i20 < size8; i20++) {
                                I0.y yVar10 = ((C0084a) list.get(i20)).f1720b;
                                int iF2 = E2.l.f(yVar10.f1776d, i19);
                                int i21 = yVar10.f1776d;
                                if (iF2 < 0) {
                                    if (yVar8 == null || E2.l.f(i21, yVar8.f1776d) > 0) {
                                        yVar8 = yVar10;
                                    }
                                } else if (E2.l.f(i21, i19) <= 0) {
                                    yVar8 = yVar10;
                                    yVar9 = yVar8;
                                    if (yVar8 == null) {
                                        yVar8 = yVar9;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    size5 = list.size();
                                    for (i9 = 0; i9 < size5; i9++) {
                                        obj5 = list.get(i9);
                                        if (E2.l.a(((C0084a) obj5).f1720b, yVar8)) {
                                            arrayList.add(obj5);
                                        }
                                    }
                                } else if (yVar9 == null || E2.l.f(i21, yVar9.f1776d) < 0) {
                                    yVar9 = yVar10;
                                }
                            }
                            if (yVar8 == null) {
                                yVar8 = yVar9;
                            }
                            arrayList = new ArrayList(list.size());
                            size5 = list.size();
                            while (i9 < size5) {
                                obj5 = list.get(i9);
                                if (E2.l.a(((C0084a) obj5).f1720b, yVar8)) {
                                    arrayList.add(obj5);
                                }
                            }
                        } else {
                            I0.y yVar11 = I0.y.f1770f;
                            if (yVar7.compareTo(yVar11) > 0) {
                                int size9 = list.size();
                                I0.y yVar12 = null;
                                I0.y yVar13 = null;
                                for (int i22 = 0; i22 < size9; i22++) {
                                    I0.y yVar14 = ((C0084a) list.get(i22)).f1720b;
                                    int iF3 = E2.l.f(yVar14.f1776d, i19);
                                    int i23 = yVar14.f1776d;
                                    if (iF3 < 0) {
                                        if (yVar12 == null || E2.l.f(i23, yVar12.f1776d) > 0) {
                                            yVar12 = yVar14;
                                        }
                                    } else if (E2.l.f(i23, i19) <= 0) {
                                        yVar12 = yVar14;
                                        yVar13 = yVar12;
                                        if (yVar13 != null) {
                                            yVar12 = yVar13;
                                        }
                                        arrayList = new ArrayList(list.size());
                                        size4 = list.size();
                                        for (i8 = 0; i8 < size4; i8++) {
                                            obj4 = list.get(i8);
                                            if (E2.l.a(((C0084a) obj4).f1720b, yVar12)) {
                                                arrayList.add(obj4);
                                            }
                                        }
                                    } else if (yVar13 == null || E2.l.f(i23, yVar13.f1776d) < 0) {
                                        yVar13 = yVar14;
                                    }
                                }
                                if (yVar13 != null) {
                                    yVar12 = yVar13;
                                }
                                arrayList = new ArrayList(list.size());
                                size4 = list.size();
                                while (i8 < size4) {
                                    obj4 = list.get(i8);
                                    if (E2.l.a(((C0084a) obj4).f1720b, yVar12)) {
                                        arrayList.add(obj4);
                                    }
                                }
                            } else {
                                int size10 = list.size();
                                I0.y yVar15 = null;
                                I0.y yVar16 = null;
                                for (int i24 = 0; i24 < size10; i24++) {
                                    I0.y yVar17 = ((C0084a) list.get(i24)).f1720b;
                                    if (E2.l.f(yVar17.f1776d, yVar11.f1776d) <= 0) {
                                        int iF4 = E2.l.f(yVar17.f1776d, i19);
                                        int i25 = yVar17.f1776d;
                                        if (iF4 < 0) {
                                            if (yVar15 == null || E2.l.f(i25, yVar15.f1776d) > 0) {
                                                yVar15 = yVar17;
                                            }
                                        } else if (E2.l.f(i25, i19) <= 0) {
                                            yVar15 = yVar17;
                                            yVar16 = yVar15;
                                            if (yVar16 != null) {
                                                yVar15 = yVar16;
                                            }
                                            arrayList = new ArrayList(list.size());
                                            size = list.size();
                                            for (i4 = 0; i4 < size; i4++) {
                                                obj3 = list.get(i4);
                                                if (E2.l.a(((C0084a) obj3).f1720b, yVar15)) {
                                                    arrayList.add(obj3);
                                                }
                                            }
                                            if (arrayList.isEmpty()) {
                                                yVar = I0.y.f1770f;
                                                size2 = list.size();
                                                yVar2 = null;
                                                yVar3 = null;
                                                for (i5 = 0; i5 < size2; i5++) {
                                                    yVar4 = ((C0084a) list.get(i5)).f1720b;
                                                    if (yVar != null || E2.l.f(yVar4.f1776d, yVar.f1776d) >= 0) {
                                                        iF = E2.l.f(yVar4.f1776d, i19);
                                                        i7 = yVar4.f1776d;
                                                        if (iF < 0) {
                                                            if (yVar2 != null || E2.l.f(i7, yVar2.f1776d) > 0) {
                                                                yVar2 = yVar4;
                                                            }
                                                        } else if (E2.l.f(i7, i19) <= 0) {
                                                            yVar2 = yVar4;
                                                            yVar3 = yVar2;
                                                            if (yVar3 != null) {
                                                                yVar2 = yVar3;
                                                            }
                                                            arrayList = new ArrayList(list.size());
                                                            size3 = list.size();
                                                            for (i6 = 0; i6 < size3; i6++) {
                                                                obj2 = list.get(i6);
                                                                if (E2.l.a(((C0084a) obj2).f1720b, yVar2)) {
                                                                    arrayList.add(obj2);
                                                                }
                                                            }
                                                        } else if (yVar3 != null || E2.l.f(i7, yVar3.f1776d) < 0) {
                                                            yVar3 = yVar4;
                                                        }
                                                    }
                                                }
                                                if (yVar3 != null) {
                                                    yVar2 = yVar3;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i6 < size3) {
                                                    obj2 = list.get(i6);
                                                    if (E2.l.a(((C0084a) obj2).f1720b, yVar2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            }
                                        } else if (yVar16 == null || E2.l.f(i25, yVar16.f1776d) < 0) {
                                            yVar16 = yVar17;
                                        }
                                    }
                                }
                                if (yVar16 != null) {
                                    yVar15 = yVar16;
                                }
                                arrayList = new ArrayList(list.size());
                                size = list.size();
                                while (i4 < size) {
                                    obj3 = list.get(i4);
                                    if (E2.l.a(((C0084a) obj3).f1720b, yVar15)) {
                                        arrayList.add(obj3);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    yVar = I0.y.f1770f;
                                    size2 = list.size();
                                    yVar2 = null;
                                    yVar3 = null;
                                    while (i5 < size2) {
                                        yVar4 = ((C0084a) list.get(i5)).f1720b;
                                        if (yVar != null) {
                                            iF = E2.l.f(yVar4.f1776d, i19);
                                            i7 = yVar4.f1776d;
                                            if (iF < 0) {
                                                if (yVar2 != null) {
                                                    yVar2 = yVar4;
                                                } else {
                                                    yVar2 = yVar4;
                                                }
                                            } else if (E2.l.f(i7, i19) <= 0) {
                                                yVar2 = yVar4;
                                                yVar3 = yVar2;
                                                if (yVar3 != null) {
                                                    yVar2 = yVar3;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i6 < size3) {
                                                    obj2 = list.get(i6);
                                                    if (E2.l.a(((C0084a) obj2).f1720b, yVar2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else if (yVar3 != null) {
                                                yVar3 = yVar4;
                                            } else {
                                                yVar3 = yVar4;
                                            }
                                        } else {
                                            iF = E2.l.f(yVar4.f1776d, i19);
                                            i7 = yVar4.f1776d;
                                            if (iF < 0) {
                                                if (yVar2 != null) {
                                                    yVar2 = yVar4;
                                                } else {
                                                    yVar2 = yVar4;
                                                }
                                            } else if (E2.l.f(i7, i19) <= 0) {
                                                yVar2 = yVar4;
                                                yVar3 = yVar2;
                                                if (yVar3 != null) {
                                                    yVar2 = yVar3;
                                                }
                                                arrayList = new ArrayList(list.size());
                                                size3 = list.size();
                                                while (i6 < size3) {
                                                    obj2 = list.get(i6);
                                                    if (E2.l.a(((C0084a) obj2).f1720b, yVar2)) {
                                                        arrayList.add(obj2);
                                                    }
                                                }
                                            } else if (yVar3 != null) {
                                                yVar3 = yVar4;
                                            } else {
                                                yVar3 = yVar4;
                                            }
                                        }
                                    }
                                    if (yVar3 != null) {
                                        yVar2 = yVar3;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    size3 = list.size();
                                    while (i6 < size3) {
                                        obj2 = list.get(i6);
                                        if (E2.l.a(((C0084a) obj2).f1720b, yVar2)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                        arrayList2 = arrayList;
                    }
                    C0091h c0091h = rVar3.f1761a;
                    if (arrayList2.size() > 0) {
                        C0084a c0084a2 = (C0084a) arrayList2.get(0);
                        c0084a2.getClass();
                        synchronized (((I0.E) c0091h.f1746g)) {
                            try {
                                c0085b.getClass();
                                C0090g c0090g = new C0090g(c0084a2);
                                C0089f c0089f = (C0089f) ((H0.b) c0091h.f1744e).a(c0090g);
                                if (c0089f == null) {
                                    c0089f = (C0089f) ((H0.c) c0091h.f1745f).a(c0090g);
                                }
                                if (c0089f != null) {
                                    objB = c0089f.f1741a;
                                } else {
                                    try {
                                        objB = c0085b.b(c0084a2);
                                        c0091h.getClass();
                                        c0085b.getClass();
                                        C0090g c0090g2 = new C0090g(c0084a2);
                                        synchronized (((I0.E) c0091h.f1746g)) {
                                            try {
                                                if (objB == null) {
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    } catch (Exception e4) {
                                        throw new IllegalStateException("Unable to load font " + c0084a2, e4);
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                            break;
                        }
                        if (objB == null) {
                            throw new IllegalStateException("Unable to load font " + c0084a2);
                        }
                        iVar = new p064q2.i(null, android.support.v4.media.session.b.Y(j5.f1714d, objB, c0084a2, j5.f1712b, j5.f1713c));
                    } else {
                        iVar = new p064q2.i(null, j6.invoke(j5));
                    }
                    List list2 = (List) iVar.f10128d;
                    Object obj8 = iVar.f10129e;
                    if (list2 == null) {
                        k4 = new I0.L(obj8, true);
                    } else {
                        C0088e c0088e = new C0088e(list2, obj8, j5, rVar3.f1761a, cVar, c0085b);
                        AbstractC0180y.q(rVar3.f1762b, null, EnumC0179x.f2999g, new I0.p(c0088e, null), 1);
                        k4 = new I0.K(c0088e);
                    }
                } else {
                    k4 = null;
                }
                if (k4 != null) {
                    return k4;
                }
                G g5 = ((C0096m) this.f105f).f1753e;
                I0.J j7 = (I0.J) this.f106g;
                g5.getClass();
                AbstractC0095l abstractC0095l2 = j7.f1711a;
                boolean z6 = abstractC0095l2 == null ? true : abstractC0095l2 instanceof C0092i;
                I0.E e5 = (I0.E) g5.f30e;
                int i26 = j7.f1713c;
                I0.y yVar18 = j7.f1712b;
                if (!z6) {
                    if (abstractC0095l2 instanceof I0.A) {
                        I0.A a3 = (I0.A) abstractC0095l2;
                        switch (e5.f1708d) {
                            case 0:
                                a3.getClass();
                                typefaceJ = I0.E.j(androidx.media3.common.C.SANS_SERIF_NAME, yVar18, i26);
                                break;
                            default:
                                a3.getClass();
                                int i27 = yVar18.f1776d / 100;
                                if (i27 < 0 || i27 >= 2) {
                                    if (2 <= i27) {
                                        i10 = 4;
                                        if (i27 < 4) {
                                            str = "sans-serif-light";
                                        }
                                    } else {
                                        i10 = 4;
                                    }
                                    if (i27 == i10) {
                                        str = androidx.media3.common.C.SANS_SERIF_NAME;
                                    } else if (i27 == 5) {
                                        str = "sans-serif-medium";
                                    } else if ((6 > i27 || i27 >= 8) && 8 <= i27 && i27 < 11) {
                                        str = "sans-serif-black";
                                    } else {
                                        str = androidx.media3.common.C.SANS_SERIF_NAME;
                                    }
                                } else {
                                    str = "sans-serif-thin";
                                }
                                if (str.length() == 0) {
                                    typefaceK = null;
                                } else {
                                    Typeface typefaceK2 = I0.E.k(str, yVar18, i26);
                                    if (E2.l.a(typefaceK2, Typeface.create(Typeface.DEFAULT, G2.a.v(yVar18, i26)))) {
                                        typeface = null;
                                    } else {
                                        typeface = null;
                                        if (!E2.l.a(typefaceK2, I0.E.k(null, yVar18, i26))) {
                                            typefaceK = typefaceK2;
                                        }
                                    }
                                    typefaceK = typeface;
                                }
                                if (typefaceK == null) {
                                    typefaceK = I0.E.k(androidx.media3.common.C.SANS_SERIF_NAME, yVar18, i26);
                                }
                                typefaceJ = typefaceK;
                                break;
                        }
                    } else {
                        l4 = null;
                    }
                    if (l4 != null) {
                        return l4;
                    }
                    throw new IllegalStateException("Could not load font");
                }
                switch (e5.f1708d) {
                    case 0:
                        typefaceJ = I0.E.j(null, yVar18, i26);
                        break;
                    default:
                        typefaceJ = I0.E.k(null, yVar18, i26);
                        break;
                }
                l4 = new I0.L(typefaceJ, true);
                if (l4 != null) {
                    return l4;
                }
                throw new IllegalStateException("Could not load font");
            case 4:
                I0.M m4 = (I0.M) obj;
                A a4 = (A) this.f105f;
                I0.E e6 = (I0.E) a4.f1e;
                I0.J j8 = (I0.J) this.f106g;
                synchronized (e6) {
                    try {
                        if (m4.b()) {
                            ((H0.b) a4.f2f).b(j8, m4);
                        } else {
                            ((H0.b) a4.f2f).c(j8);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return p064q2.y.f10150a;
            case 5:
                C0109g c0109g = (C0109g) this.f105f;
                Object obj9 = c0109g.f2004e;
                C0107f c0107f = (C0107f) this.f106g;
                synchronized (obj9) {
                    c0109g.f2006g.remove(c0107f);
                    if (c0109g.f2006g.isEmpty()) {
                        c0109g.f2008i.set(0);
                    }
                    break;
                }
                return p064q2.y.f10150a;
            case 6:
                return d(obj);
            case 7:
                return e(obj);
            case 8:
                ((C0136u) this.f105f).x(obj);
                p041l.D d4 = (p041l.D) this.f106g;
                if (d4 != null) {
                    d4.a(obj);
                }
                return p064q2.y.f10150a;
            case 9:
                J0.i iVar4 = (J0.i) obj;
                String str2 = ((J0.i) this.f105f) == iVar4 ? " > " : "   ";
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                ((A) this.f106g).getClass();
                if (iVar4 instanceof C0148a) {
                    StringBuilder sb2 = new StringBuilder("CommitTextCommand(text.length=");
                    C0148a c0148a = (C0148a) iVar4;
                    sb2.append(c0148a.f2209a.f655a.length());
                    sb2.append(", newCursorPosition=");
                    strConcat = B.j.l(sb2, c0148a.f2210b, ')');
                } else if (iVar4 instanceof J0.u) {
                    StringBuilder sb3 = new StringBuilder("SetComposingTextCommand(text.length=");
                    J0.u uVar2 = (J0.u) iVar4;
                    sb3.append(uVar2.f2267a.f655a.length());
                    sb3.append(", newCursorPosition=");
                    strConcat = B.j.l(sb3, uVar2.f2268b, ')');
                } else if ((iVar4 instanceof J0.t) || (iVar4 instanceof J0.g) || (iVar4 instanceof J0.h) || (iVar4 instanceof J0.v)) {
                    strConcat = iVar4.toString();
                } else if (iVar4 instanceof J0.k) {
                    ((J0.k) iVar4).getClass();
                    strConcat = "FinishComposingTextCommand()";
                } else if (iVar4 instanceof J0.f) {
                    ((J0.f) iVar4).getClass();
                    strConcat = "DeleteAllCommand()";
                } else {
                    String strB = E2.x.a(iVar4.getClass()).b();
                    if (strB == null) {
                        strB = "{anonymous EditCommand}";
                    }
                    strConcat = "Unknown EditCommand: ".concat(strB);
                }
                sb.append(strConcat);
                return sb.toString();
            case 10:
                S0.t tVar = (S0.t) this.f105f;
                tVar.setPositionProvider((S0.w) this.f106g);
                tVar.l();
                return new S0.d();
            case 11:
                return ((C0082c) this.f105f).invoke(((List) this.f106g).get(((Number) obj).intValue()));
            case 12:
                int iIntValue = ((Number) obj).intValue();
                return ((C0173q) this.f105f).invoke(Integer.valueOf(iIntValue), ((List) this.f106g).get(iIntValue));
            case 13:
                ((CancellationSignal) this.f105f).cancel();
                ((Q2.B) this.f106g).b(null);
                return p064q2.y.f10150a;
            case 14:
                P.h((P) obj, (p069s0.Q) this.f105f, ((C0512n) this.f106g).f7282q);
                return p064q2.y.f10150a;
            case 15:
                P.h((P) obj, (p069s0.Q) this.f105f, ((p009c0.Q) this.f106g).f7244H);
                return p064q2.y.f10150a;
            case 16:
                Throwable th4 = (Throwable) obj;
                ((J) this.f105f).invoke(th4);
                C0603m c0603m = (C0603m) this.f106g;
                ((S2.e) c0603m.f8135f).i(th4, false);
                do {
                    Object objG = ((S2.e) c0603m.f8135f).g();
                    if (objG instanceof S2.k) {
                        objG = null;
                    }
                    yVar5 = p064q2.y.f10150a;
                    if (objG != null) {
                        p028h1.L.f8032e.invoke(objG, th4);
                        yVar6 = yVar5;
                    } else {
                        yVar6 = null;
                    }
                } while (yVar6 != null);
                return yVar5;
            case 17:
                p053o.H h4 = (p053o.H) this.f105f;
                L.d dVar = h4.f9179a;
                p053o.E e7 = (p053o.E) this.f106g;
                dVar.c(e7);
                h4.f9180b.setValue(Boolean.TRUE);
                return new p053o.J(h4, e7, i14);
            case 18:
                AbstractC0180y.q((V2.c) this.f105f, null, EnumC0179x.f2999g, new f0((h0) this.f106g, null), 1);
                return new g0();
            case 19:
                h0 h0Var = (h0) this.f105f;
                T.t tVar2 = h0Var.f9355j;
                h0 h0Var2 = (h0) this.f106g;
                tVar2.add(h0Var2);
                return new p053o.J(h0Var, h0Var2, i15);
            case 20:
                return new p053o.J((h0) this.f105f, (p053o.b0) this.f106g, i13);
            case 21:
                h0 h0Var3 = (h0) this.f105f;
                T.t tVar3 = h0Var3.f9354i;
                d0 d0Var = (d0) this.f106g;
                tVar3.add(d0Var);
                return new p053o.J(h0Var3, d0Var, i11);
            case 22:
                p077u0.F f4 = (p077u0.F) obj;
                f4.c();
                p015e0.d.d0(f4, ((p009c0.E) this.f105f).f7201a, (AbstractC0514p) this.f106g, 0.0f, null, 60);
                return p064q2.y.f10150a;
            case 23:
                p077u0.F f5 = (p077u0.F) obj;
                f5.c();
                p015e0.d.d0(f5, (C0507i) this.f105f, (AbstractC0514p) this.f106g, 0.0f, null, 60);
                return p064q2.y.f10150a;
            case 24:
                ((p068s.i) this.f105f).b((p068s.h) this.f106g);
                return p064q2.y.f10150a;
            case 25:
                ((p054o0.h) this.f105f).f9469a.n((C0714h) this.f106g);
                return p064q2.y.f10150a;
            case 26:
                p058p0.c cVar2 = (p058p0.c) this.f105f;
                p013d1.L.b(cVar2, (p054o0.s) obj);
                Y0 y3 = AbstractC0871f0.f11917q;
                C0727n0 c0727n0 = (C0727n0) this.f106g;
                float fA = ((N0) AbstractC0807f.i(c0727n0, y3)).a();
                long jM = E1.b.m(fA, fA);
                if (P0.o.b(jM) <= 0.0f || P0.o.c(jM) <= 0.0f) {
                    p013d1.r.r("maximumVelocity should be a positive value. You specified=" + ((Object) P0.o.f(jM)));
                    throw null;
                }
                float fB = P0.o.b(jM);
                p058p0.b bVar = cVar2.f10000a;
                float fB2 = bVar.b(fB);
                float fC = P0.o.c(jM);
                p058p0.b bVar2 = cVar2.f10001b;
                long jM2 = E1.b.m(fB2, bVar2.b(fC));
                p058p0.a[] aVarArr = bVar.f9995d;
                p067r2.k.F(aVarArr, 0, aVarArr.length);
                bVar.f9996e = 0;
                p058p0.a[] aVarArr2 = bVar2.f9995d;
                p067r2.k.F(aVarArr2, 0, aVarArr2.length);
                bVar2.f9996e = 0;
                cVar2.f10002c = 0L;
                S2.e eVar = c0727n0.f10461w;
                if (eVar != null) {
                    int i28 = p065r.P.f10289a;
                    eVar.l(new C0739u(E1.b.m(Float.isNaN(P0.o.b(jM2)) ? 0.0f : P0.o.b(jM2), Float.isNaN(P0.o.c(jM2)) ? 0.0f : P0.o.c(jM2))));
                }
                return p064q2.y.f10150a;
            case 27:
                long j9 = ((C0735s) obj).f10485a;
                long jA = ((C0744w0) this.f106g).f10512d == T.f10319e ? p005b0.c.a(1, j9, 0.0f) : p005b0.c.a(2, j9, 0.0f);
                C0744w0 c0744w0 = ((C0738t0) this.f105f).f10495a;
                c0744w0.f10515g = 1;
                q0 q0Var = c0744w0.f10510b;
                if (q0Var == null || !(c0744w0.f10509a.d() || c0744w0.f10509a.a())) {
                    C0744w0.a(c0744w0, c0744w0.f10516h, jA, 1);
                } else {
                    q0Var.e(jA, c0744w0.f10515g, c0744w0.f10518j);
                }
                return p064q2.y.f10150a;
            case 28:
                ((Number) obj).longValue();
                p065r.Y0 y4 = (p065r.Y0) this.f105f;
                float f6 = y4.f10363e;
                y4.f10363e = 0.0f;
                ((D2.c) this.f106g).invoke(Float.valueOf(f6));
                return p064q2.y.f10150a;
            default:
                m0 m0Var = (m0) this.f105f;
                int i29 = m0Var.f10902s;
                View view = (View) this.f106g;
                if (i29 == 0) {
                    int i30 = AbstractC0563p.f7539a;
                    S s3 = m0Var.f10903t;
                    AbstractC0558k.b(view, s3);
                    if (view.isAttachedToWindow()) {
                        view.requestApplyInsets();
                    }
                    view.addOnAttachStateChangeListener(s3);
                    AbstractC0563p.a(view, s3);
                }
                m0Var.f10902s++;
                return new p053o.J(m0Var, view, i12);
        }
    }
}
