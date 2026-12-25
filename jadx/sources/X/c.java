package X;

import B0.f;
import B0.h;
import B0.n;
import B0.q;
import D0.C0048g;
import D0.G;
import P0.m;
import S2.l;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.lifecycle.InterfaceC0411e;
import androidx.lifecycle.InterfaceC0425t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p001a0.e;
import p013d1.r;
import p041l.C0631f;
import p041l.k;
import p041l.s;
import p041l.t;
import p057p.F;
import p064q2.y;
import p077u0.AbstractC0807f;
import p077u0.D;
import p077u0.Z;
import p081v0.C0897t;
import p081v0.G0;
import p081v0.K;
import p091y0.d;
import p091y0.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC0411e, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0897t f5217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f5218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f5219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f5220g = new s();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f5221h = new t();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f5222i = 100;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5223j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5224k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0631f f5225l = new C0631f(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final S2.e f5226m = l.a(1, 6, null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Handler f5227n = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s f5228o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f5229p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final s f5230q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public G0 f5231r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5232s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final F.t f5233t;

    public c(C0897t c0897t, e eVar) {
        this.f5217d = c0897t;
        this.f5218e = eVar;
        s sVar = k.f8754a;
        E2.l.c("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>", sVar);
        this.f5228o = sVar;
        this.f5230q = new s();
        n nVarA = c0897t.getSemanticsOwner().a();
        E2.l.c("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>", sVar);
        this.f5231r = new G0(nVarA, sVar);
        this.f5233t = new F.t(2, this);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x006c A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0073 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:13:0x002a, B:25:0x004e, B:28:0x005b, B:30:0x0063, B:32:0x006c, B:33:0x006f, B:35:0x0073, B:36:0x007c, B:20:0x003c), top: B:48:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x008d -> B:25:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(w2.c r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof X.b
            if (r0 == 0) goto L13
            r0 = r9
            X.b r0 = (X.b) r0
            int r1 = r0.f5216h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5216h = r1
            goto L18
        L13:
            X.b r0 = new X.b
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f5214f
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f5216h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            S2.c r2 = r0.f5213e
            X.c r5 = r0.f5212d
            p064q2.a.e(r9)     // Catch: java.lang.Throwable -> L2e
            goto L4e
        L2e:
            r9 = move-exception
            goto L9c
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            S2.c r2 = r0.f5213e
            X.c r5 = r0.f5212d
            p064q2.a.e(r9)     // Catch: java.lang.Throwable -> L2e
            goto L5b
        L40:
            p064q2.a.e(r9)
            S2.e r9 = r8.f5226m     // Catch: java.lang.Throwable -> L9a
            r9.getClass()     // Catch: java.lang.Throwable -> L9a
            S2.c r2 = new S2.c     // Catch: java.lang.Throwable -> L9a
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L9a
            r5 = r8
        L4e:
            r0.f5212d = r5     // Catch: java.lang.Throwable -> L2e
            r0.f5213e = r2     // Catch: java.lang.Throwable -> L2e
            r0.f5216h = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r2.b(r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L5b
            return r1
        L5b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L90
            r2.c()     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r5.e()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L6f
            r5.g()     // Catch: java.lang.Throwable -> L2e
        L6f:
            boolean r9 = r5.f5232s     // Catch: java.lang.Throwable -> L2e
            if (r9 != 0) goto L7c
            r5.f5232s = r4     // Catch: java.lang.Throwable -> L2e
            android.os.Handler r9 = r5.f5227n     // Catch: java.lang.Throwable -> L2e
            F.t r6 = r5.f5233t     // Catch: java.lang.Throwable -> L2e
            r9.post(r6)     // Catch: java.lang.Throwable -> L2e
        L7c:
            l.f r9 = r5.f5225l     // Catch: java.lang.Throwable -> L2e
            r9.clear()     // Catch: java.lang.Throwable -> L2e
            long r6 = r5.f5222i     // Catch: java.lang.Throwable -> L2e
            r0.f5212d = r5     // Catch: java.lang.Throwable -> L2e
            r0.f5213e = r2     // Catch: java.lang.Throwable -> L2e
            r0.f5216h = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = Q2.AbstractC0180y.f(r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L4e
            return r1
        L90:
            l.f r9 = r5.f5225l
            r9.clear()
            q2.y r9 = p064q2.y.f10150a
            return r9
        L98:
            r5 = r8
            goto L9c
        L9a:
            r9 = move-exception
            goto L98
        L9c:
            l.f r0 = r5.f5225l
            r0.clear()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.c.a(w2.c):java.lang.Object");
    }

    public final s d() {
        if (this.f5224k) {
            this.f5224k = false;
            this.f5228o = K.j(this.f5217d.getSemanticsOwner());
            this.f5229p = System.currentTimeMillis();
        }
        return this.f5228o;
    }

    public final boolean e() {
        return this.f5219f != null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[LOOP:0: B:13:0x0034->B:24:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0081 A[EDGE_INSN: B:77:0x0081->B:26:0x0081 BREAK  A[LOOP:0: B:13:0x0034->B:24:0x0075], SYNTHETIC] */
    public final void g() {
        String str;
        String str2;
        d dVar = this.f5219f;
        if (dVar != null && Build.VERSION.SDK_INT >= 29) {
            s sVar = this.f5220g;
            int i4 = sVar.f8782e;
            Object obj = dVar.f12700a;
            String str3 = "TREAT_AS_VIEW_TREE_APPEARED";
            char c4 = 7;
            long j4 = -9187201950435737472L;
            int i5 = 0;
            View view = dVar.f12701b;
            if (i4 != 0) {
                ArrayList arrayList = new ArrayList();
                Object[] objArr = sVar.f8780c;
                long[] jArr = sVar.f8778a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j5 = jArr[i6];
                        str2 = str3;
                        if ((((~j5) << 7) & j5 & j4) != j4) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j5 & 255) < 128) {
                                    arrayList.add((i) objArr[(i6 << 3) + i8]);
                                }
                                j5 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            }
                            if (i6 != length) {
                                break;
                            }
                            i6++;
                            str3 = str2;
                            j4 = -9187201950435737472L;
                        } else if (i6 != length) {
                            break;
                            break;
                        } else {
                            i6++;
                            str3 = str2;
                            j4 = -9187201950435737472L;
                        }
                    }
                } else {
                    str2 = "TREAT_AS_VIEW_TREE_APPEARED";
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    arrayList2.add(((i) arrayList.get(i9)).f12702a);
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 34) {
                    p091y0.c.a(F.d(obj), arrayList2);
                } else {
                    if (i10 >= 29) {
                        ViewStructure viewStructureB = p091y0.b.b(F.d(obj), view);
                        p091y0.a.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                        p091y0.b.d(F.d(obj), viewStructureB);
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            p091y0.b.d(F.d(obj), (ViewStructure) arrayList2.get(i11));
                        }
                        ViewStructure viewStructureB2 = p091y0.b.b(F.d(obj), view);
                        str3 = str2;
                        p091y0.a.a(viewStructureB2).putBoolean(str3, true);
                        p091y0.b.d(F.d(obj), viewStructureB2);
                    }
                    sVar.a();
                }
                str3 = str2;
                sVar.a();
            }
            t tVar = this.f5221h;
            if (tVar.f8787d != 0) {
                ArrayList arrayList3 = new ArrayList();
                int[] iArr = tVar.f8785b;
                long[] jArr2 = tVar.f8784a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j6 = jArr2[i12];
                        long[] jArr3 = jArr2;
                        str = str3;
                        if ((((~j6) << c4) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j6 & 255) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i12 << 3) + i14]));
                                }
                                j6 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            }
                        }
                        if (i12 == length2) {
                            break;
                        }
                        i12++;
                        jArr2 = jArr3;
                        str3 = str;
                        c4 = 7;
                    }
                } else {
                    str = str3;
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i15)).intValue()));
                }
                long[] jArr4 = new long[arrayList4.size()];
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    jArr4[i5] = ((Number) it.next()).longValue();
                    i5++;
                }
                int i16 = Build.VERSION.SDK_INT;
                if (i16 >= 34) {
                    p091y0.b.f(F.d(obj), p091y0.e.a(view), jArr4);
                } else if (i16 >= 29) {
                    ViewStructure viewStructureB3 = p091y0.b.b(F.d(obj), view);
                    p091y0.a.a(viewStructureB3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    p091y0.b.d(F.d(obj), viewStructureB3);
                    p091y0.b.f(F.d(obj), p091y0.e.a(view), jArr4);
                    ViewStructure viewStructureB4 = p091y0.b.b(F.d(obj), view);
                    p091y0.a.a(viewStructureB4).putBoolean(str, true);
                    p091y0.b.d(F.d(obj), viewStructureB4);
                }
                tVar.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[LOOP:1: B:14:0x0044->B:29:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0094 A[EDGE_INSN: B:48:0x0094->B:30:0x0094 BREAK  A[LOOP:1: B:14:0x0044->B:29:0x0091], SYNTHETIC] */
    public final void h(n nVar, G0 g4) {
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        for (int i4 = 0; i4 < size; i4++) {
            n nVar2 = (n) listH.get(i4);
            if (d().b(nVar2.f298g) && !g4.f11749b.c(nVar2.f298g)) {
                m(nVar2);
            }
        }
        s sVar = this.f5230q;
        int[] iArr = sVar.f8779b;
        long[] jArr = sVar.f8778a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j4 = jArr[i5];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i5 != length) {
                        break;
                        break;
                    }
                    i5++;
                } else {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j4) < 128) {
                            int i8 = iArr[(i5 << 3) + i7];
                            if (!d().b(i8)) {
                                s sVar2 = this.f5220g;
                                if (sVar2.c(i8)) {
                                    sVar2.h(i8);
                                } else {
                                    this.f5221h.a(i8);
                                }
                            }
                        }
                        j4 >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    } else if (i5 != length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        List listH2 = n.h(nVar, true, 4);
        int size2 = listH2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            n nVar3 = (n) listH2.get(i9);
            if (d().b(nVar3.f298g)) {
                int i10 = nVar3.f298g;
                if (sVar.b(i10)) {
                    Object objF = sVar.f(i10);
                    if (objF == null) {
                        r.s("node not present in pruned tree before this change");
                        throw null;
                    }
                    h(nVar3, (G0) objF);
                } else {
                    continue;
                }
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC0411e
    public final void i(InterfaceC0425t interfaceC0425t) {
        this.f5219f = (d) this.f5218e.a();
        m(this.f5217d.getSemanticsOwner().a());
        g();
    }

    @Override // androidx.lifecycle.InterfaceC0411e
    public final void j(InterfaceC0425t interfaceC0425t) {
        n(this.f5217d.getSemanticsOwner().a());
        g();
        this.f5219f = null;
    }

    public final void k(int i4, String str) {
        d dVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29 && (dVar = this.f5219f) != null) {
            long j4 = i4;
            Object obj = dVar.f12700a;
            AutofillId autofillIdA = i5 >= 29 ? p091y0.b.a(F.d(obj), p091y0.e.a(dVar.f12701b), j4) : null;
            if (autofillIdA == null) {
                r.s("Invalid content capture ID");
                throw null;
            }
            if (i5 >= 29) {
                p091y0.b.e(F.d(obj), autofillIdA, str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5 A[LOOP:1: B:18:0x0058->B:36:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0 A[EDGE_INSN: B:53:0x00a0->B:34:0x00a0 BREAK  A[LOOP:1: B:18:0x0058->B:36:0x00a5], SYNTHETIC] */
    public final void l(n nVar, G0 g4) {
        t tVar = new t();
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        int i4 = 0;
        while (true) {
            S2.e eVar = this.f5226m;
            y yVar = y.f10150a;
            C0631f c0631f = this.f5225l;
            D d4 = nVar.f294c;
            if (i4 >= size) {
                t tVar2 = g4.f11749b;
                int[] iArr = tVar2.f8785b;
                long[] jArr = tVar2.f8784a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j4 = jArr[i5];
                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i5 != length) {
                                break;
                                break;
                            }
                            i5++;
                        } else {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j4 & 255) < 128) {
                                    if (!tVar.c(iArr[(i5 << 3) + i8])) {
                                        if (c0631f.add(d4)) {
                                            eVar.l(yVar);
                                            return;
                                        }
                                        return;
                                    }
                                    i6 = 8;
                                }
                                j4 >>= i6;
                            }
                            if (i7 != i6) {
                                break;
                            } else if (i5 != length) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                }
                List listH2 = n.h(nVar, true, 4);
                int size2 = listH2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    n nVar2 = (n) listH2.get(i9);
                    if (d().b(nVar2.f298g)) {
                        Object objF = this.f5230q.f(nVar2.f298g);
                        if (objF == null) {
                            r.s("node not present in pruned tree before this change");
                            throw null;
                        }
                        l(nVar2, (G0) objF);
                    }
                }
                return;
            }
            n nVar3 = (n) listH.get(i4);
            if (d().b(nVar3.f298g)) {
                t tVar3 = g4.f11749b;
                int i10 = nVar3.f298g;
                if (!tVar3.c(i10)) {
                    if (c0631f.add(d4)) {
                        eVar.l(yVar);
                        return;
                    }
                    return;
                }
                tVar.a(i10);
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0182  */
    /* JADX WARN: Code duplicated, block: B:102:0x0185  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7 A[PHI: r10
      0x00a7: PHI (r10v5 android.view.autofill.AutofillId) = (r10v4 android.view.autofill.AutofillId), (r10v13 android.view.autofill.AutofillId) binds: [B:39:0x008b, B:44:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x0116  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    /* JADX WARN: Code duplicated, block: B:81:0x012b  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0150  */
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
    public final void m(n nVar) {
        D2.c cVar;
        int iNumberOfTrailingZeros;
        int i4;
        long j4;
        i iVar;
        B0.t tVar;
        B0.i iVar2;
        LinkedHashMap linkedHashMap;
        ViewStructure viewStructure;
        Bundle bundleA;
        Object obj;
        String str;
        Object obj2;
        List list;
        ViewStructure viewStructure2;
        Object obj3;
        C0048g c0048g;
        Object obj4;
        List list2;
        Object obj5;
        f fVar;
        G gL;
        n nVarJ;
        p005b0.d dVarU;
        Z zC;
        Z z3;
        String strV;
        D2.c cVar2;
        if (e()) {
            B0.i iVar3 = nVar.f295d;
            B0.t tVar2 = q.f338v;
            LinkedHashMap linkedHashMap2 = iVar3.f284d;
            Object obj6 = linkedHashMap2.get(tVar2);
            Object obj7 = null;
            obj7 = null;
            obj7 = null;
            obj7 = null;
            obj7 = null;
            if (obj6 == null) {
                obj6 = null;
            }
            Boolean bool = (Boolean) obj6;
            int i5 = 1;
            if (this.f5223j == 1 && E2.l.a(bool, Boolean.TRUE)) {
                Object obj8 = linkedHashMap2.get(h.f268k);
                if (obj8 == null) {
                    obj8 = null;
                }
                B0.a aVar = (B0.a) obj8;
                if (aVar != null && (cVar2 = (D2.c) aVar.f245b) != null) {
                }
            } else if (this.f5223j == 2 && E2.l.a(bool, Boolean.FALSE)) {
                Object obj9 = linkedHashMap2.get(h.f268k);
                if (obj9 == null) {
                    obj9 = null;
                }
                B0.a aVar2 = (B0.a) obj9;
                if (aVar2 != null && (cVar = (D2.c) aVar2.f245b) != null) {
                }
            }
            d dVar = this.f5219f;
            int i6 = nVar.f298g;
            if (dVar != null && (i4 = Build.VERSION.SDK_INT) >= 29) {
                AutofillId autofillIdA = p091y0.e.a(this.f5217d);
                n nVarJ2 = nVar.j();
                Object obj10 = dVar.f12700a;
                if (nVarJ2 != null) {
                    autofillIdA = i4 >= 29 ? p091y0.b.a(F.d(obj10), p091y0.e.a(dVar.f12701b), nVarJ2.f298g) : null;
                    if (autofillIdA != null) {
                        j4 = i6;
                        if (i4 >= 29) {
                            iVar = new i(p091y0.b.c(F.d(obj10), autofillIdA, j4));
                        } else {
                            iVar = null;
                        }
                        if (iVar != null) {
                            tVar = q.f314B;
                            iVar2 = nVar.f295d;
                            linkedHashMap = iVar2.f284d;
                            if (!linkedHashMap.containsKey(tVar)) {
                                viewStructure = iVar.f12702a;
                                bundleA = p091y0.h.a(viewStructure);
                                if (bundleA != null) {
                                    bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f5229p);
                                }
                                obj = linkedHashMap.get(q.f335s);
                                if (obj == null) {
                                    obj = null;
                                }
                                str = (String) obj;
                                if (str != null) {
                                    viewStructure.setId(i6, null, null, str);
                                }
                                obj2 = linkedHashMap.get(q.f336t);
                                if (obj2 == null) {
                                    obj2 = null;
                                }
                                list = (List) obj2;
                                viewStructure2 = iVar.f12702a;
                                if (list != null) {
                                    p091y0.h.b(viewStructure2, "android.widget.TextView");
                                    p091y0.h.e(viewStructure2, p046m0.d.J(list, "\n", null, 62));
                                }
                                obj3 = linkedHashMap.get(q.f339w);
                                if (obj3 == null) {
                                    obj3 = null;
                                }
                                c0048g = (C0048g) obj3;
                                if (c0048g != null) {
                                    p091y0.h.b(viewStructure2, "android.widget.EditText");
                                    p091y0.h.e(viewStructure2, c0048g);
                                }
                                obj4 = linkedHashMap.get(q.f317a);
                                if (obj4 == null) {
                                    obj4 = null;
                                }
                                list2 = (List) obj4;
                                if (list2 != null) {
                                    p091y0.h.c(viewStructure, p046m0.d.J(list2, "\n", null, 62));
                                }
                                obj5 = linkedHashMap.get(q.f334r);
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                fVar = (f) obj5;
                                if (fVar != null && (strV = K.v(fVar.f253a)) != null) {
                                    p091y0.h.b(viewStructure2, strV);
                                }
                                gL = K.l(iVar2);
                                if (gL != null) {
                                    D0.F f4 = gL.f615a;
                                    float fC = m.c(f4.f606b.f629a.f584b);
                                    P0.b bVar = f4.f611g;
                                    p091y0.h.f(viewStructure, bVar.p() * bVar.a() * fC, 0, 0, 0);
                                }
                                nVarJ = nVar.j();
                                dVarU = p005b0.d.f7061e;
                                if (nVarJ != null && (zC = nVar.c()) != null) {
                                    z3 = zC.V0().f3701p ? zC : null;
                                    if (z3 != null) {
                                        dVarU = AbstractC0807f.t(nVarJ.f292a, 8).u(z3, true);
                                    }
                                }
                                p091y0.h.d(viewStructure, (int) dVarU.f7062a, (int) dVarU.f7063b, 0, 0, (int) dVarU.c(), (int) dVarU.b());
                                obj7 = iVar;
                            }
                        }
                    }
                } else {
                    j4 = i6;
                    if (i4 >= 29) {
                        iVar = new i(p091y0.b.c(F.d(obj10), autofillIdA, j4));
                    } else {
                        iVar = null;
                    }
                    if (iVar != null) {
                        tVar = q.f314B;
                        iVar2 = nVar.f295d;
                        linkedHashMap = iVar2.f284d;
                        if (!linkedHashMap.containsKey(tVar)) {
                            viewStructure = iVar.f12702a;
                            bundleA = p091y0.h.a(viewStructure);
                            if (bundleA != null) {
                                bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f5229p);
                            }
                            obj = linkedHashMap.get(q.f335s);
                            if (obj == null) {
                                obj = null;
                            }
                            str = (String) obj;
                            if (str != null) {
                                viewStructure.setId(i6, null, null, str);
                            }
                            obj2 = linkedHashMap.get(q.f336t);
                            if (obj2 == null) {
                                obj2 = null;
                            }
                            list = (List) obj2;
                            viewStructure2 = iVar.f12702a;
                            if (list != null) {
                                p091y0.h.b(viewStructure2, "android.widget.TextView");
                                p091y0.h.e(viewStructure2, p046m0.d.J(list, "\n", null, 62));
                            }
                            obj3 = linkedHashMap.get(q.f339w);
                            if (obj3 == null) {
                                obj3 = null;
                            }
                            c0048g = (C0048g) obj3;
                            if (c0048g != null) {
                                p091y0.h.b(viewStructure2, "android.widget.EditText");
                                p091y0.h.e(viewStructure2, c0048g);
                            }
                            obj4 = linkedHashMap.get(q.f317a);
                            if (obj4 == null) {
                                obj4 = null;
                            }
                            list2 = (List) obj4;
                            if (list2 != null) {
                                p091y0.h.c(viewStructure, p046m0.d.J(list2, "\n", null, 62));
                            }
                            obj5 = linkedHashMap.get(q.f334r);
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            fVar = (f) obj5;
                            if (fVar != null) {
                                p091y0.h.b(viewStructure2, strV);
                            }
                            gL = K.l(iVar2);
                            if (gL != null) {
                                D0.F f5 = gL.f615a;
                                float fC2 = m.c(f5.f606b.f629a.f584b);
                                P0.b bVar2 = f5.f611g;
                                p091y0.h.f(viewStructure, bVar2.p() * bVar2.a() * fC2, 0, 0, 0);
                            }
                            nVarJ = nVar.j();
                            dVarU = p005b0.d.f7061e;
                            if (nVarJ != null) {
                                if (zC.V0().f3701p) {
                                }
                                if (z3 != null) {
                                    dVarU = AbstractC0807f.t(nVarJ.f292a, 8).u(z3, true);
                                }
                            }
                            p091y0.h.d(viewStructure, (int) dVarU.f7062a, (int) dVarU.f7063b, 0, 0, (int) dVarU.c(), (int) dVarU.b());
                            obj7 = iVar;
                        }
                    }
                }
            }
            if (obj7 != null) {
                t tVar3 = this.f5221h;
                if (tVar3.c(i6)) {
                    int iHashCode = Integer.hashCode(i6) * (-862048943);
                    int i7 = iHashCode ^ (iHashCode << 16);
                    int i8 = i7 & 127;
                    int i9 = tVar3.f8786c;
                    int i10 = (i7 >>> 7) & i9;
                    int i11 = 0;
                    loop0: while (true) {
                        long[] jArr = tVar3.f8784a;
                        int i12 = i10 >> 3;
                        int i13 = (i10 & 7) << 3;
                        long j5 = (((-i13) >> 63) & (jArr[i12 + i5] << (64 - i13))) | (jArr[i12] >>> i13);
                        long j6 = (((long) i8) * 72340172838076673L) ^ j5;
                        for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                            iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j7) >> 3) + i10) & i9;
                            if (tVar3.f8785b[iNumberOfTrailingZeros] == i6) {
                                break loop0;
                            }
                        }
                        if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                            iNumberOfTrailingZeros = -1;
                            break;
                        } else {
                            i11 += 8;
                            i10 = (i10 + i11) & i9;
                            i5 = 1;
                        }
                    }
                    if (iNumberOfTrailingZeros >= 0) {
                        tVar3.f(iNumberOfTrailingZeros);
                    }
                } else {
                    this.f5220g.i(i6, obj7);
                }
            }
            List listH = n.h(nVar, true, 4);
            int size = listH.size();
            for (int i14 = 0; i14 < size; i14++) {
                m((n) listH.get(i14));
            }
        }
    }

    public final void n(n nVar) {
        if (e()) {
            int i4 = nVar.f298g;
            s sVar = this.f5220g;
            if (sVar.c(i4)) {
                sVar.h(i4);
            } else {
                this.f5221h.a(i4);
            }
            List listH = n.h(nVar, true, 4);
            int size = listH.size();
            for (int i5 = 0; i5 < size; i5++) {
                n((n) listH.get(i5));
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f5227n.removeCallbacks(this.f5233t);
        this.f5219f = null;
    }
}
