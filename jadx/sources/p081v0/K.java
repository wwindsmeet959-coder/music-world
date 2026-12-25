package p081v0;

import B0.h;
import B0.i;
import B0.n;
import B0.o;
import B0.q;
import B0.t;
import D0.G;
import D2.c;
import E2.l;
import G2.a;
import J.W;
import P0.k;
import V.p;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Build;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p005b0.b;
import p005b0.d;
import p005b0.f;
import p009c0.AbstractC0514p;
import p009c0.C0507i;
import p009c0.E;
import p009c0.F;
import p009c0.H;
import p009c0.I;
import p041l.s;
import p064q2.e;
import p069s0.r;
import p077u0.AbstractC0807f;
import p077u0.D;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
public abstract class K implements M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class[] f11756a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f11757b = new d(0.0f, 0.0f, 10.0f, 10.0f);

    public static final boolean f(n nVar) {
        return !nVar.i().f284d.containsKey(q.f325i);
    }

    public static final boolean g(n nVar) {
        return nVar.f294c.f11144u == k.f2772e;
    }

    public static final boolean h(Object obj) {
        if (obj instanceof T.q) {
            T.q qVar = (T.q) obj;
            if (qVar.c() != W.f1972f && qVar.c() != W.f1975i && qVar.c() != W.f1973g) {
                return false;
            }
            Object value = qVar.getValue();
            if (value == null) {
                return true;
            }
            return h(value);
        }
        if ((obj instanceof e) && (obj instanceof Serializable)) {
            return false;
        }
        Class[] clsArr = f11756a;
        for (int i4 = 0; i4 < 7; i4++) {
            if (clsArr[i4].isInstance(obj)) {
                return true;
            }
        }
        return false;
    }

    public static final float i(int i4, float[] fArr, float[] fArr2, int i5) {
        int i6 = i4 * 4;
        return (fArr[i6 + 3] * fArr2[12 + i5]) + (fArr[i6 + 2] * fArr2[8 + i5]) + (fArr[i6 + 1] * fArr2[4 + i5]) + (fArr[i6] * fArr2[i5]);
    }

    public static final s j(o oVar) {
        n nVarA = oVar.a();
        s sVar = p041l.k.f8754a;
        s sVar2 = new s();
        D d4 = nVarA.f294c;
        if (d4.E() && d4.D()) {
            d dVarE = nVarA.e();
            k(new Region(Math.round(dVarE.f7062a), Math.round(dVarE.f7063b), Math.round(dVarE.f7064c), Math.round(dVarE.f7065d)), nVarA, sVar2, nVarA, new Region());
        }
        return sVar2;
    }

    public static final void k(Region region, n nVar, s sVar, n nVar2, Region region2) {
        D d4;
        Object objA;
        boolean zE = nVar2.f294c.E();
        D d5 = nVar2.f294c;
        boolean z3 = (zE && d5.D()) ? false : true;
        boolean zIsEmpty = region.isEmpty();
        int i4 = nVar.f298g;
        int i5 = nVar2.f298g;
        if (!zIsEmpty || i5 == i4) {
            if (!z3 || nVar2.f296e) {
                i iVar = nVar2.f295d;
                boolean z4 = iVar.f285e;
                Object obj = nVar2.f292a;
                if (z4 && (objA = a.A(d5)) != null) {
                    obj = objA;
                }
                p pVar = ((p) obj).f3689d;
                Object obj2 = iVar.f284d.get(h.f259b);
                if (obj2 == null) {
                    obj2 = null;
                }
                boolean z5 = obj2 != null;
                boolean z6 = pVar.f3689d.f3701p;
                d dVar = d.f7061e;
                if (z6) {
                    if (z5) {
                        Z zT = AbstractC0807f.t(pVar, 8);
                        if (zT.V0().f3701p) {
                            r rVarG = p069s0.W.g(zT);
                            b bVar = zT.f11286B;
                            if (bVar == null) {
                                bVar = new b();
                                bVar.f7056a = 0.0f;
                                bVar.f7057b = 0.0f;
                                bVar.f7058c = 0.0f;
                                bVar.f7059d = 0.0f;
                                zT.f11286B = bVar;
                            }
                            long jL0 = zT.L0(zT.U0());
                            bVar.f7056a = -f.e(jL0);
                            bVar.f7057b = -f.b(jL0);
                            bVar.f7058c = f.e(jL0) + zT.n0();
                            bVar.f7059d = f.b(jL0) + zT.m0();
                            while (true) {
                                if (zT == rVarG) {
                                    dVar = new d(bVar.f7056a, bVar.f7057b, bVar.f7058c, bVar.f7059d);
                                    break;
                                }
                                zT.j1(bVar, false, true);
                                if (bVar.b()) {
                                    break;
                                }
                                zT = zT.f11292q;
                                l.b(zT);
                            }
                        }
                    } else {
                        Z zT2 = AbstractC0807f.t(pVar, 8);
                        dVar = p069s0.W.g(zT2).u(zT2, true);
                    }
                }
                int iRound = Math.round(dVar.f7062a);
                int iRound2 = Math.round(dVar.f7063b);
                int iRound3 = Math.round(dVar.f7064c);
                int iRound4 = Math.round(dVar.f7065d);
                region2.set(iRound, iRound2, iRound3, iRound4);
                if (i5 == i4) {
                    i5 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (nVar2.f296e) {
                        n nVarJ = nVar2.j();
                        d dVarE = (nVarJ == null || (d4 = nVarJ.f294c) == null || !d4.E()) ? f11757b : nVarJ.e();
                        sVar.i(i5, new H0(nVar2, new Rect(Math.round(dVarE.f7062a), Math.round(dVarE.f7063b), Math.round(dVarE.f7064c), Math.round(dVarE.f7065d))));
                        return;
                    } else {
                        if (i5 == -1) {
                            sVar.i(i5, new H0(nVar2, region2.getBounds()));
                            return;
                        }
                        return;
                    }
                }
                sVar.i(i5, new H0(nVar2, region2.getBounds()));
                List listH = n.h(nVar2, true, 4);
                for (int size = listH.size() - 1; -1 < size; size--) {
                    k(region, nVar, sVar, (n) listH.get(size), region2);
                }
                if (n(nVar2)) {
                    region.op(iRound, iRound2, iRound3, iRound4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final G l(i iVar) {
        c cVar;
        ArrayList arrayList = new ArrayList();
        Object obj = iVar.f284d.get(h.f258a);
        if (obj == null) {
            obj = null;
        }
        B0.a aVar = (B0.a) obj;
        if (aVar == null || (cVar = (c) aVar.f245b) == null || !((Boolean) cVar.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (G) arrayList.get(0);
    }

    public static final boolean m(float[] fArr, float[] fArr2) {
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float f7 = fArr[3];
        float f8 = fArr[4];
        float f9 = fArr[5];
        float f10 = fArr[6];
        float f11 = fArr[7];
        float f12 = fArr[8];
        float f13 = fArr[9];
        float f14 = fArr[10];
        float f15 = fArr[11];
        float f16 = fArr[12];
        float f17 = fArr[13];
        float f18 = fArr[14];
        float f19 = fArr[15];
        float f20 = (f4 * f9) - (f5 * f8);
        float f21 = (f4 * f10) - (f6 * f8);
        float f22 = (f4 * f11) - (f7 * f8);
        float f23 = (f5 * f10) - (f6 * f9);
        float f24 = (f5 * f11) - (f7 * f9);
        float f25 = (f6 * f11) - (f7 * f10);
        float f26 = (f12 * f17) - (f13 * f16);
        float f27 = (f12 * f18) - (f14 * f16);
        float f28 = (f12 * f19) - (f15 * f16);
        float f29 = (f13 * f18) - (f14 * f17);
        float f30 = (f13 * f19) - (f15 * f17);
        float f31 = (f14 * f19) - (f15 * f18);
        float f32 = (f25 * f26) + (((f23 * f28) + ((f22 * f29) + ((f20 * f31) - (f21 * f30)))) - (f24 * f27));
        if (f32 == 0.0f) {
            return false;
        }
        float f33 = 1.0f / f32;
        fArr2[0] = ((f11 * f29) + ((f9 * f31) - (f10 * f30))) * f33;
        fArr2[1] = (((f6 * f30) + ((-f5) * f31)) - (f7 * f29)) * f33;
        fArr2[2] = ((f19 * f23) + ((f17 * f25) - (f18 * f24))) * f33;
        fArr2[3] = (((f14 * f24) + ((-f13) * f25)) - (f15 * f23)) * f33;
        float f34 = -f8;
        fArr2[4] = (((f10 * f28) + (f34 * f31)) - (f11 * f27)) * f33;
        fArr2[5] = ((f7 * f27) + ((f31 * f4) - (f6 * f28))) * f33;
        float f35 = -f16;
        fArr2[6] = (((f18 * f22) + (f35 * f25)) - (f19 * f21)) * f33;
        fArr2[7] = ((f15 * f21) + ((f25 * f12) - (f14 * f22))) * f33;
        fArr2[8] = ((f11 * f26) + ((f8 * f30) - (f9 * f28))) * f33;
        fArr2[9] = (((f28 * f5) + ((-f4) * f30)) - (f7 * f26)) * f33;
        fArr2[10] = ((f19 * f20) + ((f16 * f24) - (f17 * f22))) * f33;
        fArr2[11] = (((f22 * f13) + ((-f12) * f24)) - (f15 * f20)) * f33;
        fArr2[12] = (((f9 * f27) + (f34 * f29)) - (f10 * f26)) * f33;
        fArr2[13] = ((f6 * f26) + ((f4 * f29) - (f5 * f27))) * f33;
        fArr2[14] = (((f17 * f21) + (f35 * f23)) - (f18 * f20)) * f33;
        fArr2[15] = ((f14 * f20) + ((f12 * f23) - (f13 * f21))) * f33;
        return true;
    }

    public static final boolean n(n nVar) {
        if (q(nVar)) {
            i iVar = nVar.f295d;
            if (!iVar.f285e) {
                Set setKeySet = iVar.f284d.keySet();
                if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        if (((t) it.next()).f347c) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean o(H h4, float f4, float f5, I i4, I i5) {
        boolean zR;
        if (!(h4 instanceof F)) {
            if (!(h4 instanceof p009c0.G)) {
                if (h4 instanceof E) {
                    return p(((E) h4).f7201a, f4, f5, i4, i5);
                }
                throw new B1.c();
            }
            p005b0.e eVar = ((p009c0.G) h4).f7203a;
            float f6 = eVar.f7066a;
            if (f4 < f6) {
                return false;
            }
            float f7 = eVar.f7068c;
            if (f4 >= f7) {
                return false;
            }
            float f8 = eVar.f7067b;
            if (f5 < f8) {
                return false;
            }
            float f9 = eVar.f7069d;
            if (f5 >= f9) {
                return false;
            }
            long j4 = eVar.f7070e;
            float fB = p005b0.a.b(j4);
            long j5 = eVar.f7071f;
            if (p005b0.a.b(j5) + fB <= eVar.b()) {
                long j6 = eVar.f7073h;
                float fB2 = p005b0.a.b(j6);
                long j7 = eVar.f7072g;
                if (p005b0.a.b(j7) + fB2 <= eVar.b()) {
                    if (p005b0.a.c(j6) + p005b0.a.c(j4) <= eVar.a()) {
                        if (p005b0.a.c(j7) + p005b0.a.c(j5) <= eVar.a()) {
                            float fB3 = p005b0.a.b(j4) + f6;
                            float fC = p005b0.a.c(j4) + f8;
                            float fB4 = f7 - p005b0.a.b(j5);
                            float fC2 = f8 + p005b0.a.c(j5);
                            float fB5 = f7 - p005b0.a.b(j7);
                            float fC3 = f9 - p005b0.a.c(j7);
                            float fC4 = f9 - p005b0.a.c(j6);
                            float fB6 = p005b0.a.b(j6) + f6;
                            if (f4 < fB3 && f5 < fC) {
                                zR = r(f4, f5, eVar.f7070e, fB3, fC);
                            } else if (f4 < fB6 && f5 > fC4) {
                                zR = r(f4, f5, eVar.f7073h, fB6, fC4);
                            } else if (f4 > fB4 && f5 < fC2) {
                                zR = r(f4, f5, eVar.f7071f, fB4, fC2);
                            } else if (f4 > fB5 && f5 > fC3) {
                                zR = r(f4, f5, eVar.f7072g, fB5, fC3);
                            }
                            return zR;
                        }
                    }
                }
            }
            I iH = i5 == null ? AbstractC0514p.h() : i5;
            I.b(iH, eVar);
            return p(iH, f4, f5, i4, i5);
        }
        d dVar = ((F) h4).f7202a;
        if (dVar.f7062a > f4 || f4 >= dVar.f7064c || dVar.f7063b > f5 || f5 >= dVar.f7065d) {
            return false;
        }
        return true;
    }

    public static final boolean p(I i4, float f4, float f5, I i5, I i6) {
        d dVar = new d(f4 - 0.005f, f5 - 0.005f, f4 + 0.005f, f5 + 0.005f);
        if (i5 == null) {
            i5 = AbstractC0514p.h();
        }
        I.a(i5, dVar);
        if (i6 == null) {
            i6 = AbstractC0514p.h();
        }
        C0507i c0507i = (C0507i) i6;
        c0507i.h(i4, i5, 1);
        boolean zIsEmpty = c0507i.f7273a.isEmpty();
        c0507i.i();
        ((C0507i) i5).i();
        return !zIsEmpty;
    }

    public static final boolean q(n nVar) {
        Z zC = nVar.c();
        if (zC != null ? zC.c1() : false) {
            return false;
        }
        return !nVar.f295d.f284d.containsKey(q.f329m);
    }

    public static final boolean r(float f4, float f5, long j4, float f6, float f7) {
        float f8 = f4 - f6;
        float f9 = f5 - f7;
        float fB = p005b0.a.b(j4);
        float fC = p005b0.a.c(j4);
        return ((f9 * f9) / (fC * fC)) + ((f8 * f8) / (fB * fB)) <= 1.0f;
    }

    public static final void s(float[] fArr, float[] fArr2) {
        float fI = i(0, fArr2, fArr, 0);
        float fI2 = i(0, fArr2, fArr, 1);
        float fI3 = i(0, fArr2, fArr, 2);
        float fI4 = i(0, fArr2, fArr, 3);
        float fI5 = i(1, fArr2, fArr, 0);
        float fI6 = i(1, fArr2, fArr, 1);
        float fI7 = i(1, fArr2, fArr, 2);
        float fI8 = i(1, fArr2, fArr, 3);
        float fI9 = i(2, fArr2, fArr, 0);
        float fI10 = i(2, fArr2, fArr, 1);
        float fI11 = i(2, fArr2, fArr, 2);
        float fI12 = i(2, fArr2, fArr, 3);
        float fI13 = i(3, fArr2, fArr, 0);
        float fI14 = i(3, fArr2, fArr, 1);
        float fI15 = i(3, fArr2, fArr, 2);
        float fI16 = i(3, fArr2, fArr, 3);
        fArr[0] = fI;
        fArr[1] = fI2;
        fArr[2] = fI3;
        fArr[3] = fI4;
        fArr[4] = fI5;
        fArr[5] = fI6;
        fArr[6] = fI7;
        fArr[7] = fI8;
        fArr[8] = fI9;
        fArr[9] = fI10;
        fArr[10] = fI11;
        fArr[11] = fI12;
        fArr[12] = fI13;
        fArr[13] = fI14;
        fArr[14] = fI15;
        fArr[15] = fI16;
    }

    public static final void t(Z z3, int i4) {
        Object next;
        Iterator<T> it = z3.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((D) ((Map.Entry) next).getKey()).f11128e != i4);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && entry.getValue() != null) {
            throw new ClassCastException();
        }
    }

    public static final String u(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final String v(int i4) {
        if (B0.f.a(i4, 0)) {
            return "android.widget.Button";
        }
        if (B0.f.a(i4, 1)) {
            return "android.widget.CheckBox";
        }
        if (B0.f.a(i4, 3)) {
            return "android.widget.RadioButton";
        }
        if (B0.f.a(i4, 5)) {
            return "android.widget.ImageView";
        }
        if (B0.f.a(i4, 6)) {
            return "android.widget.Spinner";
        }
        return null;
    }

    public static void w(View view) {
        try {
            if (!P0.f11799v) {
                P0.f11799v = true;
                if (Build.VERSION.SDK_INT < 28) {
                    P0.f11797t = View.class.getDeclaredMethod("updateDisplayListIfDirty", null);
                    P0.f11798u = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    P0.f11797t = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    P0.f11798u = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = P0.f11797t;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = P0.f11798u;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = P0.f11798u;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = P0.f11797t;
            if (method2 != null) {
                method2.invoke(view, null);
            }
        } catch (Throwable unused) {
            P0.f11800w = true;
        }
    }
}
