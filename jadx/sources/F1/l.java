package F1;

import A.A;
import D0.p;
import G1.r;
import Q2.AbstractC0174s;
import Q2.AbstractC0180y;
import Q2.F;
import Q2.X;
import Q2.m0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.lifecycle.N;
import h3.o;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import p064q2.n;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P1.c f1039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f1040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S1.i f1041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V2.c f1042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A f1043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f1044g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f1045h;

    public l(Context context, P1.c cVar, n nVar, n nVar2, n nVar3, b bVar, S1.i iVar) {
        int i4 = 3;
        int i5 = 4;
        int i6 = 5;
        int i7 = 0;
        this.f1038a = context;
        this.f1039b = cVar;
        this.f1040c = nVar;
        this.f1041d = iVar;
        m0 m0VarB = AbstractC0180y.b();
        X2.e eVar = F.f2914a;
        this.f1042e = AbstractC0180y.a(p018f.b.n(m0VarB, V2.n.f5124a.f3039i).z(new k(this)));
        S1.k kVar = new S1.k(this);
        A a3 = new A(this, kVar);
        this.f1043f = a3;
        p pVar = new p();
        pVar.f687d = p067r2.l.Z(bVar.f1008a);
        pVar.f688e = p067r2.l.Z(bVar.f1009b);
        pVar.f689f = p067r2.l.Z(bVar.f1010c);
        pVar.f690g = p067r2.l.Z(bVar.f1011d);
        pVar.f691h = p067r2.l.Z(bVar.f1012e);
        pVar.e(new M1.a(2), o.class);
        pVar.e(new M1.a(i6), String.class);
        pVar.e(new M1.a(1), Uri.class);
        pVar.e(new M1.a(i5), Uri.class);
        pVar.e(new M1.a(i4), Integer.class);
        pVar.e(new M1.a(i7), byte[].class);
        L1.c cVar2 = new L1.c();
        ArrayList arrayList = (ArrayList) pVar.f689f;
        arrayList.add(new p064q2.i(cVar2, Uri.class));
        arrayList.add(new p064q2.i(new L1.a(iVar.f3169a), File.class));
        pVar.d(new J1.i(nVar3, nVar2, iVar.f3171c), Uri.class);
        pVar.d(new J1.a(i6), File.class);
        pVar.d(new J1.a(i7), Uri.class);
        pVar.d(new J1.a(i4), Uri.class);
        pVar.d(new J1.a(6), Uri.class);
        pVar.d(new J1.a(i5), Drawable.class);
        pVar.d(new J1.a(1), Bitmap.class);
        pVar.d(new J1.a(2), ByteBuffer.class);
        H1.c cVar3 = new H1.c(iVar.f3172d, iVar.f3173e);
        ArrayList arrayList2 = (ArrayList) pVar.f691h;
        arrayList2.add(cVar3);
        List listM = G2.a.M((ArrayList) pVar.f687d);
        this.f1044g = new b(listM, G2.a.M((ArrayList) pVar.f688e), G2.a.M(arrayList), G2.a.M((ArrayList) pVar.f690g), G2.a.M(arrayList2));
        this.f1045h = p067r2.l.R(listM, new K1.h(this, kVar, a3));
        new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d2 A[Catch: all -> 0x0177, TryCatch #6 {all -> 0x0177, blocks: (B:43:0x00c8, B:45:0x00d2, B:48:0x00da, B:50:0x00e4, B:52:0x00ea, B:54:0x00f0, B:55:0x00f6), top: B:103:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e4 A[Catch: all -> 0x0177, TryCatch #6 {all -> 0x0177, blocks: (B:43:0x00c8, B:45:0x00d2, B:48:0x00da, B:50:0x00e4, B:52:0x00ea, B:54:0x00f0, B:55:0x00f6), top: B:103:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea A[Catch: all -> 0x0177, TryCatch #6 {all -> 0x0177, blocks: (B:43:0x00c8, B:45:0x00d2, B:48:0x00da, B:50:0x00e4, B:52:0x00ea, B:54:0x00f0, B:55:0x00f6), top: B:103:0x00c8 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x010f  */
    /* JADX WARN: Code duplicated, block: B:62:0x013a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0141 A[Catch: all -> 0x0154, TryCatch #3 {all -> 0x0154, blocks: (B:63:0x013b, B:65:0x0141, B:69:0x0156, B:71:0x015a, B:74:0x016c, B:75:0x0171), top: B:99:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0156 A[Catch: all -> 0x0154, TryCatch #3 {all -> 0x0154, blocks: (B:63:0x013b, B:65:0x0141, B:69:0x0156, B:71:0x015a, B:74:0x016c, B:75:0x0171), top: B:99:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:71:0x015a A[Catch: all -> 0x0154, TRY_LEAVE, TryCatch #3 {all -> 0x0154, blocks: (B:63:0x013b, B:65:0x0141, B:69:0x0156, B:71:0x015a, B:74:0x016c, B:75:0x0171), top: B:99:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016c A[Catch: all -> 0x0154, TRY_ENTER, TryCatch #3 {all -> 0x0154, blocks: (B:63:0x013b, B:65:0x0141, B:69:0x0156, B:71:0x015a, B:74:0x016c, B:75:0x0171), top: B:99:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0186 A[Catch: all -> 0x019b, TRY_LEAVE, TryCatch #7 {all -> 0x019b, blocks: (B:82:0x0182, B:84:0x0186, B:89:0x019d, B:90:0x01a6), top: B:105:0x0182 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x019d A[Catch: all -> 0x019b, TRY_ENTER, TryCatch #7 {all -> 0x019b, blocks: (B:82:0x0182, B:84:0x0186, B:89:0x019d, B:90:0x01a6), top: B:105:0x0182 }] */
    public static final Object a(l lVar, P1.i iVar, int i4, w2.c cVar) {
        i iVar2;
        P1.i iVarA;
        c cVar2;
        P1.i iVar3;
        P1.a aVar;
        P1.a aVar2;
        Drawable drawable;
        G1.n nVar;
        P1.i iVar4;
        Bitmap bitmap;
        c cVar3;
        r rVar;
        p027h0.b bVarJ;
        P1.j jVar;
        P1.j jVar2;
        l lVar2;
        l lVar3 = lVar;
        lVar.getClass();
        if (cVar instanceof i) {
            iVar2 = (i) cVar;
            int i5 = iVar2.f1030k;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                iVar2.f1030k = i5 - Integer.MIN_VALUE;
            } else {
                iVar2 = new i(lVar3, cVar);
            }
        } else {
            iVar2 = new i(lVar3, cVar);
        }
        Object objF = iVar2.f1028i;
        p083v2.a aVar3 = p083v2.a.f12117d;
        int i6 = iVar2.f1030k;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    Bitmap bitmap2 = iVar2.f1027h;
                    cVar3 = iVar2.f1026g;
                    iVar4 = iVar2.f1025f;
                    aVar2 = iVar2.f1024e;
                    lVar2 = iVar2.f1023d;
                    try {
                        p064q2.a.e(objF);
                        bitmap = bitmap2;
                        lVar3 = lVar2;
                        try {
                            Q1.g gVar = (Q1.g) objF;
                            cVar3.getClass();
                            AbstractC0174s abstractC0174s = iVar4.f2850s;
                            j jVar3 = new j(iVar4, lVar3, gVar, cVar3, bitmap, null);
                            iVar2.f1023d = lVar3;
                            iVar2.f1024e = aVar2;
                            iVar2.f1025f = iVar4;
                            iVar2.f1026g = cVar3;
                            iVar2.f1027h = null;
                            iVar2.f1030k = 3;
                            objF = AbstractC0180y.y(abstractC0174s, jVar3, iVar2);
                            if (objF == aVar3) {
                                return aVar3;
                            }
                            iVar3 = iVar4;
                        } catch (Throwable th) {
                            th = th;
                            cVar2 = cVar3;
                            iVar3 = iVar4;
                            aVar = aVar2;
                            if (!(th instanceof CancellationException)) {
                                lVar3.getClass();
                                cVar2.getClass();
                                iVar3.getClass();
                                throw th;
                            }
                            lVar3.f1043f.getClass();
                            P1.e eVarW = A.w(iVar3, th);
                            b(eVarW, iVar3.f2834c, cVar2);
                            aVar.f2780d.i(aVar);
                            jVar = eVarW;
                            return jVar;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cVar2 = cVar3;
                        iVar3 = iVar4;
                        aVar = aVar2;
                        lVar3 = lVar2;
                        if (!(th instanceof CancellationException)) {
                            lVar3.getClass();
                            cVar2.getClass();
                            iVar3.getClass();
                            throw th;
                        }
                        lVar3.f1043f.getClass();
                        P1.e eVarW2 = A.w(iVar3, th);
                        b(eVarW2, iVar3.f2834c, cVar2);
                        aVar.f2780d.i(aVar);
                        jVar = eVarW2;
                    }
                } else {
                    if (i6 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c cVar4 = iVar2.f1026g;
                    iVar3 = iVar2.f1025f;
                    aVar = iVar2.f1024e;
                    l lVar4 = iVar2.f1023d;
                    try {
                        p064q2.a.e(objF);
                        aVar2 = aVar;
                        cVar3 = cVar4;
                        lVar3 = lVar4;
                    } catch (Throwable th3) {
                        th = th3;
                        cVar2 = cVar4;
                        lVar3 = lVar4;
                        if (!(th instanceof CancellationException)) {
                            lVar3.getClass();
                            cVar2.getClass();
                            iVar3.getClass();
                            throw th;
                        }
                        lVar3.f1043f.getClass();
                        P1.e eVarW3 = A.w(iVar3, th);
                        b(eVarW3, iVar3.f2834c, cVar2);
                        aVar.f2780d.i(aVar);
                        jVar = eVarW3;
                    }
                }
                try {
                    jVar2 = (P1.j) objF;
                    if (jVar2 instanceof P1.p) {
                        G1.n nVar2 = iVar3.f2834c;
                        lVar3.getClass();
                        P1.i iVar5 = ((P1.p) jVar2).f2878b;
                        cVar3.getClass();
                        iVar5.getClass();
                    } else {
                        if (!(jVar2 instanceof P1.e)) {
                            throw new B1.c();
                        }
                        G1.n nVar3 = iVar3.f2834c;
                        lVar3.getClass();
                        b((P1.e) jVar2, nVar3, cVar3);
                    }
                    aVar2.f2780d.i(aVar2);
                    jVar = jVar2;
                } catch (Throwable th4) {
                    th = th4;
                    cVar2 = cVar3;
                    aVar = aVar2;
                    if (!(th instanceof CancellationException)) {
                        lVar3.getClass();
                        cVar2.getClass();
                        iVar3.getClass();
                        throw th;
                    }
                    lVar3.f1043f.getClass();
                    P1.e eVarW4 = A.w(iVar3, th);
                    b(eVarW4, iVar3.f2834c, cVar2);
                    aVar.f2780d.i(aVar);
                    jVar = eVarW4;
                }
            } else {
                c cVar5 = iVar2.f1026g;
                iVarA = iVar2.f1025f;
                aVar2 = iVar2.f1024e;
                lVar2 = iVar2.f1023d;
                try {
                    p064q2.a.e(objF);
                    cVar2 = cVar5;
                    lVar3 = lVar2;
                    try {
                        if (((N1.d) lVar3.f1040c.getValue()) != null) {
                            iVarA.getClass();
                        }
                        drawable = iVarA.f2831B.f2796j;
                        P1.c cVar6 = S1.d.f3159a;
                        nVar = iVarA.f2834c;
                        if (nVar != null) {
                            rVar = nVar.f1355a;
                            if (drawable != null) {
                                bVarJ = rVar.j(drawable);
                            } else {
                                bVarJ = null;
                            }
                            rVar.k(new G1.g(bVarJ));
                        }
                        cVar2.getClass();
                        Q1.h hVar = iVarA.f2855x;
                        iVar2.f1023d = lVar3;
                        iVar2.f1024e = aVar2;
                        iVar2.f1025f = iVarA;
                        iVar2.f1026g = cVar2;
                        iVar2.f1027h = null;
                        iVar2.f1030k = 2;
                        objF = hVar.f(iVar2);
                        if (objF == aVar3) {
                            return aVar3;
                        }
                        iVar4 = iVarA;
                        bitmap = null;
                        cVar3 = cVar2;
                        Q1.g gVar2 = (Q1.g) objF;
                        cVar3.getClass();
                        AbstractC0174s abstractC0174s2 = iVar4.f2850s;
                        j jVar4 = new j(iVar4, lVar3, gVar2, cVar3, bitmap, null);
                        iVar2.f1023d = lVar3;
                        iVar2.f1024e = aVar2;
                        iVar2.f1025f = iVar4;
                        iVar2.f1026g = cVar3;
                        iVar2.f1027h = null;
                        iVar2.f1030k = 3;
                        objF = AbstractC0180y.y(abstractC0174s2, jVar4, iVar2);
                        if (objF == aVar3) {
                            return aVar3;
                        }
                        iVar3 = iVar4;
                        jVar2 = (P1.j) objF;
                        if (jVar2 instanceof P1.p) {
                            G1.n nVar4 = iVar3.f2834c;
                            lVar3.getClass();
                            P1.i iVar6 = ((P1.p) jVar2).f2878b;
                            cVar3.getClass();
                            iVar6.getClass();
                        } else {
                            if (!(jVar2 instanceof P1.e)) {
                                throw new B1.c();
                            }
                            G1.n nVar5 = iVar3.f2834c;
                            lVar3.getClass();
                            b((P1.e) jVar2, nVar5, cVar3);
                        }
                        aVar2.f2780d.i(aVar2);
                        jVar = jVar2;
                    } catch (Throwable th5) {
                        th = th5;
                        iVar3 = iVarA;
                        aVar = aVar2;
                        if (!(th instanceof CancellationException)) {
                            lVar3.getClass();
                            cVar2.getClass();
                            iVar3.getClass();
                            throw th;
                        }
                        lVar3.f1043f.getClass();
                        P1.e eVarW5 = A.w(iVar3, th);
                        b(eVarW5, iVar3.f2834c, cVar2);
                        aVar.f2780d.i(aVar);
                        jVar = eVarW5;
                        return jVar;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    cVar2 = cVar5;
                    iVar3 = iVarA;
                    aVar = aVar2;
                    lVar3 = lVar2;
                    if (!(th instanceof CancellationException)) {
                        lVar3.getClass();
                        cVar2.getClass();
                        iVar3.getClass();
                        throw th;
                    }
                    lVar3.f1043f.getClass();
                    P1.e eVarW6 = A.w(iVar3, th);
                    b(eVarW6, iVar3.f2834c, cVar2);
                    aVar.f2780d.i(aVar);
                    jVar = eVarW6;
                }
            }
            aVar = aVar2;
            lVar3 = lVar2;
            try {
                if (!(th instanceof CancellationException)) {
                    lVar3.getClass();
                    cVar2.getClass();
                    iVar3.getClass();
                    throw th;
                }
                lVar3.f1043f.getClass();
                P1.e eVarW7 = A.w(iVar3, th);
                b(eVarW7, iVar3.f2834c, cVar2);
                aVar.f2780d.i(aVar);
                jVar = eVarW7;
            } catch (Throwable th7) {
                aVar.f2780d.i(aVar);
                throw th7;
            }
        } else {
            p064q2.a.e(objF);
            X xJ = AbstractC0180y.j(iVar2.getContext());
            lVar3.f1043f.getClass();
            N n4 = iVar.f2854w;
            P1.a aVar4 = new P1.a(n4, xJ);
            P1.h hVarA = P1.i.a(iVar);
            hVarA.f2812b = lVar3.f1039b;
            hVarA.f2829s = null;
            iVarA = hVarA.a();
            cVar2 = c.f1013a;
            try {
                if (iVarA.f2833b == P1.k.f2858a) {
                    throw new P1.l("The request's data is null.");
                }
                n4.a(aVar4);
                if (i4 == 0) {
                    N n5 = iVarA.f2854w;
                    iVar2.f1023d = lVar3;
                    iVar2.f1024e = aVar4;
                    iVar2.f1025f = iVarA;
                    iVar2.f1026g = cVar2;
                    iVar2.f1030k = 1;
                    if (p046m0.d.u(n5, iVar2) == aVar3) {
                        return aVar3;
                    }
                }
                aVar2 = aVar4;
                if (((N1.d) lVar3.f1040c.getValue()) != null) {
                    iVarA.getClass();
                }
                drawable = iVarA.f2831B.f2796j;
                P1.c cVar7 = S1.d.f3159a;
                nVar = iVarA.f2834c;
                if (nVar != null) {
                    rVar = nVar.f1355a;
                    if (drawable != null) {
                        bVarJ = rVar.j(drawable);
                    } else {
                        bVarJ = null;
                    }
                    rVar.k(new G1.g(bVarJ));
                }
                cVar2.getClass();
                Q1.h hVar2 = iVarA.f2855x;
                iVar2.f1023d = lVar3;
                iVar2.f1024e = aVar2;
                iVar2.f1025f = iVarA;
                iVar2.f1026g = cVar2;
                iVar2.f1027h = null;
                iVar2.f1030k = 2;
                objF = hVar2.f(iVar2);
                if (objF == aVar3) {
                    return aVar3;
                }
                iVar4 = iVarA;
                bitmap = null;
                cVar3 = cVar2;
                Q1.g gVar3 = (Q1.g) objF;
                cVar3.getClass();
                AbstractC0174s abstractC0174s3 = iVar4.f2850s;
                j jVar5 = new j(iVar4, lVar3, gVar3, cVar3, bitmap, null);
                iVar2.f1023d = lVar3;
                iVar2.f1024e = aVar2;
                iVar2.f1025f = iVar4;
                iVar2.f1026g = cVar3;
                iVar2.f1027h = null;
                iVar2.f1030k = 3;
                objF = AbstractC0180y.y(abstractC0174s3, jVar5, iVar2);
                if (objF == aVar3) {
                    return aVar3;
                }
                iVar3 = iVar4;
                jVar2 = (P1.j) objF;
                if (jVar2 instanceof P1.p) {
                    G1.n nVar6 = iVar3.f2834c;
                    lVar3.getClass();
                    P1.i iVar7 = ((P1.p) jVar2).f2878b;
                    cVar3.getClass();
                    iVar7.getClass();
                } else {
                    if (!(jVar2 instanceof P1.e)) {
                        throw new B1.c();
                    }
                    G1.n nVar7 = iVar3.f2834c;
                    lVar3.getClass();
                    b((P1.e) jVar2, nVar7, cVar3);
                }
                aVar2.f2780d.i(aVar2);
                jVar = jVar2;
            } catch (Throwable th8) {
                th = th8;
                iVar3 = iVarA;
                aVar = aVar4;
                if (!(th instanceof CancellationException)) {
                    lVar3.getClass();
                    cVar2.getClass();
                    iVar3.getClass();
                    throw th;
                }
                lVar3.f1043f.getClass();
                P1.e eVarW8 = A.w(iVar3, th);
                b(eVarW8, iVar3.f2834c, cVar2);
                aVar.f2780d.i(aVar);
                jVar = eVarW8;
            }
        }
        return jVar;
    }

    public static void b(P1.e eVar, G1.n nVar, c cVar) {
        P1.i iVar = eVar.f2807b;
        cVar.getClass();
        iVar.getClass();
    }
}
