package p001a0;

import D2.a;
import E2.j;
import L.d;
import V.p;
import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.focus.b;
import p008c.z;
import p013d1.r;
import p041l.D;
import p064q2.y;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p081v0.C0897t;
import p091y0.f;
import p091y0.g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e extends j implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f5556l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, Object obj, Class cls, String str, String str2, int i5, int i6) {
        super(i4, i5, cls, obj, str, str2);
        this.f5556l = i6;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v8, resolved type: a0.c */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // D2.a
    public final Object a() {
        D d4;
        f fVar;
        D d5;
        Object[] objArr;
        long[] jArr;
        Object[] objArr2;
        long[] jArr2;
        d dVar;
        D d6;
        f fVar2;
        D d7;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        int i4;
        d dVar2;
        Object[] objArr5;
        long[] jArr5;
        ContentCaptureSession contentCaptureSessionA;
        switch (this.f5556l) {
            case 0:
                f fVar3 = (f) this.f862e;
                D d8 = fVar3.f5561e;
                Object[] objArr6 = d8.f8716b;
                long[] jArr6 = d8.f8715a;
                int length = jArr6.length - 2;
                char c4 = 7;
                long j4 = -9187201950435737472L;
                D d9 = fVar3.f5559c;
                int i5 = 8;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j5 = jArr6[i6];
                        if ((((~j5) << c4) & j5 & j4) != j4) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j5 & 255) < 128) {
                                    p pVar = (p) ((n) objArr6[(i6 << 3) + i8]);
                                    p pVarF = pVar.f3689d;
                                    if (pVarF.f3701p) {
                                        d dVar3 = null;
                                        while (pVarF != null) {
                                            if (pVarF instanceof t) {
                                                d9.a((t) pVarF);
                                            } else {
                                                if ((pVarF.f3691f & 1024) != 0 && (pVarF instanceof AbstractC0815n)) {
                                                    p pVar2 = ((AbstractC0815n) pVarF).f11357r;
                                                    objArr5 = objArr6;
                                                    int i9 = 0;
                                                    while (pVar2 != null) {
                                                        long[] jArr7 = jArr6;
                                                        if ((pVar2.f3691f & 1024) != 0) {
                                                            i9++;
                                                            if (i9 == 1) {
                                                                pVarF = pVar2;
                                                            } else {
                                                                if (dVar3 == null) {
                                                                    dVar3 = new d(new p[16]);
                                                                }
                                                                if (pVarF != null) {
                                                                    dVar3.c(pVarF);
                                                                    pVarF = null;
                                                                }
                                                                dVar3.c(pVar2);
                                                                i9 = i9;
                                                            }
                                                        }
                                                        pVar2 = pVar2.f3694i;
                                                        jArr6 = jArr7;
                                                    }
                                                    jArr5 = jArr6;
                                                    if (i9 == 1) {
                                                    }
                                                    objArr6 = objArr5;
                                                    jArr6 = jArr5;
                                                }
                                                pVarF = AbstractC0807f.f(dVar3);
                                                objArr6 = objArr5;
                                                jArr6 = jArr5;
                                            }
                                            objArr5 = objArr6;
                                            jArr5 = jArr6;
                                            pVarF = AbstractC0807f.f(dVar3);
                                            objArr6 = objArr5;
                                            jArr6 = jArr5;
                                        }
                                        objArr4 = objArr6;
                                        jArr4 = jArr6;
                                        p pVar3 = pVar.f3689d;
                                        if (!pVar3.f3701p) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        d dVar4 = new d(new p[16]);
                                        p pVar4 = pVar3.f3694i;
                                        if (pVar4 == null) {
                                            AbstractC0807f.b(dVar4, pVar3);
                                        } else {
                                            dVar4.c(pVar4);
                                        }
                                        while (dVar4.m()) {
                                            p pVarF2 = (p) dVar4.o(dVar4.f2478f - 1);
                                            if ((pVarF2.f3692g & 1024) == 0) {
                                                AbstractC0807f.b(dVar4, pVarF2);
                                            } else {
                                                while (pVarF2 != null) {
                                                    if ((pVarF2.f3691f & 1024) != 0) {
                                                        d dVar5 = null;
                                                        while (pVarF2 != null) {
                                                            if (pVarF2 instanceof t) {
                                                                d9.a((t) pVarF2);
                                                            } else {
                                                                if ((pVarF2.f3691f & 1024) != 0 && (pVarF2 instanceof AbstractC0815n)) {
                                                                    p pVar5 = ((AbstractC0815n) pVarF2).f11357r;
                                                                    int i10 = 0;
                                                                    while (pVar5 != null) {
                                                                        if ((pVar5.f3691f & 1024) != 0) {
                                                                            i10++;
                                                                            if (i10 == 1) {
                                                                                dVar4 = dVar4;
                                                                                pVarF2 = pVar5;
                                                                            } else {
                                                                                if (dVar5 == null) {
                                                                                    dVar5 = new d(new p[16]);
                                                                                }
                                                                                if (pVarF2 != null) {
                                                                                    dVar5.c(pVarF2);
                                                                                    pVarF2 = null;
                                                                                }
                                                                                dVar5.c(pVar5);
                                                                            }
                                                                        } else {
                                                                            dVar4 = dVar4;
                                                                        }
                                                                        pVar5 = pVar5.f3694i;
                                                                        dVar4 = dVar4;
                                                                    }
                                                                    dVar2 = dVar4;
                                                                    if (i10 == 1) {
                                                                    }
                                                                    dVar4 = dVar2;
                                                                }
                                                                pVarF2 = AbstractC0807f.f(dVar5);
                                                                dVar4 = dVar2;
                                                            }
                                                            dVar2 = dVar4;
                                                            pVarF2 = AbstractC0807f.f(dVar5);
                                                            dVar4 = dVar2;
                                                        }
                                                    }
                                                    pVarF2 = pVarF2.f3694i;
                                                    dVar4 = dVar4;
                                                }
                                            }
                                        }
                                    } else {
                                        objArr4 = objArr6;
                                        jArr4 = jArr6;
                                    }
                                    i4 = 8;
                                } else {
                                    objArr4 = objArr6;
                                    jArr4 = jArr6;
                                    i4 = i5;
                                }
                                j5 >>= i4;
                                i8++;
                                i5 = i4;
                                objArr6 = objArr4;
                                jArr6 = jArr4;
                                break;
                            }
                            objArr3 = objArr6;
                            jArr3 = jArr6;
                            if (i7 == i5) {
                            }
                        } else {
                            objArr3 = objArr6;
                            jArr3 = jArr6;
                        }
                        if (i6 != length) {
                            i6++;
                            objArr6 = objArr3;
                            jArr6 = jArr3;
                            c4 = 7;
                            i5 = 8;
                            j4 = -9187201950435737472L;
                        }
                    }
                }
                d8.b();
                D d10 = fVar3.f5560d;
                Object[] objArr7 = d10.f8716b;
                long[] jArr8 = d10.f8715a;
                int length2 = jArr8.length - 2;
                D d11 = fVar3.f5562f;
                if (length2 >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j6 = jArr8[i11];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length2)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j6 & 255) < 128) {
                                    c cVar = (c) objArr7[(i11 << 3) + i13];
                                    p pVar6 = (p) cVar;
                                    objArr2 = objArr7;
                                    p pVar7 = pVar6.f3689d;
                                    jArr2 = jArr8;
                                    boolean z3 = pVar7.f3701p;
                                    s sVar = s.f5592f;
                                    if (z3) {
                                        boolean z4 = false;
                                        p pVarF3 = pVar7;
                                        boolean z5 = true;
                                        t tVar = null;
                                        d dVar6 = null;
                                        while (pVarF3 != null) {
                                            s sVar2 = sVar;
                                            if (pVarF3 instanceof t) {
                                                t tVar2 = (t) pVarF3;
                                                if (tVar != null) {
                                                    z4 = true;
                                                }
                                                if (d9.c(tVar2)) {
                                                    d11.a(tVar2);
                                                    z5 = false;
                                                }
                                                d6 = d10;
                                                fVar2 = fVar3;
                                                d7 = d8;
                                                tVar = tVar2;
                                            } else if ((pVarF3.f3691f & 1024) == 0 || !(pVarF3 instanceof AbstractC0815n)) {
                                                d6 = d10;
                                                fVar2 = fVar3;
                                                d7 = d8;
                                            } else {
                                                p pVar8 = ((AbstractC0815n) pVarF3).f11357r;
                                                d7 = d8;
                                                int i14 = 0;
                                                while (pVar8 != null) {
                                                    f fVar4 = fVar3;
                                                    if ((pVar8.f3691f & 1024) != 0) {
                                                        i14++;
                                                        if (i14 == 1) {
                                                            d10 = d10;
                                                            pVarF3 = pVar8;
                                                        } else {
                                                            d dVar7 = dVar6 == null ? new d(new p[16]) : dVar6;
                                                            if (pVarF3 != null) {
                                                                dVar7.c(pVarF3);
                                                                pVarF3 = null;
                                                            }
                                                            dVar7.c(pVar8);
                                                            dVar6 = dVar7;
                                                            i14 = i14;
                                                        }
                                                    } else {
                                                        d10 = d10;
                                                    }
                                                    pVar8 = pVar8.f3694i;
                                                    fVar3 = fVar4;
                                                    d10 = d10;
                                                }
                                                d6 = d10;
                                                fVar2 = fVar3;
                                                if (i14 == 1) {
                                                }
                                                sVar = sVar2;
                                                d8 = d7;
                                                fVar3 = fVar2;
                                                d10 = d6;
                                            }
                                            pVarF3 = AbstractC0807f.f(dVar6);
                                            sVar = sVar2;
                                            d8 = d7;
                                            fVar3 = fVar2;
                                            d10 = d6;
                                        }
                                        d10 = d10;
                                        fVar3 = fVar3;
                                        d8 = d8;
                                        s sVar3 = sVar;
                                        p pVar9 = pVar6.f3689d;
                                        if (!pVar9.f3701p) {
                                            throw new IllegalStateException("visitChildren called on an unattached node");
                                        }
                                        d dVar8 = new d(new p[16]);
                                        p pVar10 = pVar9.f3694i;
                                        if (pVar10 == null) {
                                            AbstractC0807f.b(dVar8, pVar9);
                                        } else {
                                            dVar8.c(pVar10);
                                        }
                                        while (dVar8.m()) {
                                            p pVarF4 = (p) dVar8.o(dVar8.f2478f - 1);
                                            if ((pVarF4.f3692g & 1024) == 0) {
                                                AbstractC0807f.b(dVar8, pVarF4);
                                            } else {
                                                while (true) {
                                                    if (pVarF4 != null) {
                                                        if ((pVarF4.f3691f & 1024) != 0) {
                                                            d dVar9 = null;
                                                            while (pVarF4 != null) {
                                                                if (pVarF4 instanceof t) {
                                                                    t tVar3 = (t) pVarF4;
                                                                    if (tVar != null) {
                                                                        z4 = true;
                                                                    }
                                                                    if (d9.c(tVar3)) {
                                                                        d11.a(tVar3);
                                                                        z5 = false;
                                                                    }
                                                                    tVar = tVar3;
                                                                } else {
                                                                    if ((pVarF4.f3691f & 1024) != 0 && (pVarF4 instanceof AbstractC0815n)) {
                                                                        p pVar11 = ((AbstractC0815n) pVarF4).f11357r;
                                                                        int i15 = 0;
                                                                        while (pVar11 != null) {
                                                                            if ((pVar11.f3691f & 1024) != 0) {
                                                                                i15++;
                                                                                if (i15 == 1) {
                                                                                    pVarF4 = pVar11;
                                                                                } else {
                                                                                    if (dVar9 == null) {
                                                                                        dVar9 = new d(new p[16]);
                                                                                    }
                                                                                    if (pVarF4 != null) {
                                                                                        dVar9.c(pVarF4);
                                                                                        pVarF4 = null;
                                                                                    }
                                                                                    dVar9.c(pVar11);
                                                                                }
                                                                                pVar11 = pVar11.f3694i;
                                                                                dVar8 = dVar8;
                                                                            }
                                                                            pVar11 = pVar11.f3694i;
                                                                            dVar8 = dVar8;
                                                                        }
                                                                        dVar = dVar8;
                                                                        if (i15 == 1) {
                                                                        }
                                                                        dVar8 = dVar;
                                                                    }
                                                                    pVarF4 = AbstractC0807f.f(dVar9);
                                                                    dVar8 = dVar;
                                                                }
                                                                dVar = dVar8;
                                                                pVarF4 = AbstractC0807f.f(dVar9);
                                                                dVar8 = dVar;
                                                            }
                                                        } else {
                                                            pVarF4 = pVarF4.f3694i;
                                                            dVar8 = dVar8;
                                                        }
                                                    }
                                                }
                                            }
                                            dVar8 = dVar8;
                                        }
                                        if (z5) {
                                            cVar.Y(z4 ? d.o(cVar) : tVar != null ? tVar.J0() : sVar3);
                                        }
                                    } else {
                                        cVar.Y(sVar);
                                    }
                                    j6 >>= 8;
                                    i13++;
                                    objArr7 = objArr2;
                                    jArr8 = jArr2;
                                    d8 = d8;
                                    fVar3 = fVar3;
                                    d10 = d10;
                                } else {
                                    objArr2 = objArr7;
                                    jArr2 = jArr8;
                                }
                                j6 >>= 8;
                                i13++;
                                objArr7 = objArr2;
                                jArr8 = jArr2;
                                d8 = d8;
                                fVar3 = fVar3;
                                d10 = d10;
                            }
                            d4 = d10;
                            fVar = fVar3;
                            d5 = d8;
                            objArr = objArr7;
                            jArr = jArr8;
                            if (i12 == 8) {
                            }
                        } else {
                            d4 = d10;
                            fVar = fVar3;
                            d5 = d8;
                            objArr = objArr7;
                            jArr = jArr8;
                        }
                        if (i11 != length2) {
                            i11++;
                            objArr7 = objArr;
                            jArr8 = jArr;
                            d8 = d5;
                            fVar3 = fVar;
                            d10 = d4;
                        }
                    }
                } else {
                    d4 = d10;
                    fVar = fVar3;
                    d5 = d8;
                }
                d4.b();
                Object[] objArr8 = d9.f8716b;
                long[] jArr9 = d9.f8715a;
                int length3 = jArr9.length - 2;
                if (length3 >= 0) {
                    int i16 = 0;
                    while (true) {
                        long j7 = jArr9[i16];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i17 = 8 - ((~(i16 - length3)) >>> 31);
                            for (int i18 = 0; i18 < i17; i18++) {
                                if ((j7 & 255) < 128) {
                                    t tVar4 = (t) objArr8[(i16 << 3) + i18];
                                    if (tVar4.f3701p) {
                                        s sVarJ0 = tVar4.J0();
                                        tVar4.M0();
                                        if (sVarJ0 != tVar4.J0() || d11.c(tVar4)) {
                                            d.A(tVar4);
                                        }
                                    }
                                }
                                j7 >>= 8;
                            }
                            if (i17 == 8) {
                            }
                        }
                        if (i16 != length3) {
                            i16++;
                        }
                    }
                }
                d9.b();
                d11.b();
                fVar.f5558b.a();
                if (!d5.g()) {
                    r.r("Unprocessed FocusProperties nodes");
                    throw null;
                }
                if (!d4.g()) {
                    r.r("Unprocessed FocusEvent nodes");
                    throw null;
                }
                if (d9.g()) {
                    return y.f10150a;
                }
                r.r("Unprocessed FocusTarget nodes");
                throw null;
            case 1:
                b bVar = (b) this.f862e;
                if (bVar.f5836f.J0() == s.f5592f) {
                    bVar.f5833c.a();
                }
                return y.f10150a;
            case 2:
                ((z) this.f862e).d();
                return y.f10150a;
            case 3:
                ((z) this.f862e).d();
                return y.f10150a;
            case 4:
                View view = (View) this.f862e;
                int i19 = Build.VERSION.SDK_INT;
                if (i19 >= 30) {
                    g.a(view, 1);
                }
                if (i19 < 29 || (contentCaptureSessionA = f.a(view)) == null) {
                    return null;
                }
                return new p091y0.d(contentCaptureSessionA, view);
            case 5:
                C0897t c0897t = (C0897t) this.f862e;
                if (c0897t.isFocused() || c0897t.hasFocus()) {
                    c0897t.clearFocus();
                }
                return y.f10150a;
            default:
                return ((C0897t) this.f862e).x();
        }
    }
}
