package F;

import D0.C0048g;
import I0.C0091h;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C0427v;
import androidx.lifecycle.EnumC0420n;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.preload.DefaultPreloadManager;
import androidx.media3.exoplayer.video.PlaybackVideoGraphWrapper;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p013d1.L;
import p028h1.C0603m;
import p081v0.C0897t;
import p081v0.G0;
import p081v0.H0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f972e;

    public /* synthetic */ t(int i4, Object obj) {
        this.f971d = i4;
        this.f972e = obj;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, q2.f] */
    @Override // java.lang.Runnable
    public final void run() {
        Boolean boolValueOf;
        X.c cVar;
        int i4;
        p041l.s sVar;
        int i5;
        int[] iArr;
        p041l.s sVar2;
        X.c cVar2;
        int[] iArr2;
        B0.n nVar = null;
        switch (this.f971d) {
            case 0:
                u.setRippleState$lambda$2((u) this.f972e);
                return;
            case 1:
                J0.z zVar = (J0.z) this.f972e;
                Boolean bool = null;
                zVar.f2294n = null;
                L.d dVar = zVar.f2293m;
                int i6 = dVar.f2478f;
                if (i6 > 0) {
                    Object[] objArr = dVar.f2476d;
                    boolValueOf = null;
                    int i7 = 0;
                    do {
                        J0.y yVar = (J0.y) objArr[i7];
                        int iOrdinal = yVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                bool = Boolean.FALSE;
                            } else if ((iOrdinal == 2 || iOrdinal == 3) && !E2.l.a(bool, Boolean.FALSE)) {
                                boolValueOf = Boolean.valueOf(yVar == J0.y.f2278f);
                            }
                            i7++;
                        } else {
                            bool = Boolean.TRUE;
                        }
                        boolValueOf = bool;
                        i7++;
                    } while (i7 < i6);
                } else {
                    boolValueOf = null;
                }
                dVar.h();
                boolean zA = E2.l.a(bool, Boolean.TRUE);
                C0091h c0091h = zVar.f2282b;
                if (zA) {
                    ((InputMethodManager) c0091h.f1745f.getValue()).restartInput((View) c0091h.f1744e);
                }
                if (boolValueOf != null) {
                    if (boolValueOf.booleanValue()) {
                        ((A.G) ((A.G) c0091h.f1746g).f30e).z();
                    } else {
                        ((A.G) ((A.G) c0091h.f1746g).f30e).m();
                    }
                }
                if (E2.l.a(bool, Boolean.FALSE)) {
                    ((InputMethodManager) c0091h.f1745f.getValue()).restartInput((View) c0091h.f1744e);
                    return;
                }
                return;
            case 2:
                X.c cVar3 = (X.c) this.f972e;
                if (cVar3.e()) {
                    C0897t c0897t = cVar3.f5217d;
                    c0897t.t(true);
                    cVar3.l(c0897t.getSemanticsOwner().a(), cVar3.f5231r);
                    cVar3.h(c0897t.getSemanticsOwner().a(), cVar3.f5231r);
                    p041l.s sVarD = cVar3.d();
                    int[] iArr3 = sVarD.f8779b;
                    long[] jArr = sVarD.f8778a;
                    int length = jArr.length - 2;
                    p041l.s sVar3 = cVar3.f5230q;
                    long j4 = 128;
                    long j5 = 255;
                    int i8 = 8;
                    if (length >= 0) {
                        X.c cVar4 = cVar3;
                        int i9 = 0;
                        while (true) {
                            long j6 = jArr[i9];
                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i10 = 8 - ((~(i9 - length)) >>> 31);
                                int i11 = 0;
                                while (i11 < i10) {
                                    if ((j6 & j5) < j4) {
                                        int i12 = iArr3[(i9 << 3) + i11];
                                        G0 g4 = (G0) sVar3.f(i12);
                                        H0 h4 = (H0) sVarD.f(i12);
                                        B0.n nVar2 = h4 != null ? h4.f11751a : nVar;
                                        if (nVar2 == null) {
                                            p013d1.r.s("no value for specified key");
                                            throw null;
                                        }
                                        B0.i iVar = nVar2.f295d;
                                        int i13 = nVar2.f298g;
                                        LinkedHashMap linkedHashMap = iVar.f284d;
                                        if (g4 == null) {
                                            Iterator it = iVar.iterator();
                                            while (it.hasNext()) {
                                                Object key = ((Map.Entry) it.next()).getKey();
                                                B0.t tVar = B0.q.f336t;
                                                if (E2.l.a(key, tVar)) {
                                                    Object obj = linkedHashMap.get(tVar);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    List list = (List) obj;
                                                    cVar4.k(i13, String.valueOf(list != null ? (C0048g) p067r2.l.I(list) : null));
                                                }
                                            }
                                            sVar2 = sVarD;
                                            cVar2 = cVar4;
                                        } else {
                                            cVar2 = cVar4;
                                            Iterator it2 = iVar.iterator();
                                            while (it2.hasNext()) {
                                                p041l.s sVar4 = sVarD;
                                                B0.t tVar2 = (B0.t) ((Map.Entry) it2.next()).getKey();
                                                int[] iArr4 = iArr3;
                                                B0.t tVar3 = B0.q.f336t;
                                                if (E2.l.a(tVar2, tVar3)) {
                                                    Object obj2 = g4.f11748a.f284d.get(tVar3);
                                                    if (obj2 == null) {
                                                        obj2 = null;
                                                    }
                                                    List list2 = (List) obj2;
                                                    C0048g c0048g = list2 != null ? (C0048g) p067r2.l.I(list2) : null;
                                                    Object obj3 = linkedHashMap.get(tVar3);
                                                    if (obj3 == null) {
                                                        obj3 = null;
                                                    }
                                                    List list3 = (List) obj3;
                                                    C0048g c0048g2 = list3 != null ? (C0048g) p067r2.l.I(list3) : null;
                                                    if (!E2.l.a(c0048g, c0048g2)) {
                                                        cVar2.k(i13, String.valueOf(c0048g2));
                                                    }
                                                }
                                                iArr3 = iArr4;
                                                sVarD = sVar4;
                                            }
                                            sVar2 = sVarD;
                                        }
                                        iArr2 = iArr3;
                                        i8 = 8;
                                    } else {
                                        sVar2 = sVarD;
                                        cVar2 = cVar4;
                                        iArr2 = iArr3;
                                    }
                                    j6 >>= i8;
                                    i11++;
                                    iArr3 = iArr2;
                                    sVarD = sVar2;
                                    j4 = 128;
                                    j5 = 255;
                                    cVar4 = cVar2;
                                    nVar = null;
                                }
                                sVar = sVarD;
                                cVar = cVar4;
                                i5 = 1;
                                iArr = iArr3;
                                if (i10 == i8) {
                                }
                            } else {
                                sVar = sVarD;
                                cVar = cVar4;
                                i5 = 1;
                                iArr = iArr3;
                            }
                            if (i9 != length) {
                                i9 += i5;
                                iArr3 = iArr;
                                sVarD = sVar;
                                i8 = 8;
                                j4 = 128;
                                j5 = 255;
                                cVar4 = cVar;
                                nVar = null;
                            }
                        }
                    } else {
                        cVar = cVar3;
                    }
                    sVar3.a();
                    p041l.s sVarD2 = cVar.d();
                    int[] iArr5 = sVarD2.f8779b;
                    Object[] objArr2 = sVarD2.f8780c;
                    long[] jArr2 = sVarD2.f8778a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j7 = jArr2[i14];
                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                for (int i16 = 0; i16 < i15; i16++) {
                                    if ((j7 & 255) < 128) {
                                        int i17 = (i14 << 3) + i16;
                                        sVar3.i(iArr5[i17], new G0(((H0) objArr2[i17]).f11751a, cVar.d()));
                                    }
                                    j7 >>= 8;
                                }
                                i4 = 1;
                                if (i15 == 8) {
                                }
                            } else {
                                i4 = 1;
                            }
                            if (i14 != length2) {
                                i14 += i4;
                            }
                        }
                    }
                    cVar.f5231r = new G0(c0897t.getSemanticsOwner().a(), cVar.d());
                    cVar.f5232s = false;
                    return;
                }
                return;
            case 3:
                androidx.lifecycle.A a3 = (androidx.lifecycle.A) this.f972e;
                E2.l.e("this$0", a3);
                int i18 = a3.f6161e;
                C0427v c0427v = a3.f6165i;
                if (i18 == 0) {
                    a3.f6162f = true;
                    c0427v.l(EnumC0420n.ON_PAUSE);
                }
                if (a3.f6160d == 0 && a3.f6162f) {
                    c0427v.l(EnumC0420n.ON_STOP);
                    a3.f6163g = true;
                    return;
                }
                return;
            case 4:
                ((DefaultAnalyticsCollector) this.f972e).releaseInternal();
                return;
            case 5:
                ((DefaultPreloadManager) this.f972e).lambda$releaseInternal$1();
                return;
            case 6:
                ((PlaybackVideoGraphWrapper) this.f972e).lambda$flush$1();
                return;
            case 7:
                p008c.j jVar = (p008c.j) this.f972e;
                E2.l.e("this$0", jVar);
                Runnable runnable = jVar.f7134e;
                if (runnable != null) {
                    runnable.run();
                    jVar.f7134e = null;
                    return;
                }
                return;
            case 8:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e4) {
                    if (!E2.l.a(e4.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e4;
                    }
                    return;
                } catch (NullPointerException e5) {
                    if (!E2.l.a(e5.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e5;
                    }
                    return;
                }
            case 9:
                View view = (View) this.f972e;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 10:
                p047m1.n nVar3 = (p047m1.n) this.f972e;
                synchronized (nVar3.f8983d) {
                    try {
                        if (nVar3.f8987h == null) {
                            return;
                        }
                        try {
                            p002a1.d dVarC = nVar3.c();
                            int i19 = dVarC.f5613e;
                            if (i19 == 2) {
                                synchronized (nVar3.f8983d) {
                                }
                            }
                            if (i19 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i19 + ")");
                            }
                            try {
                                int i20 = Z0.d.f5370a;
                                Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                I0.E e6 = nVar3.f8982c;
                                Context context = nVar3.f8980a;
                                e6.getClass();
                                p002a1.d[] dVarArr = {dVarC};
                                android.support.v4.media.session.b bVar = X0.e.f5240a;
                                p3.l.q("TypefaceCompat.createFromFontInfo");
                                try {
                                    Typeface typefaceE = X0.e.f5240a.E(context, dVarArr);
                                    Trace.endSection();
                                    MappedByteBuffer mappedByteBufferC0 = p046m0.d.c0(nVar3.f8980a, dVarC.f5609a);
                                    if (mappedByteBufferC0 == null || typefaceE == null) {
                                        throw new RuntimeException("Unable to open file.");
                                    }
                                    try {
                                        Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                        C0603m c0603m = new C0603m(typefaceE, p016e1.f.n(mappedByteBufferC0));
                                        Trace.endSection();
                                        Trace.endSection();
                                        synchronized (nVar3.f8983d) {
                                            try {
                                                L l4 = nVar3.f8987h;
                                                if (l4 != null) {
                                                    l4.o(c0603m);
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                            break;
                                        }
                                        nVar3.b();
                                        return;
                                    } catch (Throwable th2) {
                                        int i21 = Z0.d.f5370a;
                                        Trace.endSection();
                                        throw th2;
                                    }
                                } catch (Throwable th3) {
                                    Trace.endSection();
                                    throw th3;
                                }
                            } catch (Throwable th4) {
                                int i22 = Z0.d.f5370a;
                                Trace.endSection();
                                throw th4;
                            }
                            break;
                        } catch (Throwable th5) {
                            synchronized (nVar3.f8983d) {
                                try {
                                    L l5 = nVar3.f8987h;
                                    if (l5 != null) {
                                        l5.n(th5);
                                    }
                                    nVar3.b();
                                    return;
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 11:
                C0897t c0897t2 = (C0897t) this.f972e;
                c0897t2.f12074v0 = false;
                MotionEvent motionEvent = c0897t2.f12063p0;
                E2.l.b(motionEvent);
                if (motionEvent.getActionMasked() != 10) {
                    throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
                }
                c0897t2.G(motionEvent);
                return;
            default:
                p081v0.D d4 = (p081v0.D) this.f972e;
                Trace.beginSection("measureAndLayout");
                try {
                    d4.f11714d.t(true);
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        d4.f();
                        Trace.endSection();
                        d4.f11710J = false;
                        return;
                    } catch (Throwable th8) {
                        Trace.endSection();
                        throw th8;
                    }
                } catch (Throwable th9) {
                    Trace.endSection();
                    throw th9;
                }
        }
    }
}
