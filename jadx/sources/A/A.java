package A;

import D0.AbstractC0049h;
import D0.AbstractC0053l;
import D0.C0046e;
import D0.C0048g;
import D0.C0052k;
import I0.C0091h;
import J.C0103d;
import J.C0116j0;
import J.C0142x;
import J.W;
import T2.C0190d;
import T2.C0198l;
import T2.C0200n;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;
import T2.Q;
import U2.C0206a;
import android.content.ClipDescription;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.EnumC0421o;
import androidx.lifecycle.N;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.media3.session.MediaUtils;
import com.ar.music.app.R;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p028h1.C0605o;
import p028h1.C0611v;
import p069s0.b0;
import p069s0.c0;
import p077u0.AbstractC0807f;
import p077u0.AbstractC0815n;
import p077u0.C0810i;
import p077u0.InterfaceC0817p;
import p077u0.d0;
import p077u0.q0;
import p081v0.AbstractC0905x;
import p081v0.AbstractC0907y;
import p081v0.C0882l;
import p081v0.C0884m;
import p081v0.C0897t;
import p081v0.H0;

/* JADX INFO: loaded from: classes.dex */
public class A implements F0.e, N1.i, S.n, p036j2.b, p036j2.c, InterfaceC0192f, p047m1.l, c0, p092y1.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f0d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [I0.h.<init>(java.lang.String):void, com.google.common.util.concurrent.u.toString():java.lang.String, y.b0.<init>(y.l0, J.s0, v0.I0):void] */
    public /* synthetic */ A(int i4, boolean z3) {
        this.f0d = i4;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:0x006d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:0x007c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:60:0x0036 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:0x0036 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:65:0x0076 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [V.p] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [L.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void v(p077u0.D d4) {
        p077u0.K k4 = d4.f11149z;
        int i4 = 0;
        if (k4.f11208c == 5 && !k4.f11210e && !k4.f11209d && !d4.f11124G && d4.E()) {
            V.p pVar = (V.p) d4.f11148y.f2110f;
            if ((pVar.f3692g & 256) != 0) {
                while (pVar != null) {
                    if ((pVar.f3691f & 256) != 0) {
                        ?? F3 = pVar;
                        ?? dVar = 0;
                        while (F3 != 0) {
                            if (F3 instanceof InterfaceC0817p) {
                                InterfaceC0817p interfaceC0817p = (InterfaceC0817p) F3;
                                interfaceC0817p.h(AbstractC0807f.t(interfaceC0817p, 256));
                            } else if ((F3.f3691f & 256) != 0 && (F3 instanceof AbstractC0815n)) {
                                V.p pVar2 = ((AbstractC0815n) F3).f11357r;
                                int i5 = 0;
                                F3 = F3;
                                dVar = dVar;
                                while (pVar2 != null) {
                                    if ((pVar2.f3691f & 256) != 0) {
                                        i5++;
                                        dVar = dVar;
                                        if (i5 == 1) {
                                            F3 = pVar2;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new L.d(new V.p[16]);
                                            }
                                            if (F3 != 0) {
                                                dVar.c(F3);
                                                F3 = 0;
                                            }
                                            dVar.c(pVar2);
                                        }
                                    }
                                    pVar2 = pVar2.f3694i;
                                    F3 = F3;
                                    dVar = dVar;
                                }
                                if (i5 == 1) {
                                }
                            }
                            F3 = AbstractC0807f.f(dVar);
                        }
                    }
                    if ((pVar.f3692g & 256) == 0) {
                        break;
                    } else {
                        pVar = pVar.f3694i;
                    }
                }
            }
        }
        d4.f11123F = false;
        L.d dVarV = d4.v();
        int i6 = dVarV.f2478f;
        if (i6 > 0) {
            Object[] objArr = dVarV.f2476d;
            do {
                v((p077u0.D) objArr[i4]);
                i4++;
            } while (i4 < i6);
        }
    }

    public static P1.e w(P1.i iVar, Throwable th) {
        Drawable drawable;
        if (th instanceof P1.l) {
            P1.c cVar = iVar.f2831B;
            drawable = cVar.f2798l;
            P1.c cVar2 = S1.d.f3159a;
            if (drawable == null) {
                drawable = cVar.f2797k;
            }
        } else {
            drawable = iVar.f2831B.f2797k;
            P1.c cVar3 = S1.d.f3159a;
        }
        return new P1.e(drawable, iVar, th);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    public P1.m A(P1.i iVar, Q1.g gVar) {
        boolean z3;
        iVar.f2839h.getClass();
        Bitmap.Config config = Bitmap.Config.HARDWARE;
        Bitmap.Config config2 = iVar.f2837f;
        if (config2 == config && ((config2 == config && !iVar.f2844m) || !((S1.h) this.f2f).b(gVar))) {
            config2 = Bitmap.Config.ARGB_8888;
        }
        android.support.v4.media.session.b bVar = gVar.f2908a;
        Q1.b bVar2 = Q1.b.f2897i;
        Q1.f fVar = (bVar.equals(bVar2) || gVar.f2909b.equals(bVar2)) ? Q1.f.f2905e : iVar.f2856y;
        if (iVar.f2845n) {
            iVar.f2839h.getClass();
            if (config2 != Bitmap.Config.ALPHA_8) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        return new P1.m(iVar.f2832a, config2, null, gVar, fVar, S1.d.a(iVar), z3, iVar.f2846o, iVar.f2836e, iVar.f2841j, iVar.f2842k, iVar.f2857z, iVar.f2847p, iVar.f2848q, iVar.f2849r);
    }

    public boolean B(p077u0.D d4) {
        if (d4.D()) {
            return ((q0) this.f1e).remove(d4);
        }
        p013d1.r.r("DepthSortedSet.remove called on an unattached node");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    public P1.m C(P1.m mVar) {
        Bitmap.Config config;
        P1.b bVar;
        boolean z3;
        Bitmap.Config config2 = mVar.f2860b;
        P1.b bVar2 = mVar.f2873o;
        boolean z4 = false;
        boolean z5 = true;
        if (!(config2 == Bitmap.Config.HARDWARE) || ((S1.h) this.f2f).a()) {
            config = config2;
        } else {
            config = Bitmap.Config.ARGB_8888;
            z4 = true;
        }
        if (mVar.f2873o.f2785d) {
            S1.k kVar = (S1.k) this.f1e;
            synchronized (kVar) {
                kVar.a();
                z3 = kVar.f3180h;
            }
            if (z3) {
                bVar = bVar2;
                z5 = z4;
            } else {
                bVar = P1.b.DISABLED;
            }
        } else {
            bVar = bVar2;
            z5 = z4;
        }
        return z5 ? new P1.m(mVar.f2859a, config, mVar.f2861c, mVar.f2862d, mVar.f2863e, mVar.f2864f, mVar.f2865g, mVar.f2866h, mVar.f2867i, mVar.f2868j, mVar.f2869k, mVar.f2870l, mVar.f2871m, mVar.f2872n, bVar) : mVar;
    }

    @Override // F0.e
    public int D(int i4) {
        CharSequence charSequence;
        do {
            F0.f fVar = (F0.f) this.f2f;
            fVar.a(i4);
            i4 = ((BreakIterator) fVar.f1005e).following(i4);
            if (i4 != -1) {
                charSequence = (CharSequence) this.f1e;
                if (i4 == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i4)));
        return i4;
    }

    @Override // F0.e
    public int F(int i4) {
        do {
            F0.f fVar = (F0.f) this.f2f;
            fVar.a(i4);
            i4 = ((BreakIterator) fVar.f1005e).preceding(i4);
            if (i4 == -1 || i4 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1e).charAt(i4 - 1)));
        return i4;
    }

    @Override // N1.i
    public N1.c a(N1.b bVar) {
        N1.e eVar = (N1.e) ((N1.f) this.f2f).b(bVar);
        if (eVar != null) {
            return new N1.c(eVar.f2602a, eVar.f2603b);
        }
        return null;
    }

    @Override // N1.i
    public void b(int i4) {
        int i5;
        if (i4 >= 40) {
            ((N1.f) this.f2f).f(-1);
            return;
        }
        if (10 > i4 || i4 >= 20) {
            return;
        }
        N1.f fVar = (N1.f) this.f2f;
        synchronized (fVar.f8766c) {
            i5 = fVar.f8767d;
        }
        fVar.f(i5 / 2);
    }

    @Override // S.n
    public Object c(S.b bVar, Object obj) {
        return ((D2.e) this.f1e).invoke(bVar, obj);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // T2.InterfaceC0192f
    public Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) throws Throwable {
        C0198l c0198l;
        Throwable th;
        U2.t tVar;
        A a3;
        InterfaceC0193g interfaceC0193g2;
        G g4;
        C0200n c0200n;
        C.J j4;
        switch (this.f0d) {
            case 10:
                if (dVar instanceof C0198l) {
                    c0198l = (C0198l) dVar;
                    int i4 = c0198l.f3485e;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0198l.f3485e = i4 - Integer.MIN_VALUE;
                    } else {
                        c0198l = new C0198l(this, dVar);
                    }
                } else {
                    c0198l = new C0198l(this, dVar);
                }
                Object obj = c0198l.f3484d;
                p083v2.a aVar = p083v2.a.f12117d;
                int i5 = c0198l.f3485e;
                p064q2.y yVar = p064q2.y.f10150a;
                if (i5 == 0) {
                    p064q2.a.e(obj);
                    U2.t tVar2 = new U2.t(interfaceC0193g, c0198l.getContext());
                    try {
                        C0605o c0605o = (C0605o) this.f1e;
                        c0198l.f3487g = this;
                        c0198l.f3488h = interfaceC0193g;
                        c0198l.f3489i = tVar2;
                        c0198l.f3485e = 1;
                        c0605o.invoke(tVar2, c0198l);
                        if (yVar == aVar) {
                            return aVar;
                        }
                        a3 = this;
                        interfaceC0193g2 = interfaceC0193g;
                        tVar = tVar2;
                        tVar.releaseIntercepted();
                        g4 = (G) a3.f2f;
                        c0198l.f3487g = null;
                        c0198l.f3488h = null;
                        c0198l.f3489i = null;
                        c0198l.f3485e = 2;
                        if (g4.collect(interfaceC0193g2, c0198l) == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        tVar = tVar2;
                        tVar.releaseIntercepted();
                        throw th;
                    }
                } else if (i5 == 1) {
                    tVar = c0198l.f3489i;
                    interfaceC0193g2 = c0198l.f3488h;
                    a3 = c0198l.f3487g;
                    try {
                        p064q2.a.e(obj);
                        tVar.releaseIntercepted();
                        g4 = (G) a3.f2f;
                        c0198l.f3487g = null;
                        c0198l.f3488h = null;
                        c0198l.f3489i = null;
                        c0198l.f3485e = 2;
                        if (g4.collect(interfaceC0193g2, c0198l) == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        tVar.releaseIntercepted();
                        throw th;
                    }
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p064q2.a.e(obj);
                }
                return yVar;
            case 11:
                Object objCollect = ((U2.o) this.f1e).collect(new C0190d(new E2.s(), interfaceC0193g, (T2.M) this.f2f), dVar);
                return objCollect == p083v2.a.f12117d ? objCollect : p064q2.y.f10150a;
            default:
                if (dVar instanceof C0200n) {
                    c0200n = (C0200n) dVar;
                    int i6 = c0200n.f3496e;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c0200n.f3496e = i6 - Integer.MIN_VALUE;
                    } else {
                        c0200n = new C0200n(this, dVar);
                    }
                } else {
                    c0200n = new C0200n(this, dVar);
                }
                Object obj2 = c0200n.f3495d;
                p083v2.a aVar2 = p083v2.a.f12117d;
                int i7 = c0200n.f3496e;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j4 = c0200n.f3498g;
                    try {
                        p064q2.a.e(obj2);
                        break;
                    } catch (C0206a e4) {
                        e = e4;
                        if (e.f3601d != j4) {
                            throw e;
                        }
                    }
                    return p064q2.y.f10150a;
                }
                p064q2.a.e(obj2);
                Q q4 = (Q) this.f1e;
                C.J j5 = new C.J((C0611v) this.f2f, interfaceC0193g, 3);
                try {
                    c0200n.f3498g = j5;
                    c0200n.f3496e = 1;
                    q4.collect(j5, c0200n);
                    return aVar2;
                } catch (C0206a e5) {
                    e = e5;
                    j4 = j5;
                }
                if (e.f3601d != j4) {
                    throw e;
                }
                return p064q2.y.f10150a;
        }
    }

    @Override // p047m1.l
    public Object d() {
        return (p047m1.t) this.f1e;
    }

    @Override // p092y1.d
    public String f() {
        return (String) this.f1e;
    }

    @Override // N1.i
    public void h(N1.b bVar, Bitmap bitmap, Map map) {
        int i4;
        Object objRemove;
        int I3 = E1.b.I(bitmap);
        N1.f fVar = (N1.f) this.f2f;
        synchronized (fVar.f8766c) {
            i4 = fVar.f8764a;
        }
        if (I3 <= i4) {
            ((N1.f) this.f2f).c(bVar, new N1.e(bitmap, map, I3));
            return;
        }
        N1.f fVar2 = (N1.f) this.f2f;
        fVar2.getClass();
        synchronized (fVar2.f8766c) {
            P1.n nVar = fVar2.f8765b;
            nVar.getClass();
            objRemove = nVar.f2874a.remove(bVar);
            if (objRemove != null) {
                fVar2.f8767d -= fVar2.d(bVar, objRemove);
            }
        }
        if (objRemove != null) {
            fVar2.a(bVar, objRemove, null);
        }
        ((N1.j) this.f1e).d(bVar, bitmap, map, I3);
    }

    @Override // p092y1.d
    public void i(p092y1.c cVar) {
        Object[] objArr = (Object[]) this.f2f;
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i4 = 0;
        while (i4 < length) {
            Object obj = objArr[i4];
            i4++;
            if (obj == null) {
                cVar.s(i4);
            } else if (obj instanceof byte[]) {
                cVar.J(i4, (byte[]) obj);
            } else if (obj instanceof Float) {
                cVar.t(i4, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                cVar.t(i4, ((Number) obj).doubleValue());
            } else if (obj instanceof Long) {
                cVar.E(i4, ((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                cVar.E(i4, ((Number) obj).intValue());
            } else if (obj instanceof Short) {
                cVar.E(i4, ((Number) obj).shortValue());
            } else if (obj instanceof Byte) {
                cVar.E(i4, ((Number) obj).byteValue());
            } else if (obj instanceof String) {
                cVar.h(i4, (String) obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i4 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
                cVar.E(i4, ((Boolean) obj).booleanValue() ? 1L : 0L);
            }
        }
    }

    @Override // p047m1.l
    public boolean k(CharSequence charSequence, int i4, int i5, p047m1.q qVar) {
        if ((qVar.f8997c & 4) > 0) {
            return true;
        }
        if (((p047m1.t) this.f1e) == null) {
            this.f1e = new p047m1.t(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((I0.E) this.f2f).getClass();
        ((p047m1.t) this.f1e).setSpan(new p047m1.r(qVar), i4, i5, 33);
        return true;
    }

    @Override // p069s0.c0
    public void l(b0 b0Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2f;
        linkedHashMap.clear();
        Iterator it = b0Var.f10647d.iterator();
        while (it.hasNext()) {
            Object objB = ((p080v.v) this.f1e).b(it.next());
            Integer num = (Integer) linkedHashMap.get(objB);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(objB, Integer.valueOf(iIntValue + 1));
            }
        }
    }

    @Override // p069s0.c0
    public boolean m(Object obj, Object obj2) {
        p080v.v vVar = (p080v.v) this.f1e;
        return E2.l.a(vVar.b(obj), vVar.b(obj2));
    }

    @Override // F0.e
    public int n(int i4) {
        do {
            F0.f fVar = (F0.f) this.f2f;
            fVar.a(i4);
            i4 = ((BreakIterator) fVar.f1005e).preceding(i4);
            if (i4 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1e).charAt(i4)));
        return i4;
    }

    public boolean o(long j4) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((A) this.f2f).f1e;
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i4);
            if (p054o0.r.a(((p054o0.u) obj).f9504a, j4)) {
                break;
            }
            i4++;
        }
        p054o0.u uVar = (p054o0.u) obj;
        if (uVar != null) {
            return uVar.f9511h;
        }
        return false;
    }

    @Override // F0.e
    public int p(int i4) {
        do {
            F0.f fVar = (F0.f) this.f2f;
            fVar.a(i4);
            i4 = ((BreakIterator) fVar.f1005e).following(i4);
            if (i4 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.f1e).charAt(i4 - 1)));
        return i4;
    }

    public void q(p077u0.D d4) {
        if (d4.D()) {
            ((q0) this.f1e).add(d4);
        } else {
            p013d1.r.r("DepthSortedSet.add called on an unattached node");
            throw null;
        }
    }

    public void r(p077u0.D d4, boolean z3) {
        A a3 = (A) this.f2f;
        A a4 = (A) this.f1e;
        if (z3) {
            a4.q(d4);
            a3.q(d4);
        } else {
            if (((q0) a4.f1e).contains(d4)) {
                return;
            }
            a3.q(d4);
        }
    }

    public J0.w s(List list) {
        J0.i iVar;
        Exception e4;
        try {
            int size = list.size();
            int i4 = 0;
            iVar = null;
            while (i4 < size) {
                try {
                    J0.i iVar2 = (J0.i) list.get(i4);
                    try {
                        iVar2.a((J0.j) this.f2f);
                        i4++;
                        iVar = iVar2;
                    } catch (Exception e5) {
                        e4 = e5;
                        iVar = iVar2;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(((J0.j) this.f2f).f2240a.b());
                        sb2.append(", composition=");
                        sb2.append(((J0.j) this.f2f).c());
                        sb2.append(", selection=");
                        J0.j jVar = (J0.j) this.f2f;
                        sb2.append((Object) D0.I.g(p046m0.d.p(jVar.f2241b, jVar.f2242c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        p067r2.l.L(list, sb, new w(iVar, this, 9), 60);
                        String string = sb.toString();
                        E2.l.d("StringBuilder().apply(builderAction).toString()", string);
                        throw new RuntimeException(string, e4);
                    }
                } catch (Exception e6) {
                    e4 = e6;
                }
            }
            J0.j jVar2 = (J0.j) this.f2f;
            jVar2.getClass();
            C0048g c0048g = new C0048g(jVar2.f2240a.toString(), null, 6);
            J0.j jVar3 = (J0.j) this.f2f;
            long jP = p046m0.d.p(jVar3.f2241b, jVar3.f2242c);
            D0.I i5 = D0.I.f(((J0.w) this.f1e).f2272b) ? null : new D0.I(jP);
            J0.w wVar = new J0.w(c0048g, i5 != null ? i5.f627a : p046m0.d.p(D0.I.d(jP), D0.I.e(jP)), ((J0.j) this.f2f).c());
            this.f1e = wVar;
            return wVar;
        } catch (Exception e7) {
            iVar = null;
            e4 = e7;
        }
    }

    public boolean t(p077u0.D d4, boolean z3) {
        boolean zContains = ((q0) ((A) this.f1e).f1e).contains(d4);
        if (z3) {
            return zContains;
        }
        return zContains || ((q0) ((A) this.f2f).f1e).contains(d4);
    }

    public String toString() {
        switch (this.f0d) {
            case 15:
                return "Bounds{lower=" + ((X0.c) this.f1e) + " upper=" + ((X0.c) this.f2f) + "}";
            case 20:
                return ((q0) this.f1e).toString();
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: B0.n.h(B0.n, boolean, int):java.util.List */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:662:0x0345 */
    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:281:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:294:0x05db  */
    /* JADX WARN: Code duplicated, block: B:377:0x072f  */
    /* JADX WARN: Code duplicated, block: B:378:0x0731  */
    /* JADX WARN: Code duplicated, block: B:380:0x073b  */
    /* JADX WARN: Code duplicated, block: B:383:0x0748 A[LOOP:8: B:379:0x0739->B:383:0x0748, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:386:0x0750  */
    /* JADX WARN: Code duplicated, block: B:388:0x0756  */
    /* JADX WARN: Code duplicated, block: B:390:0x0760  */
    /* JADX WARN: Code duplicated, block: B:392:0x0768  */
    /* JADX WARN: Code duplicated, block: B:492:0x095b  */
    /* JADX WARN: Code duplicated, block: B:526:0x09de  */
    /* JADX WARN: Code duplicated, block: B:561:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:621:0x0be4  */
    /* JADX WARN: Code duplicated, block: B:672:0x074d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:0x074e A[EDGE_INSN: B:673:0x074e->B:385:0x074e BREAK  A[LOOP:8: B:379:0x0739->B:383:0x0748], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v118, types: [java.util.ArrayList] */
    public p016e1.d u(int i4) {
        C0897t c0897t;
        p016e1.d dVar;
        AccessibilityNodeInfo accessibilityNodeInfo;
        B0.n nVar;
        LinkedHashMap linkedHashMap;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        p016e1.d dVar2;
        int i5;
        int i6;
        int i7;
        C0897t c0897t2;
        int i8;
        int i9;
        p016e1.d dVar3;
        boolean z3;
        boolean z4;
        int i10;
        C0884m c0884m;
        p077u0.D dS;
        B0.i iVarO;
        boolean zA;
        Object obj;
        boolean z5;
        boolean z6;
        boolean zBooleanValue;
        p067r2.t tVar;
        List list;
        ?? arrayList;
        C0091h c0091h;
        p067r2.t tVar2;
        int i11;
        N nA;
        boolean z7 = true;
        p081v0.D d4 = (p081v0.D) this.f2f;
        C0897t c0897t3 = d4.f11714d;
        C0882l viewTreeOwners = c0897t3.getViewTreeOwners();
        if (((viewTreeOwners == null || (nA = viewTreeOwners.f11949a.a()) == null) ? null : nA.f()) == EnumC0421o.f6247d) {
            i5 = i4;
            dVar3 = null;
        } else {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            p016e1.d dVar4 = new p016e1.d(accessibilityNodeInfoObtain);
            AccessibilityNodeInfo accessibilityNodeInfo3 = dVar4.f7702a;
            H0 h4 = (H0) d4.l().f(i4);
            if (h4 == null) {
                i5 = i4;
                dVar3 = null;
            } else {
                B0.n nVar2 = h4.f11751a;
                if (i4 == -1) {
                    Object parentForAccessibility = c0897t3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    dVar4.f7703b = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    B0.n nVarJ = nVar2.j();
                    Integer numValueOf = nVarJ != null ? Integer.valueOf(nVarJ.f298g) : null;
                    if (numValueOf == null) {
                        p013d1.r.s("semanticsNode " + i4 + " has null parent");
                        throw null;
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == c0897t3.getSemanticsOwner().a().f298g) {
                        iIntValue = -1;
                    }
                    dVar4.f7703b = iIntValue;
                    accessibilityNodeInfoObtain.setParent(c0897t3, iIntValue);
                }
                dVar4.f7704c = i4;
                accessibilityNodeInfoObtain.setSource(c0897t3, i4);
                accessibilityNodeInfoObtain.setBoundsInScreen(d4.c(h4));
                dVar4.f("android.view.View");
                if (nVar2.f295d.f284d.containsKey(B0.q.f339w)) {
                    dVar4.f("android.widget.EditText");
                }
                B0.t tVar3 = B0.q.f336t;
                B0.i iVar = nVar2.f295d;
                LinkedHashMap linkedHashMap2 = iVar.f284d;
                if (linkedHashMap2.containsKey(tVar3)) {
                    dVar4.f("android.widget.TextView");
                }
                Object obj2 = linkedHashMap2.get(B0.q.f334r);
                if (obj2 == null) {
                    obj2 = null;
                }
                B0.f fVar = (B0.f) obj2;
                if (fVar != null && (nVar2.f296e || B0.n.h(nVar2, true, 4).isEmpty())) {
                    int i12 = fVar.f253a;
                    if (B0.f.a(i12, 4)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c0897t3.getContext().getResources().getString(R.string.tab));
                    } else if (B0.f.a(i12, 2)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c0897t3.getContext().getResources().getString(R.string.switch_role));
                    } else {
                        String strV = p081v0.K.v(i12);
                        if (!B0.f.a(i12, 5) || nVar2.m() || iVar.f285e) {
                            dVar4.f(strV);
                        }
                    }
                }
                accessibilityNodeInfoObtain.setPackageName(c0897t3.getContext().getPackageName());
                accessibilityNodeInfoObtain.setImportantForAccessibility(p081v0.K.n(nVar2));
                List listH = B0.n.h(nVar2, true, 4);
                int size = listH.size();
                int i13 = 0;
                while (i13 < size) {
                    B0.n nVar3 = (B0.n) listH.get(i13);
                    int i14 = size;
                    if (d4.l().b(nVar3.f298g)) {
                        if (c0897t3.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(nVar3.f294c) != null) {
                            throw new ClassCastException();
                        }
                        int i15 = nVar3.f298g;
                        if (i15 != -1) {
                            accessibilityNodeInfoObtain.addChild(c0897t3, i15);
                        }
                    }
                    i13++;
                    z7 = true;
                    size = i14;
                }
                boolean z8 = z7;
                if (i4 == d4.f11724n) {
                    accessibilityNodeInfo3.setAccessibilityFocused(z8);
                    dVar4.a(p016e1.b.f7693d);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    dVar4.a(p016e1.b.f7692c);
                }
                C0048g c0048gO = p081v0.D.o(nVar2);
                if (c0048gO != null) {
                    c0897t3.getFontFamilyResolver();
                    P0.b density = c0897t3.getDensity();
                    String str = c0048gO.f655a;
                    SpannableString spannableString2 = new SpannableString(str);
                    List list2 = c0048gO.f656b;
                    if (list2 != null) {
                        int size2 = list2.size();
                        int i16 = 0;
                        while (i16 < size2) {
                            int i17 = size2;
                            C0046e c0046e = (C0046e) list2.get(i16);
                            List list3 = list2;
                            D0.B b4 = (D0.B) c0046e.f651a;
                            C0897t c0897t4 = c0897t3;
                            p016e1.d dVar5 = dVar4;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long jB = b4.f583a.b();
                            O0.l cVar = b4.f583a;
                            B0.n nVar4 = nVar2;
                            LinkedHashMap linkedHashMap3 = linkedHashMap2;
                            if (!C0518u.d(jB, cVar.b())) {
                                cVar = jB != 16 ? new O0.c(jB) : O0.j.f2701a;
                            }
                            long jB2 = cVar.b();
                            int i18 = c0046e.f652b;
                            int i19 = c0046e.f653c;
                            p000a.a.x0(spannableString2, jB2, i18, i19);
                            p000a.a.y0(spannableString2, b4.f584b, density, i18, i19);
                            I0.y yVar = b4.f585c;
                            I0.s sVar = b4.f586d;
                            if (yVar == null && sVar == null) {
                                i11 = 33;
                            } else {
                                if (yVar == null) {
                                    yVar = I0.y.f1772h;
                                }
                                StyleSpan styleSpan = new StyleSpan(G2.a.v(yVar, sVar != null ? sVar.f1763a : 0));
                                i11 = 33;
                                spannableString2.setSpan(styleSpan, i18, i19, 33);
                            }
                            O0.h hVar = b4.f595m;
                            if (hVar != null) {
                                int i20 = hVar.f2699a;
                                if ((i20 | 1) == i20) {
                                    spannableString2.setSpan(new UnderlineSpan(), i18, i19, i11);
                                }
                                if ((i20 | 2) == i20) {
                                    spannableString2.setSpan(new StrikethroughSpan(), i18, i19, i11);
                                }
                            }
                            O0.m mVar = b4.f592j;
                            if (mVar != null) {
                                spannableString2.setSpan(new ScaleXSpan(mVar.f2705a), i18, i19, i11);
                            }
                            K0.b bVar = b4.f593k;
                            if (bVar != null) {
                                spannableString2.setSpan(M0.a.f2527a.a(bVar), i18, i19, i11);
                            }
                            long j4 = b4.f594l;
                            if (j4 != 16) {
                                spannableString2.setSpan(new BackgroundColorSpan(AbstractC0514p.F(j4)), i18, i19, i11);
                            }
                            i16++;
                            size2 = i17;
                            list2 = list3;
                            c0897t3 = c0897t4;
                            dVar4 = dVar5;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            nVar2 = nVar4;
                            linkedHashMap2 = linkedHashMap3;
                        }
                    }
                    c0897t = c0897t3;
                    dVar = dVar4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    nVar = nVar2;
                    linkedHashMap = linkedHashMap2;
                    int length = str.length();
                    p067r2.t tVar4 = p067r2.t.f10570d;
                    List list4 = c0048gO.f658d;
                    if (list4 != null) {
                        ArrayList arrayList2 = new ArrayList(list4.size());
                        int size3 = list4.size();
                        int i21 = 0;
                        while (i21 < size3) {
                            Object obj3 = list4.get(i21);
                            C0046e c0046e2 = (C0046e) obj3;
                            if (c0046e2.f651a instanceof D0.L) {
                                tVar2 = tVar4;
                                if (AbstractC0049h.c(0, length, c0046e2.f652b, c0046e2.f653c)) {
                                    arrayList2.add(obj3);
                                }
                            } else {
                                tVar2 = tVar4;
                            }
                            i21++;
                            tVar4 = tVar2;
                        }
                        tVar = tVar4;
                        list = arrayList2;
                    } else {
                        tVar = tVar4;
                        list = tVar;
                    }
                    int size4 = list.size();
                    for (int i22 = 0; i22 < size4; i22++) {
                        C0046e c0046e3 = (C0046e) list.get(i22);
                        D0.L l4 = (D0.L) c0046e3.f651a;
                        if (!(l4 instanceof D0.L)) {
                            throw new B1.c();
                        }
                        spannableString2.setSpan(new TtsSpan.VerbatimBuilder(l4.f633a).build(), c0046e3.f652b, c0046e3.f653c, 33);
                    }
                    int length2 = str.length();
                    if (list4 != null) {
                        arrayList = new ArrayList(list4.size());
                        int size5 = list4.size();
                        for (int i23 = 0; i23 < size5; i23++) {
                            Object obj4 = list4.get(i23);
                            C0046e c0046e4 = (C0046e) obj4;
                            if ((c0046e4.f651a instanceof D0.K) && AbstractC0049h.c(0, length2, c0046e4.f652b, c0046e4.f653c)) {
                                arrayList.add(obj4);
                            }
                        }
                    } else {
                        arrayList = tVar;
                    }
                    int size6 = arrayList.size();
                    int i24 = 0;
                    while (true) {
                        c0091h = d4.f11707G;
                        if (i24 >= size6) {
                            break;
                        }
                        C0046e c0046e5 = (C0046e) arrayList.get(i24);
                        D0.K k4 = (D0.K) c0046e5.f651a;
                        WeakHashMap weakHashMap = (WeakHashMap) c0091h.f1744e;
                        Object uRLSpan = weakHashMap.get(k4);
                        if (uRLSpan == null) {
                            uRLSpan = new URLSpan(k4.f632a);
                            weakHashMap.put(k4, uRLSpan);
                        }
                        spannableString2.setSpan((URLSpan) uRLSpan, c0046e5.f652b, c0046e5.f653c, 33);
                        i24++;
                    }
                    List listA = c0048gO.a(str.length());
                    int size7 = listA.size();
                    for (int i25 = 0; i25 < size7; i25++) {
                        C0046e c0046e6 = (C0046e) listA.get(i25);
                        int i26 = c0046e6.f652b;
                        int i27 = c0046e6.f653c;
                        if (i26 != i27) {
                            Object obj5 = c0046e6.f651a;
                            AbstractC0053l abstractC0053l = (AbstractC0053l) obj5;
                            if (abstractC0053l instanceof C0052k) {
                                abstractC0053l.getClass();
                                E2.l.c("null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url", obj5);
                                C0052k c0052k = (C0052k) obj5;
                                C0046e c0046e7 = new C0046e(c0052k, i26, i27);
                                WeakHashMap weakHashMap2 = (WeakHashMap) c0091h.f1745f;
                                Object uRLSpan2 = weakHashMap2.get(c0046e7);
                                if (uRLSpan2 == null) {
                                    uRLSpan2 = new URLSpan(c0052k.f670a);
                                    weakHashMap2.put(c0046e7, uRLSpan2);
                                }
                                spannableString2.setSpan((URLSpan) uRLSpan2, i26, i27, 33);
                            } else {
                                WeakHashMap weakHashMap3 = (WeakHashMap) c0091h.f1746g;
                                Object gVar = weakHashMap3.get(c0046e6);
                                if (gVar == null) {
                                    gVar = new L0.g(abstractC0053l);
                                    weakHashMap3.put(c0046e6, gVar);
                                }
                                spannableString2.setSpan((ClickableSpan) gVar, i26, i27, 33);
                            }
                        }
                    }
                    spannableString = (SpannableString) p081v0.D.I(spannableString2);
                } else {
                    c0897t = c0897t3;
                    dVar = dVar4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    nVar = nVar2;
                    linkedHashMap = linkedHashMap2;
                    spannableString = null;
                }
                accessibilityNodeInfoObtain.setText(spannableString);
                B0.t tVar5 = B0.q.f315C;
                LinkedHashMap linkedHashMap4 = linkedHashMap;
                if (linkedHashMap4.containsKey(tVar5)) {
                    accessibilityNodeInfoObtain.setContentInvalid(true);
                    Object obj6 = linkedHashMap4.get(tVar5);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    accessibilityNodeInfoObtain.setError((CharSequence) obj6);
                }
                B0.n nVar5 = nVar;
                String strN = d4.n(nVar5);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    Y0.a.h(accessibilityNodeInfo2, strN);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strN);
                }
                accessibilityNodeInfoObtain.setCheckable(p081v0.D.m(nVar5));
                Object obj7 = linkedHashMap4.get(B0.q.f313A);
                if (obj7 == null) {
                    obj7 = null;
                }
                C0.a aVar = (C0.a) obj7;
                if (aVar != null) {
                    if (aVar == C0.a.f560d) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (aVar == C0.a.f561e) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj8 = linkedHashMap4.get(B0.q.f342z);
                if (obj8 == null) {
                    obj8 = null;
                }
                Boolean bool = (Boolean) obj8;
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (fVar == null ? false : B0.f.a(fVar.f253a, 4)) {
                        accessibilityNodeInfoObtain.setSelected(zBooleanValue2);
                    } else {
                        accessibilityNodeInfo2.setChecked(zBooleanValue2);
                    }
                }
                if (!iVar.f285e || B0.n.h(nVar5, true, 4).isEmpty()) {
                    Object obj9 = linkedHashMap4.get(B0.q.f317a);
                    if (obj9 == null) {
                        obj9 = null;
                    }
                    List list5 = (List) obj9;
                    accessibilityNodeInfoObtain.setContentDescription(list5 != null ? (String) p067r2.l.I(list5) : null);
                }
                Object obj10 = linkedHashMap4.get(B0.q.f335s);
                if (obj10 == null) {
                    obj10 = null;
                }
                String str2 = (String) obj10;
                if (str2 != null) {
                    B0.n nVarJ2 = nVar5;
                    while (true) {
                        if (nVarJ2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        B0.t tVar6 = B0.r.f343a;
                        B0.i iVar2 = nVarJ2.f295d;
                        if (iVar2.f284d.containsKey(tVar6)) {
                            zBooleanValue = ((Boolean) iVar2.a(tVar6)).booleanValue();
                            break;
                        }
                        nVarJ2 = nVarJ2.j();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str2);
                    }
                }
                B0.t tVar7 = B0.q.f317a;
                Object obj11 = linkedHashMap4.get(B0.q.f324h);
                if (obj11 == null) {
                    obj11 = null;
                }
                if (((p064q2.y) obj11) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo2.setHeading(true);
                    } else {
                        Bundle extras = accessibilityNodeInfo2.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
                        }
                    }
                }
                accessibilityNodeInfoObtain.setPassword(linkedHashMap4.containsKey(B0.q.f314B));
                accessibilityNodeInfoObtain.setEditable(linkedHashMap4.containsKey(B0.q.E));
                Object obj12 = linkedHashMap4.get(B0.q.f316F);
                if (obj12 == null) {
                    obj12 = null;
                }
                Integer num = (Integer) obj12;
                accessibilityNodeInfoObtain.setMaxTextLength(num != null ? num.intValue() : -1);
                accessibilityNodeInfoObtain.setEnabled(p081v0.K.f(nVar5));
                B0.t tVar8 = B0.q.f327k;
                accessibilityNodeInfoObtain.setFocusable(linkedHashMap4.containsKey(tVar8));
                if (accessibilityNodeInfoObtain.isFocusable()) {
                    accessibilityNodeInfoObtain.setFocused(((Boolean) iVar.a(tVar8)).booleanValue());
                    if (accessibilityNodeInfoObtain.isFocused()) {
                        accessibilityNodeInfo2.addAction(2);
                    } else {
                        accessibilityNodeInfo2.addAction(1);
                    }
                }
                accessibilityNodeInfoObtain.setVisibleToUser(p081v0.K.q(nVar5));
                Object obj13 = linkedHashMap4.get(B0.q.f326j);
                if (obj13 == null) {
                    obj13 = null;
                }
                if (obj13 != null) {
                    throw new ClassCastException();
                }
                accessibilityNodeInfo2.setClickable(false);
                Object obj14 = linkedHashMap4.get(B0.h.f259b);
                if (obj14 == null) {
                    obj14 = null;
                }
                B0.a aVar2 = (B0.a) obj14;
                if (aVar2 == null) {
                    dVar2 = dVar;
                } else {
                    Object obj15 = linkedHashMap4.get(B0.q.f342z);
                    if (obj15 == null) {
                        obj15 = null;
                    }
                    boolean zA2 = E2.l.a(obj15, Boolean.TRUE);
                    if (fVar == null ? false : B0.f.a(fVar.f253a, 4)) {
                        z6 = true;
                    } else if (fVar == null ? false : B0.f.a(fVar.f253a, 3)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    accessibilityNodeInfo2.setClickable(!z6 || (z6 && !zA2));
                    if (p081v0.K.f(nVar5) && accessibilityNodeInfoObtain.isClickable()) {
                        p016e1.b bVar2 = new p016e1.b(null, 16, aVar2.f244a, null);
                        dVar2 = dVar;
                        dVar2.a(bVar2);
                    } else {
                        dVar2 = dVar;
                    }
                }
                accessibilityNodeInfo2.setLongClickable(false);
                Object obj16 = linkedHashMap4.get(B0.h.f260c);
                if (obj16 == null) {
                    obj16 = null;
                }
                B0.a aVar3 = (B0.a) obj16;
                if (aVar3 != null) {
                    accessibilityNodeInfo2.setLongClickable(true);
                    if (p081v0.K.f(nVar5)) {
                        dVar2.a(new p016e1.b(null, 32, aVar3.f244a, null));
                    }
                }
                Object obj17 = linkedHashMap4.get(B0.h.f272o);
                if (obj17 == null) {
                    obj17 = null;
                }
                B0.a aVar4 = (B0.a) obj17;
                if (aVar4 != null) {
                    dVar2.a(new p016e1.b(null, 16384, aVar4.f244a, null));
                }
                if (p081v0.K.f(nVar5)) {
                    Object obj18 = linkedHashMap4.get(B0.h.f266i);
                    if (obj18 == null) {
                        obj18 = null;
                    }
                    B0.a aVar5 = (B0.a) obj18;
                    if (aVar5 != null) {
                        dVar2.a(new p016e1.b(null, 2097152, aVar5.f244a, null));
                    }
                    Object obj19 = linkedHashMap4.get(B0.h.f271n);
                    if (obj19 == null) {
                        obj19 = null;
                    }
                    B0.a aVar6 = (B0.a) obj19;
                    if (aVar6 != null) {
                        dVar2.a(new p016e1.b(null, android.R.id.accessibilityActionImeEnter, aVar6.f244a, null));
                    }
                    Object obj20 = linkedHashMap4.get(B0.h.f273p);
                    if (obj20 == null) {
                        obj20 = null;
                    }
                    B0.a aVar7 = (B0.a) obj20;
                    if (aVar7 != null) {
                        dVar2.a(new p016e1.b(null, androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE, aVar7.f244a, null));
                    }
                    Object obj21 = linkedHashMap4.get(B0.h.f274q);
                    if (obj21 == null) {
                        obj21 = null;
                    }
                    B0.a aVar8 = (B0.a) obj21;
                    if (aVar8 != null && accessibilityNodeInfoObtain.isFocused()) {
                        ClipDescription primaryClipDescription = c0897t.getClipboardManager().f11925a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            dVar2.a(new p016e1.b(null, 32768, aVar8.f244a, null));
                        }
                    }
                }
                String strP = p081v0.D.p(nVar5);
                if (!(strP == null || strP.length() == 0)) {
                    accessibilityNodeInfoObtain.setTextSelection(d4.k(nVar5), d4.j(nVar5));
                    Object obj22 = linkedHashMap4.get(B0.h.f265h);
                    if (obj22 == null) {
                        obj22 = null;
                    }
                    B0.a aVar9 = (B0.a) obj22;
                    dVar2.a(new p016e1.b(null, 131072, aVar9 != null ? aVar9.f244a : null, null));
                    accessibilityNodeInfo2.addAction(256);
                    accessibilityNodeInfo2.addAction(512);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    Object obj23 = linkedHashMap4.get(B0.q.f317a);
                    if (obj23 == null) {
                        obj23 = null;
                    }
                    List list6 = (List) obj23;
                    if ((list6 == null || list6.isEmpty()) && linkedHashMap4.containsKey(B0.h.f258a)) {
                        if (iVar.f284d.containsKey(B0.q.f339w)) {
                            Object obj24 = iVar.f284d.get(tVar8);
                            if (obj24 == null) {
                                obj24 = null;
                            }
                            if (E2.l.a(obj24, Boolean.TRUE)) {
                                c0884m = C0884m.f11956i;
                                dS = nVar5.f294c.s();
                                while (true) {
                                    if (dS != null) {
                                        dS = null;
                                        break;
                                    }
                                    if (((Boolean) c0884m.invoke(dS)).booleanValue()) {
                                        break;
                                        break;
                                    }
                                    dS = dS.s();
                                }
                                if (dS != null) {
                                    iVarO = dS.o();
                                    if (iVarO != null) {
                                        obj = iVarO.f284d.get(B0.q.f327k);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        zA = E2.l.a(obj, Boolean.TRUE);
                                    } else {
                                        zA = false;
                                    }
                                    if (zA) {
                                    }
                                }
                            }
                        } else {
                            c0884m = C0884m.f11956i;
                            dS = nVar5.f294c.s();
                            while (true) {
                                if (dS != null) {
                                    dS = null;
                                    break;
                                }
                                if (((Boolean) c0884m.invoke(dS)).booleanValue()) {
                                    break;
                                }
                                dS = dS.s();
                            }
                            if (dS != null) {
                                iVarO = dS.o();
                                if (iVarO != null) {
                                    obj = iVarO.f284d.get(B0.q.f327k);
                                    if (obj == null) {
                                        obj = null;
                                    }
                                    zA = E2.l.a(obj, Boolean.TRUE);
                                } else {
                                    zA = false;
                                }
                                z5 = zA ? false : true;
                            }
                        }
                        if (!z5) {
                            accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                        }
                    }
                }
                int i28 = Build.VERSION.SDK_INT;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add("androidx.compose.ui.semantics.id");
                CharSequence charSequenceE = dVar2.e();
                if (!(charSequenceE == null || charSequenceE.length() == 0) && linkedHashMap4.containsKey(B0.h.f258a)) {
                    arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                }
                if (linkedHashMap4.containsKey(B0.q.f335s)) {
                    arrayList3.add("androidx.compose.ui.semantics.testTag");
                }
                accessibilityNodeInfoObtain.setAvailableExtraData(arrayList3);
                Object obj25 = linkedHashMap4.get(B0.q.f319c);
                if (obj25 == null) {
                    obj25 = null;
                }
                B0.e eVar = (B0.e) obj25;
                if (eVar != null) {
                    B0.t tVar9 = B0.h.f264g;
                    if (linkedHashMap4.containsKey(tVar9)) {
                        dVar2.f("android.widget.SeekBar");
                    } else {
                        dVar2.f("android.widget.ProgressBar");
                    }
                    B0.e eVar2 = B0.e.f250c;
                    K2.a aVar10 = eVar.f251a;
                    if (eVar != eVar2) {
                        accessibilityNodeInfo2.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(aVar10.f2460a).floatValue(), Float.valueOf(aVar10.f2461b).floatValue(), 0.0f));
                    }
                    if (iVar.f284d.containsKey(tVar9) && p081v0.K.f(nVar5)) {
                        if (0.0f < E1.b.y(Float.valueOf(aVar10.f2461b).floatValue(), Float.valueOf(aVar10.f2460a).floatValue())) {
                            dVar2.a(p016e1.b.f7694e);
                        }
                        if (0.0f > E1.b.z(Float.valueOf(aVar10.f2460a).floatValue(), Float.valueOf(aVar10.f2461b).floatValue())) {
                            dVar2.a(p016e1.b.f7695f);
                        }
                    }
                }
                AbstractC0905x.a(dVar2, nVar5);
                Object obj26 = nVar5.i().f284d.get(B0.q.f322f);
                if (obj26 == null) {
                    obj26 = null;
                }
                B0.b bVar3 = (B0.b) obj26;
                if (bVar3 != null) {
                    accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(bVar3.f246a, bVar3.f247b, false, 0));
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    Object obj27 = nVar5.i().f284d.get(B0.q.f321e);
                    if (obj27 == null) {
                        obj27 = null;
                    }
                    if (obj27 != null) {
                        List listH2 = B0.n.h(nVar5, true, 4);
                        int size8 = listH2.size();
                        for (int i29 = 0; i29 < size8; i29++) {
                            B0.n nVar6 = (B0.n) listH2.get(i29);
                            if (nVar6.i().f284d.containsKey(B0.q.f342z)) {
                                arrayList4.add(nVar6);
                            }
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        boolean zF = p067r2.x.f(arrayList4);
                        accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zF ? 1 : arrayList4.size(), zF ? arrayList4.size() : 1, false, 0));
                    }
                }
                Object obj28 = nVar5.i().f284d.get(B0.q.f323g);
                if (obj28 == null) {
                    obj28 = null;
                }
                if (obj28 != null) {
                    throw new ClassCastException();
                }
                B0.n nVarJ3 = nVar5.j();
                if (nVarJ3 != null) {
                    Object obj29 = nVarJ3.i().f284d.get(B0.q.f321e);
                    if (obj29 == null) {
                        obj29 = null;
                    }
                    if (obj29 != null) {
                        Object obj30 = nVarJ3.i().f284d.get(B0.q.f322f);
                        if (obj30 == null) {
                            obj30 = null;
                        }
                        B0.b bVar4 = (B0.b) obj30;
                        if (bVar4 == null || (bVar4.f246a >= 0 && bVar4.f247b >= 0)) {
                            if (nVar5.i().f284d.containsKey(B0.q.f342z)) {
                                ArrayList arrayList5 = new ArrayList();
                                List listH3 = B0.n.h(nVarJ3, true, 4);
                                int size9 = listH3.size();
                                int i30 = 0;
                                int i31 = 0;
                                while (i30 < size9) {
                                    B0.n nVar7 = (B0.n) listH3.get(i30);
                                    if (nVar7.i().f284d.containsKey(B0.q.f342z)) {
                                        arrayList5.add(nVar7);
                                        if (nVar7.f294c.t() < nVar5.f294c.t()) {
                                            i10 = 1;
                                            i31++;
                                        } else {
                                            i10 = 1;
                                        }
                                    } else {
                                        i10 = 1;
                                    }
                                    i30 += i10;
                                }
                                if (!arrayList5.isEmpty()) {
                                    boolean zF2 = p067r2.x.f(arrayList5);
                                    int i32 = zF2 ? 0 : i31;
                                    int i33 = zF2 ? i31 : 0;
                                    Object obj31 = nVar5.i().f284d.get(B0.q.f342z);
                                    Object obj32 = obj31;
                                    if (obj31 == null) {
                                        obj32 = Boolean.FALSE;
                                    }
                                    accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i32, 1, i33, 1, false, ((Boolean) obj32).booleanValue()));
                                }
                            }
                        }
                    }
                }
                Object obj33 = iVar.f284d.get(B0.q.f331o);
                if (obj33 == null) {
                    obj33 = null;
                }
                B0.g gVar2 = (B0.g) obj33;
                Object obj34 = iVar.f284d.get(B0.h.f261d);
                if (obj34 == null) {
                    obj34 = null;
                }
                B0.a aVar11 = (B0.a) obj34;
                if (gVar2 != null && aVar11 != null) {
                    Object obj35 = nVar5.i().f284d.get(B0.q.f322f);
                    if (obj35 == null) {
                        obj35 = null;
                    }
                    if (obj35 == null) {
                        Object obj36 = nVar5.i().f284d.get(B0.q.f321e);
                        if (obj36 == null) {
                            obj36 = null;
                        }
                        if (obj36 != null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    } else {
                        z4 = true;
                    }
                    if (!z4) {
                        dVar2.f("android.widget.HorizontalScrollView");
                    }
                    if (((Number) gVar2.a().a()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (p081v0.K.f(nVar5)) {
                        if (p081v0.D.v(gVar2)) {
                            dVar2.a(p016e1.b.f7694e);
                            dVar2.a(!p081v0.K.g(nVar5) ? p016e1.b.f7699j : p016e1.b.f7697h);
                        }
                        if (p081v0.D.u(gVar2)) {
                            dVar2.a(p016e1.b.f7695f);
                            dVar2.a(!p081v0.K.g(nVar5) ? p016e1.b.f7697h : p016e1.b.f7699j);
                        }
                    }
                }
                B0.g gVar3 = (B0.g) E1.b.O(nVar5.k(), B0.q.f332p);
                if (gVar3 != null && aVar11 != null) {
                    Object obj37 = nVar5.i().f284d.get(B0.q.f322f);
                    if (obj37 == null) {
                        obj37 = null;
                    }
                    if (obj37 == null) {
                        Object obj38 = nVar5.i().f284d.get(B0.q.f321e);
                        if (obj38 == null) {
                            obj38 = null;
                        }
                        if (obj38 != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        dVar2.f("android.widget.ScrollView");
                    }
                    if (((Number) gVar3.a().a()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (p081v0.K.f(nVar5)) {
                        if (p081v0.D.v(gVar3)) {
                            dVar2.a(p016e1.b.f7694e);
                            dVar2.a(p016e1.b.f7698i);
                        }
                        if (p081v0.D.u(gVar3)) {
                            dVar2.a(p016e1.b.f7695f);
                            dVar2.a(p016e1.b.f7696g);
                        }
                    }
                }
                if (i28 >= 29) {
                    AbstractC0907y.a(dVar2, nVar5);
                }
                CharSequence charSequence = (CharSequence) E1.b.O(nVar5.k(), B0.q.f320d);
                if (i28 >= 28) {
                    accessibilityNodeInfo2.setPaneTitle(charSequence);
                } else {
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                }
                if (p081v0.K.f(nVar5)) {
                    B0.a aVar12 = (B0.a) E1.b.O(nVar5.k(), B0.h.f275r);
                    if (aVar12 != null) {
                        dVar2.a(new p016e1.b(MediaUtils.TRANSACTION_SIZE_LIMIT_IN_BYTES, aVar12.f244a));
                    }
                    B0.a aVar13 = (B0.a) E1.b.O(nVar5.k(), B0.h.f276s);
                    if (aVar13 != null) {
                        dVar2.a(new p016e1.b(524288, aVar13.f244a));
                    }
                    B0.a aVar14 = (B0.a) E1.b.O(nVar5.k(), B0.h.f277t);
                    if (aVar14 != null) {
                        dVar2.a(new p016e1.b(ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, aVar14.f244a));
                    }
                    B0.i iVarK = nVar5.k();
                    B0.t tVar10 = B0.h.f279v;
                    if (iVarK.f284d.containsKey(tVar10)) {
                        List list7 = (List) nVar5.k().a(tVar10);
                        int size10 = list7.size();
                        p041l.r rVar = p081v0.D.f11702N;
                        if (size10 >= rVar.f8777b) {
                            throw new IllegalStateException("Can't have more than " + rVar.f8777b + " custom actions for one widget");
                        }
                        p041l.I i34 = new p041l.I(0);
                        p041l.x xVar = p041l.E.f8720a;
                        p041l.x xVar2 = new p041l.x();
                        p041l.I i35 = d4.f11730t;
                        i5 = i4;
                        if (p045m.a.a(i35.f8726f, i5, i35.f8724d) >= 0) {
                            p041l.x xVar3 = (p041l.x) i35.b(i5);
                            p041l.r rVar2 = new p041l.r();
                            int[] iArr = rVar.f8776a;
                            int i36 = rVar.f8777b;
                            for (int i37 = 0; i37 < i36; i37++) {
                                rVar2.a(iArr[i37]);
                            }
                            ArrayList arrayList6 = new ArrayList();
                            if (list7.size() > 0) {
                                p046m0.a.k(list7.get(0));
                                E2.l.b(xVar3);
                                throw null;
                            }
                            if (arrayList6.size() > 0) {
                                p046m0.a.k(arrayList6.get(0));
                                rVar2.c(0);
                                throw null;
                            }
                        } else if (list7.size() > 0) {
                            p046m0.a.k(list7.get(0));
                            rVar.c(0);
                            throw null;
                        }
                        d4.f11729s.c(i5, i34);
                        i35.c(i5, xVar2);
                    } else {
                        i5 = i4;
                    }
                } else {
                    i5 = i4;
                }
                boolean zR = d4.r(nVar5);
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfo2.setScreenReaderFocusable(zR);
                } else {
                    Bundle extras2 = accessibilityNodeInfo2.getExtras();
                    if (extras2 != null) {
                        extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zR ? 1 : 0) | (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                    }
                }
                p041l.q qVar = d4.f11705C;
                int iC = qVar.c(i5);
                if (iC >= 0) {
                    i7 = qVar.f8772c[iC];
                    i6 = -1;
                } else {
                    i6 = -1;
                    i7 = -1;
                }
                if (i7 != i6) {
                    p081v0.K.t(c0897t.getAndroidViewsHandler$ui_release(), i7);
                    c0897t2 = c0897t;
                    accessibilityNodeInfo2.setTraversalBefore(c0897t2, i7);
                    d4.b(i5, dVar2, d4.E, null);
                } else {
                    c0897t2 = c0897t;
                }
                p041l.q qVar2 = d4.D;
                int iC2 = qVar2.c(i5);
                if (iC2 >= 0) {
                    i9 = qVar2.f8772c[iC2];
                    i8 = -1;
                } else {
                    i8 = -1;
                    i9 = -1;
                }
                if (i9 != i8) {
                    p081v0.K.t(c0897t2.getAndroidViewsHandler$ui_release(), i9);
                }
                dVar3 = dVar2;
            }
        }
        if (d4.f11726p && i5 == d4.f11724n) {
            d4.f11725o = dVar3;
        }
        return dVar3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, q2.f] */
    public InputMethodManager x() {
        return (InputMethodManager) this.f2f.getValue();
    }

    public p069s0.H y() {
        return (p069s0.H) ((C0116j0) this.f2f).getValue();
    }

    public boolean z() {
        return !(((q0) ((A) this.f2f).f1e).isEmpty() && ((q0) ((A) this.f1e).f1e).isEmpty());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ A(T1.l lVar, int i4) {
        this.f0d = i4;
        this.f1e = lVar;
    }

    public /* synthetic */ A(Object obj, Object obj2, int i4) {
        this.f0d = i4;
        this.f1e = obj;
        this.f2f = obj2;
    }

    public A(F1.l lVar, S1.k kVar) {
        Object jVar;
        this.f0d = 6;
        this.f1e = kVar;
        int i4 = Build.VERSION.SDK_INT;
        if (S1.a.f3153a) {
            jVar = new C0142x(false);
        } else if (i4 != 26 && i4 != 27) {
            jVar = new C0142x(true);
        } else {
            jVar = new S1.j();
        }
        this.f2f = jVar;
    }

    public A(String str, Object[] objArr) {
        this.f0d = 29;
        E2.l.e("query", str);
        this.f1e = str;
        this.f2f = objArr;
    }

    public A(p077u0.D d4, p069s0.H h4) {
        this.f0d = 22;
        this.f1e = d4;
        this.f2f = C0103d.N(h4, W.f1975i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public A(String str) {
        this(str, (Object[]) null);
        this.f0d = 29;
        E2.l.e("query", str);
    }

    public A(int i4, N1.j jVar) {
        this.f0d = 5;
        this.f1e = jVar;
        this.f2f = new N1.f(i4, this);
    }

    public A(View view) {
        this.f0d = 0;
        this.f1e = view;
        this.f2f = p064q2.a.c(p064q2.g.f10126e, new z(0, this));
    }

    public A(String[] strArr, S2.e eVar) {
        this.f0d = 14;
        this.f2f = eVar;
        this.f0d = 14;
        E2.l.e("tables", strArr);
        this.f1e = strArr;
    }

    public A(p080v.v vVar) {
        this.f0d = 25;
        this.f1e = vVar;
        this.f2f = new LinkedHashMap();
    }

    public A(int i4) {
        this.f0d = i4;
        switch (i4) {
            case 3:
                this.f1e = new I0.E(2);
                this.f2f = new H0.b();
                break;
            case 20:
                this.f2f = p064q2.a.c(p064q2.g.f10126e, C0810i.f11343g);
                this.f1e = new q0(new d0(1));
                break;
            case 21:
                this.f1e = new A(20);
                this.f2f = new A(20);
                break;
            case 24:
                this.f1e = new L.d(new p077u0.D[16]);
                break;
            case 26:
                this.f1e = new p016e1.e(this);
                break;
            case 27:
                this.f1e = new L.d(new Reference[16]);
                this.f2f = new ReferenceQueue();
                break;
            default:
                this.f1e = new LinkedHashMap();
                this.f2f = new LinkedHashMap();
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public A(p081v0.D d4) {
        this(26);
        this.f0d = 26;
        this.f2f = d4;
    }
}
