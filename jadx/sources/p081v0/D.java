package p081v0;

import A.A;
import B0.f;
import B0.g;
import B0.h;
import B0.i;
import B0.n;
import C.c0;
import C0.a;
import D0.C0048g;
import D0.G;
import E0.o;
import E1.b;
import E2.l;
import I0.C0091h;
import S2.e;
import V1.C0249i1;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.media3.common.util.Log;
import androidx.media3.extractor.AacUtil;
import com.ar.music.app.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import p005b0.c;
import p013d1.AbstractC0549b;
import p016e1.d;
import p041l.C0631f;
import p041l.I;
import p041l.j;
import p041l.q;
import p041l.r;
import p041l.s;
import p041l.t;
import p064q2.y;
import p067r2.k;
import p067r2.m;
import p072t.E;
import p077u0.Z;

/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC0549b {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final r f11702N;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public s f11703A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final t f11704B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final q f11705C;
    public final q D;
    public final String E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f11706F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final C0091h f11707G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final s f11708H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public G0 f11709I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f11710J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final F.t f11711K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ArrayList f11712L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final B f11713M;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0897t f11714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11715e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B f11716f = new B(this, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AccessibilityManager f11717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f11718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AccessibilityManagerAccessibilityStateChangeListenerC0899u f11719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AccessibilityManagerTouchExplorationStateChangeListenerC0901v f11720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f11721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Handler f11722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final A f11723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11724n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f11725o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11726p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final s f11727q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s f11728r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final I f11729s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final I f11730t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11731u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f11732v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0631f f11733w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final e f11734x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f11735y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public E f11736z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i4 = j.f8753a;
        r rVar = new r(32);
        int i5 = rVar.f8777b;
        if (i5 < 0) {
            StringBuilder sbP = B.j.p("Index ", " must be in 0..", i5);
            sbP.append(rVar.f8777b);
            throw new IndexOutOfBoundsException(sbP.toString());
        }
        int i6 = i5 + 32;
        rVar.b(i6);
        int[] iArr2 = rVar.f8776a;
        int i7 = rVar.f8777b;
        if (i5 != i7) {
            k.x(i6, i5, i7, iArr2, iArr2);
        }
        k.B(i5, 0, 12, iArr, iArr2);
        rVar.f8777b += 32;
        f11702N = rVar;
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [v0.u] */
    /* JADX WARN: Type inference failed for: r2v5, types: [v0.v] */
    public D(C0897t c0897t) {
        this.f11714d = c0897t;
        Object systemService = c0897t.getContext().getSystemService("accessibility");
        l.c("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager", systemService);
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f11717g = accessibilityManager;
        this.f11718h = 100L;
        this.f11719i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: v0.u
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z3) {
                D d4 = this.f12083a;
                d4.f11721k = z3 ? d4.f11717g.getEnabledAccessibilityServiceList(-1) : p067r2.t.f10570d;
            }
        };
        this.f11720j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: v0.v
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z3) {
                D d4 = this.f12085a;
                d4.f11721k = d4.f11717g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f11721k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f11722l = new Handler(Looper.getMainLooper());
        this.f11723m = new A(this);
        this.f11724n = Integer.MIN_VALUE;
        this.f11727q = new s();
        this.f11728r = new s();
        this.f11729s = new I(0);
        this.f11730t = new I(0);
        this.f11731u = -1;
        this.f11733w = new C0631f(0);
        this.f11734x = S2.l.a(1, 6, null);
        this.f11735y = true;
        s sVar = p041l.k.f8754a;
        l.c("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>", sVar);
        this.f11703A = sVar;
        this.f11704B = new t();
        this.f11705C = new q();
        this.D = new q();
        this.E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f11706F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f11707G = new C0091h(5);
        this.f11708H = new s();
        n nVarA = c0897t.getSemanticsOwner().a();
        l.c("null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>", sVar);
        this.f11709I = new G0(nVarA, sVar);
        c0897t.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0903w(0, this));
        this.f11711K = new F.t(12, this);
        this.f11712L = new ArrayList();
        this.f11713M = new B(this, 1);
    }

    public static /* synthetic */ void A(D d4, int i4, int i5, Integer num, int i6) {
        if ((i6 & 4) != 0) {
            num = null;
        }
        d4.z(i4, i5, num, null);
    }

    public static CharSequence I(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int length = charSequence.length();
            int i4 = AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND;
            if (length > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND))) {
                    i4 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i4);
                l.c("null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize", charSequenceSubSequence);
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static boolean m(n nVar) {
        Object obj = nVar.f295d.f284d.get(B0.q.f313A);
        if (obj == null) {
            obj = null;
        }
        a aVar = (a) obj;
        B0.t tVar = B0.q.f334r;
        LinkedHashMap linkedHashMap = nVar.f295d.f284d;
        Object obj2 = linkedHashMap.get(tVar);
        if (obj2 == null) {
            obj2 = null;
        }
        f fVar = (f) obj2;
        boolean z3 = aVar != null;
        Object obj3 = linkedHashMap.get(B0.q.f342z);
        if (((Boolean) (obj3 != null ? obj3 : null)) != null) {
            return fVar != null ? f.a(fVar.f253a, 4) : false ? z3 : true;
        }
        return z3;
    }

    public static C0048g o(n nVar) {
        Object obj = nVar.f295d.f284d.get(B0.q.f339w);
        if (obj == null) {
            obj = null;
        }
        C0048g c0048g = (C0048g) obj;
        Object obj2 = nVar.f295d.f284d.get(B0.q.f336t);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        return c0048g == null ? list != null ? (C0048g) p067r2.l.I(list) : null : c0048g;
    }

    public static String p(n nVar) {
        C0048g c0048g;
        if (nVar == null) {
            return null;
        }
        B0.t tVar = B0.q.f317a;
        i iVar = nVar.f295d;
        LinkedHashMap linkedHashMap = iVar.f284d;
        if (linkedHashMap.containsKey(tVar)) {
            return p046m0.d.J((List) iVar.a(tVar), ",", null, 62);
        }
        B0.t tVar2 = B0.q.f339w;
        if (linkedHashMap.containsKey(tVar2)) {
            Object obj = linkedHashMap.get(tVar2);
            if (obj == null) {
                obj = null;
            }
            C0048g c0048g2 = (C0048g) obj;
            if (c0048g2 != null) {
                return c0048g2.f655a;
            }
            return null;
        }
        Object obj2 = linkedHashMap.get(B0.q.f336t);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        if (list == null || (c0048g = (C0048g) p067r2.l.I(list)) == null) {
            return null;
        }
        return c0048g.f655a;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r3v2, types: [D2.a, E2.m] */
    public static final boolean t(g gVar, float f4) {
        ?? r4 = gVar.f254a;
        return (f4 < 0.0f && ((Number) r4.a()).floatValue() > 0.0f) || (f4 > 0.0f && ((Number) r4.a()).floatValue() < ((Number) gVar.f255b.a()).floatValue());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r3v1, types: [D2.a, E2.m] */
    public static final boolean u(g gVar) {
        ?? r0 = gVar.f254a;
        float fFloatValue = ((Number) r0.a()).floatValue();
        boolean z3 = gVar.f256c;
        return (fFloatValue > 0.0f && !z3) || (((Number) r0.a()).floatValue() < ((Number) gVar.f255b.a()).floatValue() && z3);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r2v0, types: [D2.a, E2.m] */
    public static final boolean v(g gVar) {
        ?? r0 = gVar.f254a;
        float fFloatValue = ((Number) r0.a()).floatValue();
        float fFloatValue2 = ((Number) gVar.f255b.a()).floatValue();
        boolean z3 = gVar.f256c;
        return (fFloatValue < fFloatValue2 && !z3) || (((Number) r0.a()).floatValue() > 0.0f && z3);
    }

    public final void B(int i4, int i5, String str) {
        AccessibilityEvent accessibilityEventG = g(w(i4), 32);
        accessibilityEventG.setContentChangeTypes(i5);
        if (str != null) {
            accessibilityEventG.getText().add(str);
        }
        y(accessibilityEventG);
    }

    public final void C(int i4) {
        E e4 = this.f11736z;
        if (e4 != null) {
            n nVar = (n) e4.f10746f;
            if (i4 != nVar.f298g) {
                return;
            }
            if (SystemClock.uptimeMillis() - e4.f10745e <= 1000) {
                AccessibilityEvent accessibilityEventG = g(w(nVar.f298g), 131072);
                accessibilityEventG.setFromIndex(e4.f10743c);
                accessibilityEventG.setToIndex(e4.f10744d);
                accessibilityEventG.setAction(e4.f10741a);
                accessibilityEventG.setMovementGranularity(e4.f10742b);
                accessibilityEventG.getText().add(p(nVar));
                y(accessibilityEventG);
            }
        }
        this.f11736z = null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0260  */
    /* JADX WARN: Code duplicated, block: B:101:0x027c  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:108:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:110:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x02da  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:129:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:132:0x0307 A[LOOP:4: B:127:0x02f6->B:132:0x0307, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x0315  */
    /* JADX WARN: Code duplicated, block: B:140:0x0329 A[LOOP:5: B:135:0x0311->B:140:0x0329, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x0345 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x034b  */
    /* JADX WARN: Code duplicated, block: B:148:0x034e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:151:0x0355  */
    /* JADX WARN: Code duplicated, block: B:153:0x0359 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0385  */
    /* JADX WARN: Code duplicated, block: B:159:0x03b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:163:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:164:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:168:0x0411  */
    /* JADX WARN: Code duplicated, block: B:171:0x0416  */
    /* JADX WARN: Code duplicated, block: B:176:0x045a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0464  */
    /* JADX WARN: Code duplicated, block: B:179:0x0466  */
    /* JADX WARN: Code duplicated, block: B:183:0x0478  */
    /* JADX WARN: Code duplicated, block: B:186:0x0489 A[LOOP:3: B:182:0x0476->B:186:0x0489, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:190:0x0496  */
    /* JADX WARN: Code duplicated, block: B:193:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:197:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:198:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:202:0x04df  */
    /* JADX WARN: Code duplicated, block: B:204:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:206:0x0501  */
    /* JADX WARN: Code duplicated, block: B:208:0x050d  */
    /* JADX WARN: Code duplicated, block: B:213:0x051d  */
    /* JADX WARN: Code duplicated, block: B:215:0x0528  */
    /* JADX WARN: Code duplicated, block: B:217:0x052e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0535  */
    /* JADX WARN: Code duplicated, block: B:227:0x056a  */
    /* JADX WARN: Code duplicated, block: B:232:0x058e  */
    /* JADX WARN: Code duplicated, block: B:234:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:236:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:237:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:240:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:243:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:245:0x05c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:247:0x05c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x0622  */
    /* JADX WARN: Code duplicated, block: B:276:0x055c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x054e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x0570 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x040b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x00e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x046e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x04ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x0586 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x0512 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x053a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x02be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x048c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x0482 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x030e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x0310 A[EDGE_INSN: B:305:0x0310->B:134:0x0310 BREAK  A[LOOP:4: B:127:0x02f6->B:132:0x0307], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x032e A[EDGE_INSN: B:307:0x032e->B:141:0x032e BREAK  A[LOOP:5: B:135:0x0311->B:140:0x0329], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x0114  */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Code duplicated, block: B:56:0x0131  */
    /* JADX WARN: Code duplicated, block: B:57:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x0169  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x0201  */
    /* JADX WARN: Code duplicated, block: B:88:0x0214  */
    /* JADX WARN: Code duplicated, block: B:91:0x0219  */
    /* JADX WARN: Code duplicated, block: B:92:0x021f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0222  */
    /* JADX WARN: Code duplicated, block: B:96:0x0227  */
    /* JADX WARN: Code duplicated, block: B:98:0x0241  */
    /* JADX WARN: Not found block with instruction: 0x02f3: MOVE (r0v21 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] */
    public final void D(s sVar) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i7;
        int i8;
        int i9;
        F0 f4;
        boolean z3;
        LinkedHashMap linkedHashMap;
        B0.t tVar;
        B0.t tVar2;
        String str;
        char c4;
        boolean zA;
        int i10;
        int i11;
        B0.t tVar3;
        boolean zA2;
        p077u0.D d4;
        LinkedHashMap linkedHashMap2;
        Object obj;
        f fVar;
        boolean zA3;
        char c5;
        Object obj2;
        AccessibilityEvent accessibilityEventG;
        Object obj3;
        String strJ;
        Object obj4;
        List list;
        String strJ2;
        char c6;
        B0.t tVar4;
        String str2;
        Object obj5;
        C0048g c0048g;
        Object obj6;
        CharSequence charSequence;
        CharSequence charSequenceI;
        int length;
        int length2;
        int i12;
        int i13;
        int i14;
        boolean zContainsKey;
        boolean z4;
        boolean z5;
        AccessibilityEvent accessibilityEventH;
        int i15;
        B0.t tVar5;
        boolean zA4;
        int i16;
        Object obj7;
        C0048g c0048g2;
        String str3;
        boolean zA5;
        int size;
        int i17;
        F0 f5;
        Object obj8;
        Object obj9;
        Object value;
        B0.t tVar6;
        B0.a aVar;
        Object obj10;
        B0.a aVar2;
        boolean z6;
        List list2;
        Object obj11;
        List list3;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Object value2;
        Object obj12;
        s sVar2 = sVar;
        ArrayList arrayList3 = this.f11712L;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int[] iArr3 = sVar2.f8779b;
        long[] jArr3 = sVar2.f8778a;
        int length3 = jArr3.length - 2;
        if (length3 < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j4 = jArr3[i18];
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i19 = 8;
                int i20 = 8 - ((~(i18 - length3)) >>> 31);
                long j5 = j4;
                int i21 = 0;
                while (i21 < i20) {
                    if ((j5 & 255) < 128) {
                        int i22 = iArr3[(i18 << 3) + i21];
                        G0 g4 = (G0) this.f11708H.f(i22);
                        if (g4 == null) {
                            i5 = i21;
                            i6 = i20;
                            arrayList2 = arrayList4;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i7 = length3;
                            i8 = i19;
                        } else {
                            H0 h4 = (H0) sVar2.f(i22);
                            n nVar = h4 != null ? h4.f11751a : null;
                            if (nVar == null) {
                                p013d1.r.s("no value for specified key");
                                throw null;
                            }
                            i iVar = nVar.f295d;
                            Iterator it = iVar.iterator();
                            boolean z7 = false;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                i iVar2 = g4.f11748a;
                                if (!zHasNext) {
                                    int i23 = i22;
                                    i5 = i21;
                                    arrayList2 = arrayList4;
                                    iArr2 = iArr3;
                                    jArr2 = jArr3;
                                    i7 = length3;
                                    i8 = 8;
                                    n nVar2 = nVar;
                                    i6 = i20;
                                    if (!z7) {
                                        Iterator it2 = iVar2.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z7 = false;
                                                break;
                                            } else {
                                                if (!nVar2.i().f284d.containsKey((B0.t) ((Map.Entry) it2.next()).getKey())) {
                                                    z7 = true;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    if (!z7) {
                                        break;
                                    }
                                    A(this, w(i23), 2048, 0, 8);
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                G0 g5 = g4;
                                B0.t tVar7 = B0.q.f331o;
                                if (l.a(key, tVar7)) {
                                    i9 = i21;
                                } else {
                                    i9 = i21;
                                    if (!l.a(entry.getKey(), B0.q.f332p)) {
                                        z3 = false;
                                    }
                                    linkedHashMap = iVar2.f284d;
                                    if (z3) {
                                        tVar = (B0.t) entry.getKey();
                                        tVar2 = B0.q.f320d;
                                        if (l.a(tVar, tVar2)) {
                                            Object value3 = entry.getValue();
                                            l.c("null cannot be cast to non-null type kotlin.String", value3);
                                            str = (String) value3;
                                            if (linkedHashMap.containsKey(tVar2)) {
                                                B(i22, 8, str);
                                                c4 = '\b';
                                            } else {
                                                c4 = '\b';
                                            }
                                        } else {
                                            if (l.a(tVar, B0.q.f318b)) {
                                                zA = true;
                                            } else {
                                                zA = l.a(tVar, B0.q.f313A);
                                            }
                                            if (zA) {
                                                A(this, w(i22), 2048, 64, 8);
                                                A(this, w(i22), 2048, 0, 8);
                                                c4 = '\b';
                                            } else {
                                                i10 = i20;
                                                if (l.a(tVar, B0.q.f319c)) {
                                                    A(this, w(i22), 2048, 64, 8);
                                                    A(this, w(i22), 2048, 0, 8);
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    c4 = '\b';
                                                } else {
                                                    tVar3 = B0.q.f342z;
                                                    zA2 = l.a(tVar, tVar3);
                                                    d4 = nVar.f294c;
                                                    arrayList4 = arrayList4;
                                                    linkedHashMap2 = iVar.f284d;
                                                    iArr3 = iArr3;
                                                    if (zA2) {
                                                        obj = linkedHashMap2.get(B0.q.f334r);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        fVar = (f) obj;
                                                        if (fVar == null) {
                                                            zA3 = false;
                                                        } else {
                                                            zA3 = f.a(fVar.f253a, 4);
                                                        }
                                                        if (zA3) {
                                                            obj2 = linkedHashMap2.get(tVar3);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (l.a(obj2, Boolean.TRUE)) {
                                                                accessibilityEventG = g(w(i22), 4);
                                                                n nVar3 = new n(nVar.f292a, true, d4, iVar);
                                                                obj3 = nVar3.i().f284d.get(B0.q.f317a);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                List list4 = (List) obj3;
                                                                if (list4 != null) {
                                                                }
                                                                obj4 = nVar3.i().f284d.get(B0.q.f336t);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                list = (List) obj4;
                                                                if (list != null) {
                                                                    strJ2 = p046m0.d.J(list, ",", null, 62);
                                                                } else {
                                                                    strJ2 = null;
                                                                }
                                                                if (strJ != null) {
                                                                    accessibilityEventG.setContentDescription(strJ);
                                                                }
                                                                if (strJ2 != null) {
                                                                    accessibilityEventG.getText().add(strJ2);
                                                                }
                                                                y(accessibilityEventG);
                                                                nVar = nVar;
                                                                i22 = i22;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                g5 = g5;
                                                                i9 = i9;
                                                                i11 = i10;
                                                                c4 = '\b';
                                                            } else {
                                                                c5 = '\b';
                                                                A(this, w(i22), 2048, 0, 8);
                                                            }
                                                        } else {
                                                            c5 = '\b';
                                                            A(this, w(i22), 2048, 64, 8);
                                                            A(this, w(i22), 2048, 0, 8);
                                                        }
                                                        nVar = nVar;
                                                        i22 = i22;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                        g5 = g5;
                                                        i9 = i9;
                                                        i11 = i10;
                                                        c4 = c5;
                                                    } else {
                                                        c6 = '\b';
                                                        if (l.a(tVar, B0.q.f317a)) {
                                                            int iW = w(i22);
                                                            Object value4 = entry.getValue();
                                                            l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", value4);
                                                            z(iW, 2048, 4, (List) value4);
                                                            c4 = '\b';
                                                        } else {
                                                            tVar4 = B0.q.f339w;
                                                            str2 = "";
                                                            if (l.a(tVar, tVar4)) {
                                                                if (linkedHashMap2.containsKey(h.f266i)) {
                                                                    obj5 = linkedHashMap.get(tVar4);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    c0048g = (C0048g) obj5;
                                                                    if (c0048g == null) {
                                                                        c0048g = "";
                                                                    }
                                                                    obj6 = linkedHashMap2.get(tVar4);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    charSequence = (C0048g) obj6;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequenceI = I(charSequence);
                                                                    length = c0048g.length();
                                                                    length2 = charSequence.length();
                                                                    if (length > length2) {
                                                                        i12 = length2;
                                                                    } else {
                                                                        i12 = length;
                                                                    }
                                                                    i13 = 0;
                                                                    while (true) {
                                                                        jArr3 = jArr3;
                                                                        if (i13 < i12) {
                                                                            length3 = length3;
                                                                            break;
                                                                        }
                                                                        length3 = length3;
                                                                        if (c0048g.charAt(i13) != charSequence.charAt(i13)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i13++;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                        }
                                                                    }
                                                                    i14 = 0;
                                                                    while (i14 < i12 - i13) {
                                                                        i15 = i12;
                                                                        if (c0048g.charAt((length - 1) - i14) != charSequence.charAt((length2 - 1) - i14)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i14++;
                                                                            i12 = i15;
                                                                        }
                                                                    }
                                                                    int i24 = (length - i14) - i13;
                                                                    int i25 = (length2 - i14) - i13;
                                                                    B0.t tVar8 = B0.q.f314B;
                                                                    boolean zContainsKey2 = linkedHashMap.containsKey(tVar8);
                                                                    boolean zContainsKey3 = linkedHashMap2.containsKey(tVar8);
                                                                    zContainsKey = linkedHashMap.containsKey(B0.q.f339w);
                                                                    if (zContainsKey) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                    if (zContainsKey) {
                                                                        z5 = false;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                    if (z4) {
                                                                        accessibilityEventH = h(w(i22), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                    } else {
                                                                        accessibilityEventH = h(w(i22), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                    }
                                                                    accessibilityEventH.setClassName("android.widget.EditText");
                                                                    y(accessibilityEventH);
                                                                    if (z4) {
                                                                        long j6 = ((D0.I) iVar.a(B0.q.f340x)).f627a;
                                                                        accessibilityEventH.setFromIndex((int) (j6 >> 32));
                                                                        accessibilityEventH.setToIndex((int) (j6 & 4294967295L));
                                                                        y(accessibilityEventH);
                                                                    } else {
                                                                        long j7 = ((D0.I) iVar.a(B0.q.f340x)).f627a;
                                                                        accessibilityEventH.setFromIndex((int) (j7 >> 32));
                                                                        accessibilityEventH.setToIndex((int) (j7 & 4294967295L));
                                                                        y(accessibilityEventH);
                                                                    }
                                                                } else {
                                                                    i22 = i22;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    c6 = '\b';
                                                                    g5 = g5;
                                                                    i9 = i9;
                                                                    i10 = i10;
                                                                    A(this, w(i22), 2048, 2, 8);
                                                                }
                                                                i11 = i10;
                                                                g5 = g5;
                                                                c4 = c6;
                                                            } else {
                                                                nVar = nVar;
                                                                i22 = i22;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i9 = i9;
                                                                i11 = i10;
                                                                tVar5 = B0.q.f340x;
                                                                zA4 = l.a(tVar, tVar5);
                                                                i16 = nVar.f298g;
                                                                if (zA4) {
                                                                    obj7 = linkedHashMap2.get(tVar4);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    c0048g2 = (C0048g) obj7;
                                                                    if (c0048g2 != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    D0.I i26 = (D0.I) iVar.a(tVar5);
                                                                    int iW2 = w(i22);
                                                                    long j8 = i26.f627a;
                                                                    g5 = g5;
                                                                    c4 = '\b';
                                                                    y(h(iW2, Integer.valueOf((int) (j8 >> 32)), Integer.valueOf((int) (j8 & 4294967295L)), Integer.valueOf(str2.length()), I(str2)));
                                                                    C(i16);
                                                                    i11 = i11;
                                                                } else {
                                                                    g5 = g5;
                                                                    c4 = '\b';
                                                                    if (l.a(tVar, tVar7)) {
                                                                        zA5 = true;
                                                                    } else {
                                                                        zA5 = l.a(tVar, B0.q.f332p);
                                                                    }
                                                                    if (zA5) {
                                                                        s(d4);
                                                                        size = arrayList3.size();
                                                                        i17 = 0;
                                                                        while (true) {
                                                                            if (i17 < size) {
                                                                                f5 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((F0) arrayList3.get(i17)).f11741d == i22) {
                                                                                    f5 = (F0) arrayList3.get(i17);
                                                                                    break;
                                                                                }
                                                                                i17++;
                                                                            }
                                                                        }
                                                                        l.b(f5);
                                                                        obj8 = linkedHashMap2.get(tVar7);
                                                                        if (obj8 == null) {
                                                                            obj8 = null;
                                                                        }
                                                                        f5.f11745h = (g) obj8;
                                                                        obj9 = linkedHashMap2.get(B0.q.f332p);
                                                                        if (obj9 == null) {
                                                                            obj9 = null;
                                                                        }
                                                                        f5.f11746i = (g) obj9;
                                                                        if (f5.f11742e.contains(f5)) {
                                                                            this.f11714d.getSnapshotObserver().a(f5, this.f11713M, new c0(f5, this, 11));
                                                                        }
                                                                    } else if (l.a(tVar, B0.q.f327k)) {
                                                                        value = entry.getValue();
                                                                        l.c("null cannot be cast to non-null type kotlin.Boolean", value);
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            y(g(w(i16), 8));
                                                                        }
                                                                        A(this, w(i16), 2048, 0, 8);
                                                                    } else {
                                                                        tVar6 = h.f279v;
                                                                        if (l.a(tVar, tVar6)) {
                                                                            list2 = (List) iVar.a(tVar6);
                                                                            obj11 = linkedHashMap.get(tVar6);
                                                                            if (obj11 == null) {
                                                                                obj11 = null;
                                                                            }
                                                                            list3 = (List) obj11;
                                                                            if (list3 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list2.size() <= 0) {
                                                                                    list2.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list3.size() <= 0) {
                                                                                    list3.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z7 = true;
                                                                            } else if (!list2.isEmpty()) {
                                                                                i20 = i11;
                                                                                nVar = nVar;
                                                                                i22 = i22;
                                                                                g4 = g5;
                                                                                i21 = i9;
                                                                                arrayList4 = arrayList4;
                                                                                iArr3 = iArr3;
                                                                                jArr3 = jArr3;
                                                                                length3 = length3;
                                                                                z7 = true;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof B0.a) {
                                                                                Object value5 = entry.getValue();
                                                                                l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", value5);
                                                                                aVar = (B0.a) value5;
                                                                                obj10 = linkedHashMap.get((B0.t) entry.getKey());
                                                                                if (obj10 == null) {
                                                                                    obj10 = null;
                                                                                }
                                                                                if (aVar != obj10) {
                                                                                    if (obj10 instanceof B0.a) {
                                                                                        aVar2 = (B0.a) obj10;
                                                                                        if (l.a(aVar.f244a, aVar2.f244a)) {
                                                                                            p064q2.e eVar = aVar2.f245b;
                                                                                            p064q2.e eVar2 = aVar.f245b;
                                                                                            if (eVar2 == null) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z6) {
                                                                                    z7 = false;
                                                                                }
                                                                            }
                                                                            z7 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i20 = i11;
                                                    nVar = nVar;
                                                    i22 = i22;
                                                    g4 = g5;
                                                    i21 = i9;
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                }
                                                i11 = i10;
                                                i20 = i11;
                                                nVar = nVar;
                                                i22 = i22;
                                                g4 = g5;
                                                i21 = i9;
                                                arrayList4 = arrayList4;
                                                iArr3 = iArr3;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                            }
                                        }
                                        i11 = i20;
                                        i20 = i11;
                                        nVar = nVar;
                                        i22 = i22;
                                        g4 = g5;
                                        i21 = i9;
                                        arrayList4 = arrayList4;
                                        iArr3 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    } else {
                                        value2 = entry.getValue();
                                        obj12 = linkedHashMap.get((B0.t) entry.getKey());
                                        if (obj12 == null) {
                                            obj12 = null;
                                        }
                                        if (l.a(value2, obj12)) {
                                            tVar = (B0.t) entry.getKey();
                                            tVar2 = B0.q.f320d;
                                            if (l.a(tVar, tVar2)) {
                                                Object value6 = entry.getValue();
                                                l.c("null cannot be cast to non-null type kotlin.String", value6);
                                                str = (String) value6;
                                                if (linkedHashMap.containsKey(tVar2)) {
                                                    B(i22, 8, str);
                                                    c4 = '\b';
                                                }
                                            } else {
                                                if (l.a(tVar, B0.q.f318b)) {
                                                    zA = true;
                                                } else {
                                                    zA = l.a(tVar, B0.q.f313A);
                                                }
                                                if (zA) {
                                                    A(this, w(i22), 2048, 64, 8);
                                                    A(this, w(i22), 2048, 0, 8);
                                                    c4 = '\b';
                                                } else {
                                                    i10 = i20;
                                                    if (l.a(tVar, B0.q.f319c)) {
                                                        A(this, w(i22), 2048, 64, 8);
                                                        A(this, w(i22), 2048, 0, 8);
                                                        arrayList4 = arrayList4;
                                                        iArr3 = iArr3;
                                                        c4 = '\b';
                                                    } else {
                                                        tVar3 = B0.q.f342z;
                                                        zA2 = l.a(tVar, tVar3);
                                                        d4 = nVar.f294c;
                                                        arrayList4 = arrayList4;
                                                        linkedHashMap2 = iVar.f284d;
                                                        iArr3 = iArr3;
                                                        if (zA2) {
                                                            obj = linkedHashMap2.get(B0.q.f334r);
                                                            if (obj == null) {
                                                                obj = null;
                                                            }
                                                            fVar = (f) obj;
                                                            if (fVar == null) {
                                                                zA3 = false;
                                                            } else {
                                                                zA3 = f.a(fVar.f253a, 4);
                                                            }
                                                            if (zA3) {
                                                                obj2 = linkedHashMap2.get(tVar3);
                                                                if (obj2 == null) {
                                                                    obj2 = null;
                                                                }
                                                                if (l.a(obj2, Boolean.TRUE)) {
                                                                    accessibilityEventG = g(w(i22), 4);
                                                                    n nVar4 = new n(nVar.f292a, true, d4, iVar);
                                                                    obj3 = nVar4.i().f284d.get(B0.q.f317a);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    List list5 = (List) obj3;
                                                                    strJ = list5 != null ? p046m0.d.J(list5, ",", null, 62) : null;
                                                                    obj4 = nVar4.i().f284d.get(B0.q.f336t);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    list = (List) obj4;
                                                                    if (list != null) {
                                                                        strJ2 = p046m0.d.J(list, ",", null, 62);
                                                                    } else {
                                                                        strJ2 = null;
                                                                    }
                                                                    if (strJ != null) {
                                                                        accessibilityEventG.setContentDescription(strJ);
                                                                    }
                                                                    if (strJ2 != null) {
                                                                        accessibilityEventG.getText().add(strJ2);
                                                                    }
                                                                    y(accessibilityEventG);
                                                                    nVar = nVar;
                                                                    i22 = i22;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    g5 = g5;
                                                                    i9 = i9;
                                                                    i11 = i10;
                                                                    c4 = '\b';
                                                                } else {
                                                                    c5 = '\b';
                                                                    A(this, w(i22), 2048, 0, 8);
                                                                }
                                                            } else {
                                                                c5 = '\b';
                                                                A(this, w(i22), 2048, 64, 8);
                                                                A(this, w(i22), 2048, 0, 8);
                                                            }
                                                            nVar = nVar;
                                                            i22 = i22;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            g5 = g5;
                                                            i9 = i9;
                                                            i11 = i10;
                                                            c4 = c5;
                                                        } else {
                                                            c6 = '\b';
                                                            if (l.a(tVar, B0.q.f317a)) {
                                                                int iW3 = w(i22);
                                                                Object value7 = entry.getValue();
                                                                l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", value7);
                                                                z(iW3, 2048, 4, (List) value7);
                                                                c4 = '\b';
                                                            } else {
                                                                tVar4 = B0.q.f339w;
                                                                str2 = "";
                                                                if (l.a(tVar, tVar4)) {
                                                                    if (linkedHashMap2.containsKey(h.f266i)) {
                                                                        obj5 = linkedHashMap.get(tVar4);
                                                                        if (obj5 == null) {
                                                                            obj5 = null;
                                                                        }
                                                                        c0048g = (C0048g) obj5;
                                                                        if (c0048g == null) {
                                                                            c0048g = "";
                                                                        }
                                                                        obj6 = linkedHashMap2.get(tVar4);
                                                                        if (obj6 == null) {
                                                                            obj6 = null;
                                                                        }
                                                                        charSequence = (C0048g) obj6;
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        charSequenceI = I(charSequence);
                                                                        length = c0048g.length();
                                                                        length2 = charSequence.length();
                                                                        if (length > length2) {
                                                                            i12 = length2;
                                                                        } else {
                                                                            i12 = length;
                                                                        }
                                                                        i13 = 0;
                                                                        while (true) {
                                                                            jArr3 = jArr3;
                                                                            if (i13 < i12) {
                                                                                length3 = length3;
                                                                                break;
                                                                            }
                                                                            length3 = length3;
                                                                            if (c0048g.charAt(i13) != charSequence.charAt(i13)) {
                                                                                break;
                                                                            }
                                                                            i13++;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                        }
                                                                        i14 = 0;
                                                                        while (i14 < i12 - i13) {
                                                                            i15 = i12;
                                                                            if (c0048g.charAt((length - 1) - i14) != charSequence.charAt((length2 - 1) - i14)) {
                                                                                break;
                                                                            }
                                                                            i14++;
                                                                            i12 = i15;
                                                                        }
                                                                        int i27 = (length - i14) - i13;
                                                                        int i28 = (length2 - i14) - i13;
                                                                        B0.t tVar9 = B0.q.f314B;
                                                                        boolean zContainsKey4 = linkedHashMap.containsKey(tVar9);
                                                                        boolean zContainsKey5 = linkedHashMap2.containsKey(tVar9);
                                                                        zContainsKey = linkedHashMap.containsKey(B0.q.f339w);
                                                                        if (zContainsKey || zContainsKey4 || !zContainsKey5) {
                                                                            z4 = false;
                                                                        } else {
                                                                            z4 = true;
                                                                        }
                                                                        if (zContainsKey || !zContainsKey4 || zContainsKey5) {
                                                                            z5 = false;
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                        if (z4 || z5) {
                                                                            accessibilityEventH = h(w(i22), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                        } else {
                                                                            accessibilityEventH = g(w(i22), 16);
                                                                            accessibilityEventH.setFromIndex(i13);
                                                                            accessibilityEventH.setRemovedCount(i27);
                                                                            accessibilityEventH.setAddedCount(i28);
                                                                            accessibilityEventH.setBeforeText(c0048g);
                                                                            accessibilityEventH.getText().add(charSequenceI);
                                                                        }
                                                                        accessibilityEventH.setClassName("android.widget.EditText");
                                                                        y(accessibilityEventH);
                                                                        if (z4 || z5) {
                                                                            long j9 = ((D0.I) iVar.a(B0.q.f340x)).f627a;
                                                                            accessibilityEventH.setFromIndex((int) (j9 >> 32));
                                                                            accessibilityEventH.setToIndex((int) (j9 & 4294967295L));
                                                                            y(accessibilityEventH);
                                                                        }
                                                                    } else {
                                                                        i22 = i22;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                        c6 = '\b';
                                                                        g5 = g5;
                                                                        i9 = i9;
                                                                        i10 = i10;
                                                                        A(this, w(i22), 2048, 2, 8);
                                                                    }
                                                                    i11 = i10;
                                                                    g5 = g5;
                                                                    c4 = c6;
                                                                } else {
                                                                    nVar = nVar;
                                                                    i22 = i22;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    i9 = i9;
                                                                    i11 = i10;
                                                                    tVar5 = B0.q.f340x;
                                                                    zA4 = l.a(tVar, tVar5);
                                                                    i16 = nVar.f298g;
                                                                    if (zA4) {
                                                                        obj7 = linkedHashMap2.get(tVar4);
                                                                        if (obj7 == null) {
                                                                            obj7 = null;
                                                                        }
                                                                        c0048g2 = (C0048g) obj7;
                                                                        if (c0048g2 != null && (str3 = c0048g2.f655a) != null) {
                                                                            str2 = str3;
                                                                        }
                                                                        D0.I i29 = (D0.I) iVar.a(tVar5);
                                                                        int iW4 = w(i22);
                                                                        long j10 = i29.f627a;
                                                                        g5 = g5;
                                                                        c4 = '\b';
                                                                        y(h(iW4, Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) (j10 & 4294967295L)), Integer.valueOf(str2.length()), I(str2)));
                                                                        C(i16);
                                                                        i11 = i11;
                                                                    } else {
                                                                        g5 = g5;
                                                                        c4 = '\b';
                                                                        if (l.a(tVar, tVar7)) {
                                                                            zA5 = true;
                                                                        } else {
                                                                            zA5 = l.a(tVar, B0.q.f332p);
                                                                        }
                                                                        if (zA5) {
                                                                            s(d4);
                                                                            size = arrayList3.size();
                                                                            i17 = 0;
                                                                            while (true) {
                                                                                if (i17 < size) {
                                                                                    f5 = null;
                                                                                    break;
                                                                                } else {
                                                                                    if (((F0) arrayList3.get(i17)).f11741d == i22) {
                                                                                        f5 = (F0) arrayList3.get(i17);
                                                                                        break;
                                                                                    }
                                                                                    i17++;
                                                                                }
                                                                            }
                                                                            l.b(f5);
                                                                            obj8 = linkedHashMap2.get(tVar7);
                                                                            if (obj8 == null) {
                                                                                obj8 = null;
                                                                            }
                                                                            f5.f11745h = (g) obj8;
                                                                            obj9 = linkedHashMap2.get(B0.q.f332p);
                                                                            if (obj9 == null) {
                                                                                obj9 = null;
                                                                            }
                                                                            f5.f11746i = (g) obj9;
                                                                            if (f5.f11742e.contains(f5)) {
                                                                                this.f11714d.getSnapshotObserver().a(f5, this.f11713M, new c0(f5, this, 11));
                                                                            }
                                                                        } else if (l.a(tVar, B0.q.f327k)) {
                                                                            value = entry.getValue();
                                                                            l.c("null cannot be cast to non-null type kotlin.Boolean", value);
                                                                            if (((Boolean) value).booleanValue()) {
                                                                                y(g(w(i16), 8));
                                                                            }
                                                                            A(this, w(i16), 2048, 0, 8);
                                                                        } else {
                                                                            tVar6 = h.f279v;
                                                                            if (l.a(tVar, tVar6)) {
                                                                                list2 = (List) iVar.a(tVar6);
                                                                                obj11 = linkedHashMap.get(tVar6);
                                                                                if (obj11 == null) {
                                                                                    obj11 = null;
                                                                                }
                                                                                list3 = (List) obj11;
                                                                                if (list3 != null) {
                                                                                    linkedHashSet = new LinkedHashSet();
                                                                                    if (list2.size() <= 0) {
                                                                                        list2.get(0).getClass();
                                                                                        throw new ClassCastException();
                                                                                    }
                                                                                    linkedHashSet2 = new LinkedHashSet();
                                                                                    if (list3.size() <= 0) {
                                                                                        list3.get(0).getClass();
                                                                                        throw new ClassCastException();
                                                                                    }
                                                                                    if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                        z7 = true;
                                                                                    } else {
                                                                                        z7 = false;
                                                                                    }
                                                                                } else if (!list2.isEmpty()) {
                                                                                    i20 = i11;
                                                                                    nVar = nVar;
                                                                                    i22 = i22;
                                                                                    g4 = g5;
                                                                                    i21 = i9;
                                                                                    arrayList4 = arrayList4;
                                                                                    iArr3 = iArr3;
                                                                                    jArr3 = jArr3;
                                                                                    length3 = length3;
                                                                                    z7 = true;
                                                                                }
                                                                            } else {
                                                                                if (entry.getValue() instanceof B0.a) {
                                                                                    Object value8 = entry.getValue();
                                                                                    l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", value8);
                                                                                    aVar = (B0.a) value8;
                                                                                    obj10 = linkedHashMap.get((B0.t) entry.getKey());
                                                                                    if (obj10 == null) {
                                                                                        obj10 = null;
                                                                                    }
                                                                                    if (aVar != obj10) {
                                                                                        if (obj10 instanceof B0.a) {
                                                                                            aVar2 = (B0.a) obj10;
                                                                                            if (l.a(aVar.f244a, aVar2.f244a)) {
                                                                                                p064q2.e eVar3 = aVar2.f245b;
                                                                                                p064q2.e eVar4 = aVar.f245b;
                                                                                                z6 = (eVar4 == null || eVar3 == null) && (eVar4 == null || eVar3 != null);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (!z6) {
                                                                                        z7 = false;
                                                                                    }
                                                                                }
                                                                                z7 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        i20 = i11;
                                                        nVar = nVar;
                                                        i22 = i22;
                                                        g4 = g5;
                                                        i21 = i9;
                                                        arrayList4 = arrayList4;
                                                        iArr3 = iArr3;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                    }
                                                    i11 = i10;
                                                    i20 = i11;
                                                    nVar = nVar;
                                                    i22 = i22;
                                                    g4 = g5;
                                                    i21 = i9;
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                }
                                            }
                                            i11 = i20;
                                            i20 = i11;
                                            nVar = nVar;
                                            i22 = i22;
                                            g4 = g5;
                                            i21 = i9;
                                            arrayList4 = arrayList4;
                                            iArr3 = iArr3;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                        }
                                        c4 = '\b';
                                        i11 = i20;
                                        i20 = i11;
                                        nVar = nVar;
                                        i22 = i22;
                                        g4 = g5;
                                        i21 = i9;
                                        arrayList4 = arrayList4;
                                        iArr3 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    }
                                }
                                int size2 = arrayList4.size();
                                int i30 = 0;
                                while (true) {
                                    if (i30 >= size2) {
                                        f4 = null;
                                        break;
                                    }
                                    int i31 = size2;
                                    if (((F0) arrayList4.get(i30)).f11741d == i22) {
                                        f4 = (F0) arrayList4.get(i30);
                                        break;
                                    } else {
                                        i30++;
                                        size2 = i31;
                                    }
                                }
                                if (f4 != null) {
                                    z3 = false;
                                } else {
                                    f4 = new F0(i22, arrayList3);
                                    z3 = true;
                                }
                                arrayList3.add(f4);
                                linkedHashMap = iVar2.f284d;
                                if (z3) {
                                    value2 = entry.getValue();
                                    obj12 = linkedHashMap.get((B0.t) entry.getKey());
                                    if (obj12 == null) {
                                        obj12 = null;
                                    }
                                    if (l.a(value2, obj12)) {
                                        tVar = (B0.t) entry.getKey();
                                        tVar2 = B0.q.f320d;
                                        if (l.a(tVar, tVar2)) {
                                            Object value9 = entry.getValue();
                                            l.c("null cannot be cast to non-null type kotlin.String", value9);
                                            str = (String) value9;
                                            if (linkedHashMap.containsKey(tVar2)) {
                                                B(i22, 8, str);
                                                c4 = '\b';
                                            }
                                        } else {
                                            if (l.a(tVar, B0.q.f318b)) {
                                                zA = true;
                                            } else {
                                                zA = l.a(tVar, B0.q.f313A);
                                            }
                                            if (zA) {
                                                A(this, w(i22), 2048, 64, 8);
                                                A(this, w(i22), 2048, 0, 8);
                                                c4 = '\b';
                                            } else {
                                                i10 = i20;
                                                if (l.a(tVar, B0.q.f319c)) {
                                                    A(this, w(i22), 2048, 64, 8);
                                                    A(this, w(i22), 2048, 0, 8);
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    c4 = '\b';
                                                } else {
                                                    tVar3 = B0.q.f342z;
                                                    zA2 = l.a(tVar, tVar3);
                                                    d4 = nVar.f294c;
                                                    arrayList4 = arrayList4;
                                                    linkedHashMap2 = iVar.f284d;
                                                    iArr3 = iArr3;
                                                    if (zA2) {
                                                        obj = linkedHashMap2.get(B0.q.f334r);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        fVar = (f) obj;
                                                        if (fVar == null) {
                                                            zA3 = false;
                                                        } else {
                                                            zA3 = f.a(fVar.f253a, 4);
                                                        }
                                                        if (zA3) {
                                                            obj2 = linkedHashMap2.get(tVar3);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (l.a(obj2, Boolean.TRUE)) {
                                                                accessibilityEventG = g(w(i22), 4);
                                                                n nVar5 = new n(nVar.f292a, true, d4, iVar);
                                                                obj3 = nVar5.i().f284d.get(B0.q.f317a);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                List list6 = (List) obj3;
                                                                if (list6 != null) {
                                                                }
                                                                obj4 = nVar5.i().f284d.get(B0.q.f336t);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                list = (List) obj4;
                                                                if (list != null) {
                                                                    strJ2 = p046m0.d.J(list, ",", null, 62);
                                                                } else {
                                                                    strJ2 = null;
                                                                }
                                                                if (strJ != null) {
                                                                    accessibilityEventG.setContentDescription(strJ);
                                                                }
                                                                if (strJ2 != null) {
                                                                    accessibilityEventG.getText().add(strJ2);
                                                                }
                                                                y(accessibilityEventG);
                                                                nVar = nVar;
                                                                i22 = i22;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                g5 = g5;
                                                                i9 = i9;
                                                                i11 = i10;
                                                                c4 = '\b';
                                                            } else {
                                                                c5 = '\b';
                                                                A(this, w(i22), 2048, 0, 8);
                                                            }
                                                        } else {
                                                            c5 = '\b';
                                                            A(this, w(i22), 2048, 64, 8);
                                                            A(this, w(i22), 2048, 0, 8);
                                                        }
                                                        nVar = nVar;
                                                        i22 = i22;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                        g5 = g5;
                                                        i9 = i9;
                                                        i11 = i10;
                                                        c4 = c5;
                                                    } else {
                                                        c6 = '\b';
                                                        if (l.a(tVar, B0.q.f317a)) {
                                                            int iW5 = w(i22);
                                                            Object value10 = entry.getValue();
                                                            l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", value10);
                                                            z(iW5, 2048, 4, (List) value10);
                                                            c4 = '\b';
                                                        } else {
                                                            tVar4 = B0.q.f339w;
                                                            str2 = "";
                                                            if (l.a(tVar, tVar4)) {
                                                                if (linkedHashMap2.containsKey(h.f266i)) {
                                                                    obj5 = linkedHashMap.get(tVar4);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    c0048g = (C0048g) obj5;
                                                                    if (c0048g == null) {
                                                                        c0048g = "";
                                                                    }
                                                                    obj6 = linkedHashMap2.get(tVar4);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    charSequence = (C0048g) obj6;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    charSequenceI = I(charSequence);
                                                                    length = c0048g.length();
                                                                    length2 = charSequence.length();
                                                                    if (length > length2) {
                                                                        i12 = length2;
                                                                    } else {
                                                                        i12 = length;
                                                                    }
                                                                    i13 = 0;
                                                                    while (true) {
                                                                        jArr3 = jArr3;
                                                                        if (i13 < i12) {
                                                                            length3 = length3;
                                                                            break;
                                                                        }
                                                                        length3 = length3;
                                                                        if (c0048g.charAt(i13) != charSequence.charAt(i13)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i13++;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                        }
                                                                    }
                                                                    i14 = 0;
                                                                    while (i14 < i12 - i13) {
                                                                        i15 = i12;
                                                                        if (c0048g.charAt((length - 1) - i14) != charSequence.charAt((length2 - 1) - i14)) {
                                                                            break;
                                                                            break;
                                                                        } else {
                                                                            i14++;
                                                                            i12 = i15;
                                                                        }
                                                                    }
                                                                    int i210 = (length - i14) - i13;
                                                                    int i211 = (length2 - i14) - i13;
                                                                    B0.t tVar10 = B0.q.f314B;
                                                                    boolean zContainsKey6 = linkedHashMap.containsKey(tVar10);
                                                                    boolean zContainsKey7 = linkedHashMap2.containsKey(tVar10);
                                                                    zContainsKey = linkedHashMap.containsKey(B0.q.f339w);
                                                                    if (zContainsKey) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                    if (zContainsKey) {
                                                                        z5 = false;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                    if (z4) {
                                                                        accessibilityEventH = h(w(i22), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                    } else {
                                                                        accessibilityEventH = h(w(i22), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                    }
                                                                    accessibilityEventH.setClassName("android.widget.EditText");
                                                                    y(accessibilityEventH);
                                                                    if (z4) {
                                                                        long j11 = ((D0.I) iVar.a(B0.q.f340x)).f627a;
                                                                        accessibilityEventH.setFromIndex((int) (j11 >> 32));
                                                                        accessibilityEventH.setToIndex((int) (j11 & 4294967295L));
                                                                        y(accessibilityEventH);
                                                                    } else {
                                                                        long j12 = ((D0.I) iVar.a(B0.q.f340x)).f627a;
                                                                        accessibilityEventH.setFromIndex((int) (j12 >> 32));
                                                                        accessibilityEventH.setToIndex((int) (j12 & 4294967295L));
                                                                        y(accessibilityEventH);
                                                                    }
                                                                } else {
                                                                    i22 = i22;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                    c6 = '\b';
                                                                    g5 = g5;
                                                                    i9 = i9;
                                                                    i10 = i10;
                                                                    A(this, w(i22), 2048, 2, 8);
                                                                }
                                                                i11 = i10;
                                                                g5 = g5;
                                                                c4 = c6;
                                                            } else {
                                                                nVar = nVar;
                                                                i22 = i22;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                i9 = i9;
                                                                i11 = i10;
                                                                tVar5 = B0.q.f340x;
                                                                zA4 = l.a(tVar, tVar5);
                                                                i16 = nVar.f298g;
                                                                if (zA4) {
                                                                    obj7 = linkedHashMap2.get(tVar4);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    c0048g2 = (C0048g) obj7;
                                                                    if (c0048g2 != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    D0.I i212 = (D0.I) iVar.a(tVar5);
                                                                    int iW6 = w(i22);
                                                                    long j13 = i212.f627a;
                                                                    g5 = g5;
                                                                    c4 = '\b';
                                                                    y(h(iW6, Integer.valueOf((int) (j13 >> 32)), Integer.valueOf((int) (j13 & 4294967295L)), Integer.valueOf(str2.length()), I(str2)));
                                                                    C(i16);
                                                                    i11 = i11;
                                                                } else {
                                                                    g5 = g5;
                                                                    c4 = '\b';
                                                                    if (l.a(tVar, tVar7)) {
                                                                        zA5 = true;
                                                                    } else {
                                                                        zA5 = l.a(tVar, B0.q.f332p);
                                                                    }
                                                                    if (zA5) {
                                                                        s(d4);
                                                                        size = arrayList3.size();
                                                                        i17 = 0;
                                                                        while (true) {
                                                                            if (i17 < size) {
                                                                                f5 = null;
                                                                                break;
                                                                            } else {
                                                                                if (((F0) arrayList3.get(i17)).f11741d == i22) {
                                                                                    f5 = (F0) arrayList3.get(i17);
                                                                                    break;
                                                                                }
                                                                                i17++;
                                                                            }
                                                                        }
                                                                        l.b(f5);
                                                                        obj8 = linkedHashMap2.get(tVar7);
                                                                        if (obj8 == null) {
                                                                            obj8 = null;
                                                                        }
                                                                        f5.f11745h = (g) obj8;
                                                                        obj9 = linkedHashMap2.get(B0.q.f332p);
                                                                        if (obj9 == null) {
                                                                            obj9 = null;
                                                                        }
                                                                        f5.f11746i = (g) obj9;
                                                                        if (f5.f11742e.contains(f5)) {
                                                                            this.f11714d.getSnapshotObserver().a(f5, this.f11713M, new c0(f5, this, 11));
                                                                        }
                                                                    } else if (l.a(tVar, B0.q.f327k)) {
                                                                        value = entry.getValue();
                                                                        l.c("null cannot be cast to non-null type kotlin.Boolean", value);
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            y(g(w(i16), 8));
                                                                        }
                                                                        A(this, w(i16), 2048, 0, 8);
                                                                    } else {
                                                                        tVar6 = h.f279v;
                                                                        if (l.a(tVar, tVar6)) {
                                                                            list2 = (List) iVar.a(tVar6);
                                                                            obj11 = linkedHashMap.get(tVar6);
                                                                            if (obj11 == null) {
                                                                                obj11 = null;
                                                                            }
                                                                            list3 = (List) obj11;
                                                                            if (list3 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                if (list2.size() <= 0) {
                                                                                    list2.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                if (list3.size() <= 0) {
                                                                                    list3.get(0).getClass();
                                                                                    throw new ClassCastException();
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z7 = true;
                                                                            } else if (!list2.isEmpty()) {
                                                                                i20 = i11;
                                                                                nVar = nVar;
                                                                                i22 = i22;
                                                                                g4 = g5;
                                                                                i21 = i9;
                                                                                arrayList4 = arrayList4;
                                                                                iArr3 = iArr3;
                                                                                jArr3 = jArr3;
                                                                                length3 = length3;
                                                                                z7 = true;
                                                                            }
                                                                        } else {
                                                                            if (entry.getValue() instanceof B0.a) {
                                                                                Object value11 = entry.getValue();
                                                                                l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", value11);
                                                                                aVar = (B0.a) value11;
                                                                                obj10 = linkedHashMap.get((B0.t) entry.getKey());
                                                                                if (obj10 == null) {
                                                                                    obj10 = null;
                                                                                }
                                                                                if (aVar != obj10) {
                                                                                    if (obj10 instanceof B0.a) {
                                                                                        aVar2 = (B0.a) obj10;
                                                                                        if (l.a(aVar.f244a, aVar2.f244a)) {
                                                                                            p064q2.e eVar5 = aVar2.f245b;
                                                                                            p064q2.e eVar6 = aVar.f245b;
                                                                                            if (eVar6 == null) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z6) {
                                                                                    z7 = false;
                                                                                }
                                                                            }
                                                                            z7 = true;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    i20 = i11;
                                                    nVar = nVar;
                                                    i22 = i22;
                                                    g4 = g5;
                                                    i21 = i9;
                                                    arrayList4 = arrayList4;
                                                    iArr3 = iArr3;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                }
                                                i11 = i10;
                                                i20 = i11;
                                                nVar = nVar;
                                                i22 = i22;
                                                g4 = g5;
                                                i21 = i9;
                                                arrayList4 = arrayList4;
                                                iArr3 = iArr3;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                            }
                                        }
                                        i11 = i20;
                                        i20 = i11;
                                        nVar = nVar;
                                        i22 = i22;
                                        g4 = g5;
                                        i21 = i9;
                                        arrayList4 = arrayList4;
                                        iArr3 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    }
                                    c4 = '\b';
                                    i11 = i20;
                                    i20 = i11;
                                    nVar = nVar;
                                    i22 = i22;
                                    g4 = g5;
                                    i21 = i9;
                                    arrayList4 = arrayList4;
                                    iArr3 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                } else {
                                    tVar = (B0.t) entry.getKey();
                                    tVar2 = B0.q.f320d;
                                    if (l.a(tVar, tVar2)) {
                                        Object value12 = entry.getValue();
                                        l.c("null cannot be cast to non-null type kotlin.String", value12);
                                        str = (String) value12;
                                        if (linkedHashMap.containsKey(tVar2)) {
                                            B(i22, 8, str);
                                            c4 = '\b';
                                        } else {
                                            c4 = '\b';
                                        }
                                    } else {
                                        if (l.a(tVar, B0.q.f318b)) {
                                            zA = true;
                                        } else {
                                            zA = l.a(tVar, B0.q.f313A);
                                        }
                                        if (zA) {
                                            A(this, w(i22), 2048, 64, 8);
                                            A(this, w(i22), 2048, 0, 8);
                                            c4 = '\b';
                                        } else {
                                            i10 = i20;
                                            if (l.a(tVar, B0.q.f319c)) {
                                                A(this, w(i22), 2048, 64, 8);
                                                A(this, w(i22), 2048, 0, 8);
                                                arrayList4 = arrayList4;
                                                iArr3 = iArr3;
                                                c4 = '\b';
                                            } else {
                                                tVar3 = B0.q.f342z;
                                                zA2 = l.a(tVar, tVar3);
                                                d4 = nVar.f294c;
                                                arrayList4 = arrayList4;
                                                linkedHashMap2 = iVar.f284d;
                                                iArr3 = iArr3;
                                                if (zA2) {
                                                    obj = linkedHashMap2.get(B0.q.f334r);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    fVar = (f) obj;
                                                    if (fVar == null) {
                                                        zA3 = false;
                                                    } else {
                                                        zA3 = f.a(fVar.f253a, 4);
                                                    }
                                                    if (zA3) {
                                                        obj2 = linkedHashMap2.get(tVar3);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (l.a(obj2, Boolean.TRUE)) {
                                                            accessibilityEventG = g(w(i22), 4);
                                                            n nVar6 = new n(nVar.f292a, true, d4, iVar);
                                                            obj3 = nVar6.i().f284d.get(B0.q.f317a);
                                                            if (obj3 == null) {
                                                                obj3 = null;
                                                            }
                                                            List list7 = (List) obj3;
                                                            if (list7 != null) {
                                                            }
                                                            obj4 = nVar6.i().f284d.get(B0.q.f336t);
                                                            if (obj4 == null) {
                                                                obj4 = null;
                                                            }
                                                            list = (List) obj4;
                                                            if (list != null) {
                                                                strJ2 = p046m0.d.J(list, ",", null, 62);
                                                            } else {
                                                                strJ2 = null;
                                                            }
                                                            if (strJ != null) {
                                                                accessibilityEventG.setContentDescription(strJ);
                                                            }
                                                            if (strJ2 != null) {
                                                                accessibilityEventG.getText().add(strJ2);
                                                            }
                                                            y(accessibilityEventG);
                                                            nVar = nVar;
                                                            i22 = i22;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            g5 = g5;
                                                            i9 = i9;
                                                            i11 = i10;
                                                            c4 = '\b';
                                                        } else {
                                                            c5 = '\b';
                                                            A(this, w(i22), 2048, 0, 8);
                                                        }
                                                    } else {
                                                        c5 = '\b';
                                                        A(this, w(i22), 2048, 64, 8);
                                                        A(this, w(i22), 2048, 0, 8);
                                                    }
                                                    nVar = nVar;
                                                    i22 = i22;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                    g5 = g5;
                                                    i9 = i9;
                                                    i11 = i10;
                                                    c4 = c5;
                                                } else {
                                                    c6 = '\b';
                                                    if (l.a(tVar, B0.q.f317a)) {
                                                        int iW7 = w(i22);
                                                        Object value13 = entry.getValue();
                                                        l.c("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", value13);
                                                        z(iW7, 2048, 4, (List) value13);
                                                        c4 = '\b';
                                                    } else {
                                                        tVar4 = B0.q.f339w;
                                                        str2 = "";
                                                        if (l.a(tVar, tVar4)) {
                                                            if (linkedHashMap2.containsKey(h.f266i)) {
                                                                obj5 = linkedHashMap.get(tVar4);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                c0048g = (C0048g) obj5;
                                                                if (c0048g == null) {
                                                                    c0048g = "";
                                                                }
                                                                obj6 = linkedHashMap2.get(tVar4);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                charSequence = (C0048g) obj6;
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceI = I(charSequence);
                                                                length = c0048g.length();
                                                                length2 = charSequence.length();
                                                                if (length > length2) {
                                                                    i12 = length2;
                                                                } else {
                                                                    i12 = length;
                                                                }
                                                                i13 = 0;
                                                                while (true) {
                                                                    jArr3 = jArr3;
                                                                    if (i13 < i12) {
                                                                        length3 = length3;
                                                                        break;
                                                                    }
                                                                    length3 = length3;
                                                                    if (c0048g.charAt(i13) != charSequence.charAt(i13)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i13++;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                    }
                                                                }
                                                                i14 = 0;
                                                                while (i14 < i12 - i13) {
                                                                    i15 = i12;
                                                                    if (c0048g.charAt((length - 1) - i14) != charSequence.charAt((length2 - 1) - i14)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i14++;
                                                                        i12 = i15;
                                                                    }
                                                                }
                                                                int i213 = (length - i14) - i13;
                                                                int i214 = (length2 - i14) - i13;
                                                                B0.t tVar11 = B0.q.f314B;
                                                                boolean zContainsKey8 = linkedHashMap.containsKey(tVar11);
                                                                boolean zContainsKey9 = linkedHashMap2.containsKey(tVar11);
                                                                zContainsKey = linkedHashMap.containsKey(B0.q.f339w);
                                                                if (zContainsKey) {
                                                                    z4 = false;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (zContainsKey) {
                                                                    z5 = false;
                                                                } else {
                                                                    z5 = false;
                                                                }
                                                                if (z4) {
                                                                    accessibilityEventH = h(w(i22), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                } else {
                                                                    accessibilityEventH = h(w(i22), 0, 0, Integer.valueOf(length2), charSequenceI);
                                                                }
                                                                accessibilityEventH.setClassName("android.widget.EditText");
                                                                y(accessibilityEventH);
                                                                if (z4) {
                                                                    long j14 = ((D0.I) iVar.a(B0.q.f340x)).f627a;
                                                                    accessibilityEventH.setFromIndex((int) (j14 >> 32));
                                                                    accessibilityEventH.setToIndex((int) (j14 & 4294967295L));
                                                                    y(accessibilityEventH);
                                                                } else {
                                                                    long j15 = ((D0.I) iVar.a(B0.q.f340x)).f627a;
                                                                    accessibilityEventH.setFromIndex((int) (j15 >> 32));
                                                                    accessibilityEventH.setToIndex((int) (j15 & 4294967295L));
                                                                    y(accessibilityEventH);
                                                                }
                                                            } else {
                                                                i22 = i22;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                c6 = '\b';
                                                                g5 = g5;
                                                                i9 = i9;
                                                                i10 = i10;
                                                                A(this, w(i22), 2048, 2, 8);
                                                            }
                                                            i11 = i10;
                                                            g5 = g5;
                                                            c4 = c6;
                                                        } else {
                                                            nVar = nVar;
                                                            i22 = i22;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i9 = i9;
                                                            i11 = i10;
                                                            tVar5 = B0.q.f340x;
                                                            zA4 = l.a(tVar, tVar5);
                                                            i16 = nVar.f298g;
                                                            if (zA4) {
                                                                obj7 = linkedHashMap2.get(tVar4);
                                                                if (obj7 == null) {
                                                                    obj7 = null;
                                                                }
                                                                c0048g2 = (C0048g) obj7;
                                                                if (c0048g2 != null) {
                                                                    str2 = str3;
                                                                }
                                                                D0.I i215 = (D0.I) iVar.a(tVar5);
                                                                int iW8 = w(i22);
                                                                long j16 = i215.f627a;
                                                                g5 = g5;
                                                                c4 = '\b';
                                                                y(h(iW8, Integer.valueOf((int) (j16 >> 32)), Integer.valueOf((int) (j16 & 4294967295L)), Integer.valueOf(str2.length()), I(str2)));
                                                                C(i16);
                                                                i11 = i11;
                                                            } else {
                                                                g5 = g5;
                                                                c4 = '\b';
                                                                if (l.a(tVar, tVar7)) {
                                                                    zA5 = true;
                                                                } else {
                                                                    zA5 = l.a(tVar, B0.q.f332p);
                                                                }
                                                                if (zA5) {
                                                                    s(d4);
                                                                    size = arrayList3.size();
                                                                    i17 = 0;
                                                                    while (true) {
                                                                        if (i17 < size) {
                                                                            f5 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((F0) arrayList3.get(i17)).f11741d == i22) {
                                                                                f5 = (F0) arrayList3.get(i17);
                                                                                break;
                                                                            }
                                                                            i17++;
                                                                        }
                                                                    }
                                                                    l.b(f5);
                                                                    obj8 = linkedHashMap2.get(tVar7);
                                                                    if (obj8 == null) {
                                                                        obj8 = null;
                                                                    }
                                                                    f5.f11745h = (g) obj8;
                                                                    obj9 = linkedHashMap2.get(B0.q.f332p);
                                                                    if (obj9 == null) {
                                                                        obj9 = null;
                                                                    }
                                                                    f5.f11746i = (g) obj9;
                                                                    if (f5.f11742e.contains(f5)) {
                                                                        this.f11714d.getSnapshotObserver().a(f5, this.f11713M, new c0(f5, this, 11));
                                                                    }
                                                                } else if (l.a(tVar, B0.q.f327k)) {
                                                                    value = entry.getValue();
                                                                    l.c("null cannot be cast to non-null type kotlin.Boolean", value);
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        y(g(w(i16), 8));
                                                                    }
                                                                    A(this, w(i16), 2048, 0, 8);
                                                                } else {
                                                                    tVar6 = h.f279v;
                                                                    if (l.a(tVar, tVar6)) {
                                                                        list2 = (List) iVar.a(tVar6);
                                                                        obj11 = linkedHashMap.get(tVar6);
                                                                        if (obj11 == null) {
                                                                            obj11 = null;
                                                                        }
                                                                        list3 = (List) obj11;
                                                                        if (list3 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list2.size() <= 0) {
                                                                                list2.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list3.size() <= 0) {
                                                                                list3.get(0).getClass();
                                                                                throw new ClassCastException();
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z7 = true;
                                                                        } else if (!list2.isEmpty()) {
                                                                            i20 = i11;
                                                                            nVar = nVar;
                                                                            i22 = i22;
                                                                            g4 = g5;
                                                                            i21 = i9;
                                                                            arrayList4 = arrayList4;
                                                                            iArr3 = iArr3;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                            z7 = true;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof B0.a) {
                                                                            Object value14 = entry.getValue();
                                                                            l.c("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", value14);
                                                                            aVar = (B0.a) value14;
                                                                            obj10 = linkedHashMap.get((B0.t) entry.getKey());
                                                                            if (obj10 == null) {
                                                                                obj10 = null;
                                                                            }
                                                                            if (aVar != obj10) {
                                                                                if (obj10 instanceof B0.a) {
                                                                                    aVar2 = (B0.a) obj10;
                                                                                    if (l.a(aVar.f244a, aVar2.f244a)) {
                                                                                        p064q2.e eVar7 = aVar2.f245b;
                                                                                        p064q2.e eVar8 = aVar.f245b;
                                                                                        if (eVar8 == null) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (!z6) {
                                                                                z7 = false;
                                                                            }
                                                                        }
                                                                        z7 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i20 = i11;
                                                nVar = nVar;
                                                i22 = i22;
                                                g4 = g5;
                                                i21 = i9;
                                                arrayList4 = arrayList4;
                                                iArr3 = iArr3;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                            }
                                            i11 = i10;
                                            i20 = i11;
                                            nVar = nVar;
                                            i22 = i22;
                                            g4 = g5;
                                            i21 = i9;
                                            arrayList4 = arrayList4;
                                            iArr3 = iArr3;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                        }
                                    }
                                    i11 = i20;
                                    i20 = i11;
                                    nVar = nVar;
                                    i22 = i22;
                                    g4 = g5;
                                    i21 = i9;
                                    arrayList4 = arrayList4;
                                    iArr3 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                            }
                        }
                    } else {
                        i5 = i21;
                        i6 = i20;
                        arrayList2 = arrayList4;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i7 = length3;
                        i8 = i19;
                    }
                    j5 >>= i8;
                    i21 = i5 + 1;
                    sVar2 = sVar;
                    i20 = i6;
                    i19 = i8;
                    arrayList4 = arrayList2;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    length3 = i7;
                }
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                int i32 = length3;
                if (i20 != i19) {
                    return;
                } else {
                    i4 = i32;
                }
            } else {
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                i4 = length3;
            }
            if (i18 == i4) {
                return;
            }
            i18++;
            sVar2 = sVar;
            length3 = i4;
            arrayList4 = arrayList;
            iArr3 = iArr;
            jArr3 = jArr;
        }
    }

    public final void E(p077u0.D d4, t tVar) {
        i iVarO;
        if (d4.D() && !this.f11714d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(d4)) {
            p077u0.D d5 = null;
            if (!d4.f11148y.f(8)) {
                d4 = d4.s();
                while (true) {
                    if (d4 == null) {
                        d4 = null;
                        break;
                    } else if (d4.f11148y.f(8)) {
                        break;
                    } else {
                        d4 = d4.s();
                    }
                }
            }
            if (d4 == null || (iVarO = d4.o()) == null) {
                return;
            }
            if (!iVarO.f285e) {
                for (p077u0.D dS = d4.s(); dS != null; dS = dS.s()) {
                    i iVarO2 = dS.o();
                    if (iVarO2 != null && iVarO2.f285e) {
                        d5 = dS;
                        break;
                    }
                }
                if (d5 != null) {
                    d4 = d5;
                }
            }
            int i4 = d4.f11128e;
            if (tVar.a(i4)) {
                A(this, w(i4), 2048, 1, 8);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r0v18, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r0v8, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r2v1, types: [D2.a, E2.m] */
    public final void F(p077u0.D d4) {
        if (d4.D() && !this.f11714d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(d4)) {
            int i4 = d4.f11128e;
            g gVar = (g) this.f11727q.f(i4);
            g gVar2 = (g) this.f11728r.f(i4);
            if (gVar == null && gVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventG = g(i4, 4096);
            if (gVar != null) {
                accessibilityEventG.setScrollX((int) ((Number) gVar.f254a.a()).floatValue());
                accessibilityEventG.setMaxScrollX((int) ((Number) gVar.f255b.a()).floatValue());
            }
            if (gVar2 != null) {
                accessibilityEventG.setScrollY((int) ((Number) gVar2.f254a.a()).floatValue());
                accessibilityEventG.setMaxScrollY((int) ((Number) gVar2.f255b.a()).floatValue());
            }
            y(accessibilityEventG);
        }
    }

    public final boolean G(n nVar, int i4, int i5, boolean z3) {
        String strP;
        i iVar = nVar.f295d;
        B0.t tVar = h.f265h;
        if (iVar.f284d.containsKey(tVar) && K.f(nVar)) {
            D2.f fVar = (D2.f) ((B0.a) nVar.f295d.a(tVar)).f245b;
            if (fVar != null) {
                return ((Boolean) fVar.b(Integer.valueOf(i4), Integer.valueOf(i5), Boolean.valueOf(z3))).booleanValue();
            }
            return false;
        }
        if ((i4 == i5 && i5 == this.f11731u) || (strP = p(nVar)) == null) {
            return false;
        }
        if (i4 < 0 || i4 != i5 || i5 > strP.length()) {
            i4 = -1;
        }
        this.f11731u = i4;
        boolean z4 = strP.length() > 0;
        int i6 = nVar.f298g;
        y(h(w(i6), z4 ? Integer.valueOf(this.f11731u) : null, z4 ? Integer.valueOf(this.f11731u) : null, z4 ? Integer.valueOf(strP.length()) : null, strP));
        C(i6);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[EDGE_INSN: B:28:0x00b8->B:29:0x00cc BREAK  A[LOOP:2: B:17:0x0051->B:27:0x00b6]] */
    public final ArrayList H(boolean z3, ArrayList arrayList) {
        s sVar = p041l.k.f8754a;
        s sVar2 = new s();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            i((n) arrayList.get(i4), arrayList2, sVar2);
        }
        ArrayList arrayList3 = new ArrayList();
        int iT = m.t(arrayList2);
        if (iT >= 0) {
            int i5 = 0;
            while (true) {
                n nVar = (n) arrayList2.get(i5);
                if (i5 == 0) {
                    arrayList3.add(new p064q2.i(nVar.f(), m.v(nVar)));
                    break;
                }
                p005b0.d dVarF = nVar.f();
                p005b0.d dVarF2 = nVar.f();
                float f4 = dVarF.f7063b;
                float f5 = dVarF2.f7065d;
                boolean z4 = f4 >= f5;
                int iT2 = m.t(arrayList3);
                if (iT2 < 0) {
                    arrayList3.add(new p064q2.i(nVar.f(), m.v(nVar)));
                    break;
                }
                int i6 = 0;
                while (true) {
                    p005b0.d dVar = (p005b0.d) ((p064q2.i) arrayList3.get(i6)).f10128d;
                    float f6 = dVar.f7063b;
                    float f7 = dVar.f7065d;
                    boolean z5 = f6 >= f7;
                    if (!z4 && !z5 && Math.max(f4, f6) < Math.min(f5, f7)) {
                        arrayList3.set(i6, new p064q2.i(new p005b0.d(Math.max(dVar.f7062a, 0.0f), Math.max(dVar.f7063b, f4), Math.min(dVar.f7064c, Float.POSITIVE_INFINITY), Math.min(f7, f5)), ((p064q2.i) arrayList3.get(i6)).f10129e));
                        ((List) ((p064q2.i) arrayList3.get(i6)).f10129e).add(nVar);
                        break;
                    }
                    if (i6 == iT2) {
                        arrayList3.add(new p064q2.i(nVar.f(), m.v(nVar)));
                        break;
                    }
                    i6++;
                }
                if (i5 == iT) {
                    break;
                }
                i5++;
            }
        }
        p067r2.q.A(arrayList3, C0909z.f12108g);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i7 = 0; i7 < size2; i7++) {
            p064q2.i iVar = (p064q2.i) arrayList3.get(i7);
            p067r2.q.A((List) iVar.f10129e, new C0249i1(new C0249i1(z3 ? C0909z.f12107f : C0909z.f12106e), 4));
            arrayList4.addAll((Collection) iVar.f10129e);
        }
        p067r2.q.A(arrayList4, new o(6));
        int size3 = 0;
        while (size3 <= m.t(arrayList4)) {
            List list = (List) sVar2.f(((n) arrayList4.get(size3)).f298g);
            if (list != null) {
                if (r((n) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:105:0x023c */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0093 A[LOOP:0: B:5:0x001d->B:29:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x009c A[EDGE_INSN: B:91:0x009c->B:30:0x009c BREAK  A[LOOP:0: B:5:0x001d->B:29:0x0093], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [v0.D] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r29v0, types: [v0.D] */
    public final void J() {
        ?? r13;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i4;
        int i5;
        int[] iArr2;
        int iNumberOfTrailingZeros;
        G0 g4;
        t tVar = new t();
        t tVar2 = this.f11704B;
        int[] iArr3 = tVar2.f8785b;
        long[] jArr3 = tVar2.f8784a;
        int length = jArr3.length - 2;
        s sVar = this.f11708H;
        char c4 = 7;
        long j4 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j5 = jArr3[i7];
                if ((((~j5) << c4) & j5 & j4) != j4) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    for (int i9 = 0; i9 < i8; i9++) {
                        if ((j5 & 255) < 128) {
                            int i10 = iArr3[(i7 << 3) + i9];
                            H0 h4 = (H0) l().f(i10);
                            Object obj = null;
                            n nVar = h4 != null ? h4.f11751a : null;
                            if (nVar == null) {
                                tVar.a(i10);
                                g4 = (G0) sVar.f(i10);
                                if (g4 != null) {
                                    Object obj2 = g4.f11748a.f284d.get(B0.q.f320d);
                                    obj = (String) (obj2 != null ? obj2 : null);
                                }
                                B(i10, 32, obj);
                            } else if (!nVar.f295d.f284d.containsKey(B0.q.f320d)) {
                                tVar.a(i10);
                                g4 = (G0) sVar.f(i10);
                                if (g4 != null) {
                                    Object obj3 = g4.f11748a.f284d.get(B0.q.f320d);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                B(i10, 32, obj);
                            }
                        }
                        j5 >>= 8;
                    }
                    if (i8 != 8) {
                        break;
                    }
                    if (i7 != length) {
                        break;
                    }
                    i7++;
                    c4 = 7;
                    j4 = -9187201950435737472L;
                } else if (i7 != length) {
                    break;
                    break;
                } else {
                    i7++;
                    c4 = 7;
                    j4 = -9187201950435737472L;
                }
            }
        }
        int[] iArr4 = tVar.f8785b;
        long[] jArr4 = tVar.f8784a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i11 = 0;
            while (true) {
                long j6 = jArr4[i11];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length2)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j6 & 255) < 128) {
                            int i14 = iArr4[(i11 << 3) + i13];
                            int iHashCode = Integer.hashCode(i14) * (-862048943);
                            int i15 = iHashCode ^ (iHashCode << 16);
                            int i16 = i15 & 127;
                            int i17 = tVar2.f8786c;
                            int i18 = (i15 >>> 7) & i17;
                            int i19 = 0;
                            while (true) {
                                long[] jArr5 = tVar2.f8784a;
                                int i20 = i18 >> 3;
                                jArr2 = jArr4;
                                int i21 = (i18 & 7) << 3;
                                long j7 = (jArr5[i20] >>> i21) | ((jArr5[i20 + 1] << (64 - i21)) & ((-i21) >> 63));
                                iArr2 = iArr4;
                                i4 = length2;
                                long j8 = (((long) i16) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & (-9187201950435737472L);
                                while (j9 != 0) {
                                    iNumberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j9) >> 3)) & i17;
                                    int i22 = i16;
                                    if (tVar2.f8785b[iNumberOfTrailingZeros] == i14) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i16 = i22;
                                }
                                int i23 = i16;
                                if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i19 += 8;
                                i18 = (i18 + i19) & i17;
                                iArr4 = iArr2;
                                length2 = i4;
                                jArr4 = jArr2;
                                i16 = i23;
                            }
                            int i24 = iNumberOfTrailingZeros;
                            if (i24 >= 0) {
                                tVar2.f(i24);
                            }
                            i5 = 8;
                        } else {
                            jArr2 = jArr4;
                            i4 = length2;
                            i5 = i6;
                            iArr2 = iArr4;
                        }
                        j6 >>= i5;
                        i13++;
                        iArr4 = iArr2;
                        length2 = i4;
                        jArr4 = jArr2;
                        i6 = i5;
                    }
                    jArr = jArr4;
                    int i25 = length2;
                    int i26 = i6;
                    iArr = iArr4;
                    if (i12 != i26) {
                        break;
                    } else {
                        length2 = i25;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i11 == length2) {
                    break;
                }
                i11++;
                iArr4 = iArr;
                jArr4 = jArr;
                i6 = 8;
            }
        }
        sVar.a();
        s sVarL = l();
        int[] iArr5 = sVarL.f8779b;
        Object[] objArr = sVarL.f8780c;
        long[] jArr6 = sVarL.f8778a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i27 = 0;
            while (true) {
                long j10 = jArr6[i27];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i28 = 8 - ((~(i27 - length3)) >>> 31);
                    for (int i29 = 0; i29 < i28; i29++) {
                        if ((j10 & 255) < 128) {
                            int i30 = (i27 << 3) + i29;
                            int i31 = iArr5[i30];
                            H0 h5 = (H0) objArr[i30];
                            i iVar = h5.f11751a.f295d;
                            B0.t tVar3 = B0.q.f320d;
                            boolean zContainsKey = iVar.f284d.containsKey(tVar3);
                            n nVar2 = h5.f11751a;
                            if (zContainsKey && tVar2.a(i31)) {
                                B(i31, 16, (String) nVar2.f295d.a(tVar3));
                            }
                            sVar.i(i31, new G0(nVar2, l()));
                        }
                        j10 >>= 8;
                    }
                    r13 = this;
                    r13 = r13;
                    if (i28 != 8) {
                        break;
                    }
                } else {
                    r13 = this;
                }
                if (i27 == length3) {
                    break;
                } else {
                    i27++;
                }
            }
        } else {
            r13 = this;
        }
        r13.f11709I = new G0(r13.f11714d.getSemanticsOwner().a(), l());
    }

    @Override // p013d1.AbstractC0549b
    public final A a(View view) {
        return this.f11723m;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: b0.d */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: b0.d */
    /* JADX DEBUG: Multi-variable search result rejected for r11v7, resolved type: b0.d */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i4, d dVar, String str, Bundle bundle) {
        n nVar;
        RectF rectF;
        H0 h4 = (H0) l().f(i4);
        if (h4 == null || (nVar = h4.f11751a) == null) {
            return;
        }
        String strP = p(nVar);
        boolean zA = l.a(str, this.E);
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f7702a;
        if (zA) {
            q qVar = this.f11705C;
            int iC = qVar.c(i4);
            int i5 = iC >= 0 ? qVar.f8772c[iC] : -1;
            if (i5 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, i5);
                return;
            }
            return;
        }
        if (l.a(str, this.f11706F)) {
            q qVar2 = this.D;
            int iC2 = qVar2.c(i4);
            int i6 = iC2 >= 0 ? qVar2.f8772c[iC2] : -1;
            if (i6 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, i6);
                return;
            }
            return;
        }
        B0.t tVar = h.f258a;
        i iVar = nVar.f295d;
        LinkedHashMap linkedHashMap = iVar.f284d;
        Z z3 = null;
        if (!linkedHashMap.containsKey(tVar) || bundle == null || !l.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            B0.t tVar2 = B0.q.f335s;
            if (!linkedHashMap.containsKey(tVar2) || bundle == null || !l.a(str, "androidx.compose.ui.semantics.testTag")) {
                if (l.a(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, nVar.f298g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(tVar2);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i7 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i8 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i8 > 0 && i7 >= 0) {
            if (i7 < (strP != null ? strP.length() : Log.LOG_LEVEL_OFF)) {
                G gL = K.l(iVar);
                if (gL == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                while (i9 < i8) {
                    int i10 = i7 + i9;
                    if (i10 >= gL.f615a.f605a.f655a.length()) {
                        arrayList.add(z3);
                    } else {
                        p005b0.d dVarB = gL.b(i10);
                        Z zC = nVar.c();
                        long jA0 = 0;
                        if (zC != null) {
                            if (!zC.V0().f3701p) {
                                zC = z3;
                            }
                            if (zC != null) {
                                jA0 = zC.a0(0L);
                            }
                        }
                        p005b0.d dVarH = dVarB.h(jA0);
                        p005b0.d dVarE = nVar.e();
                        p005b0.d dVarD = dVarH.f(dVarE) ? dVarH.d(dVarE) : z3;
                        if (dVarD != 0) {
                            long jP = p000a.a.P(dVarD.f7062a, dVarD.f7063b);
                            C0897t c0897t = this.f11714d;
                            long jS = c0897t.s(jP);
                            long jS2 = c0897t.s(p000a.a.P(dVarD.f7064c, dVarD.f7065d));
                            rectF = new RectF(c.d(jS), c.e(jS), c.d(jS2), c.e(jS2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i9++;
                    z3 = null;
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        android.util.Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final Rect c(H0 h4) {
        Rect rect = h4.f11752b;
        long jP = p000a.a.P(rect.left, rect.top);
        C0897t c0897t = this.f11714d;
        long jS = c0897t.s(jP);
        long jS2 = c0897t.s(p000a.a.P(rect.right, rect.bottom));
        return new Rect((int) Math.floor(c.d(jS)), (int) Math.floor(c.e(jS)), (int) Math.ceil(c.d(jS2)), (int) Math.ceil(c.e(jS2)));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[Catch: all -> 0x0031, LOOP:0: B:35:0x0082->B:36:0x0084, LOOP_END, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007d -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00be -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(w2.c r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof p081v0.A
            if (r0 == 0) goto L13
            r0 = r12
            v0.A r0 = (p081v0.A) r0
            int r1 = r0.f11679i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11679i = r1
            goto L18
        L13:
            v0.A r0 = new v0.A
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f11677g
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f11679i
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L46
            if (r2 == r3) goto L3c
            if (r2 != r4) goto L34
            S2.c r2 = r0.f11676f
            l.t r5 = r0.f11675e
            v0.D r6 = r0.f11674d
            p064q2.a.e(r12)     // Catch: java.lang.Throwable -> L31
            goto Lc1
        L31:
            r12 = move-exception
            goto Ld0
        L34:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L3c:
            S2.c r2 = r0.f11676f
            l.t r5 = r0.f11675e
            v0.D r6 = r0.f11674d
            p064q2.a.e(r12)     // Catch: java.lang.Throwable -> L31
            goto L6c
        L46:
            p064q2.a.e(r12)
            l.t r12 = new l.t     // Catch: java.lang.Throwable -> Lce
            r12.<init>()     // Catch: java.lang.Throwable -> Lce
            S2.e r2 = r11.f11734x     // Catch: java.lang.Throwable -> Lce
            r2.getClass()     // Catch: java.lang.Throwable -> Lce
            S2.c r5 = new S2.c     // Catch: java.lang.Throwable -> Lce
            r5.<init>(r2)     // Catch: java.lang.Throwable -> Lce
            r6 = r11
        L59:
            r0.f11674d = r6     // Catch: java.lang.Throwable -> L31
            r0.f11675e = r12     // Catch: java.lang.Throwable -> L31
            r0.f11676f = r5     // Catch: java.lang.Throwable -> L31
            r0.f11679i = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = r5.b(r0)     // Catch: java.lang.Throwable -> L31
            if (r2 != r1) goto L68
            return r1
        L68:
            r10 = r5
            r5 = r12
            r12 = r2
            r2 = r10
        L6c:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L31
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L31
            if (r12 == 0) goto Lc4
            r2.c()     // Catch: java.lang.Throwable -> L31
            boolean r12 = r6.q()     // Catch: java.lang.Throwable -> L31
            l.f r7 = r6.f11733w
            if (r12 == 0) goto Lc1
            int r12 = r7.f8746f     // Catch: java.lang.Throwable -> L31
            r8 = 0
        L82:
            if (r8 >= r12) goto L93
            java.lang.Object[] r9 = r7.f8745e     // Catch: java.lang.Throwable -> L31
            r9 = r9[r8]     // Catch: java.lang.Throwable -> L31
            u0.D r9 = (p077u0.D) r9     // Catch: java.lang.Throwable -> L31
            r6.E(r9, r5)     // Catch: java.lang.Throwable -> L31
            r6.F(r9)     // Catch: java.lang.Throwable -> L31
            int r8 = r8 + 1
            goto L82
        L93:
            r5.b()     // Catch: java.lang.Throwable -> L31
            boolean r12 = r6.f11710J     // Catch: java.lang.Throwable -> L31
            if (r12 != 0) goto La3
            r6.f11710J = r3     // Catch: java.lang.Throwable -> L31
            android.os.Handler r12 = r6.f11722l     // Catch: java.lang.Throwable -> L31
            F.t r8 = r6.f11711K     // Catch: java.lang.Throwable -> L31
            r12.post(r8)     // Catch: java.lang.Throwable -> L31
        La3:
            r7.clear()     // Catch: java.lang.Throwable -> L31
            l.s r12 = r6.f11727q     // Catch: java.lang.Throwable -> L31
            r12.a()     // Catch: java.lang.Throwable -> L31
            l.s r12 = r6.f11728r     // Catch: java.lang.Throwable -> L31
            r12.a()     // Catch: java.lang.Throwable -> L31
            long r7 = r6.f11718h     // Catch: java.lang.Throwable -> L31
            r0.f11674d = r6     // Catch: java.lang.Throwable -> L31
            r0.f11675e = r5     // Catch: java.lang.Throwable -> L31
            r0.f11676f = r2     // Catch: java.lang.Throwable -> L31
            r0.f11679i = r4     // Catch: java.lang.Throwable -> L31
            java.lang.Object r12 = Q2.AbstractC0180y.f(r7, r0)     // Catch: java.lang.Throwable -> L31
            if (r12 != r1) goto Lc1
            return r1
        Lc1:
            r12 = r5
            r5 = r2
            goto L59
        Lc4:
            l.f r12 = r6.f11733w
            r12.clear()
            q2.y r12 = p064q2.y.f10150a
            return r12
        Lcc:
            r6 = r11
            goto Ld0
        Lce:
            r12 = move-exception
            goto Lcc
        Ld0:
            l.f r0 = r6.f11733w
            r0.clear()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p081v0.D.d(w2.c):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r2v23, types: [D2.a, E2.m] */
    /* JADX WARN: Type inference failed for: r3v10, types: [D2.a, E2.m] */
    public final boolean e(int i4, boolean z3, long j4) {
        B0.t tVar;
        long[] jArr;
        Object[] objArr;
        int i5;
        int i6 = 0;
        if (!l.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        s sVarL = l();
        if (!c.b(j4, 9205357640488583168L) && c.f(j4)) {
            if (z3) {
                tVar = B0.q.f332p;
            } else {
                if (z3) {
                    throw new B1.c();
                }
                tVar = B0.q.f331o;
            }
            Object[] objArr2 = sVarL.f8780c;
            long[] jArr2 = sVarL.f8778a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i7 = 0;
                boolean z4 = false;
                while (true) {
                    long j5 = jArr2[i7];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i8 = 8;
                        int i9 = 8 - ((~(i7 - length)) >>> 31);
                        int i10 = i6;
                        while (i10 < i9) {
                            if ((j5 & 255) < 128) {
                                H0 h4 = (H0) objArr2[(i7 << 3) + i10];
                                Rect rect = h4.f11752b;
                                if (c.d(j4) >= ((float) rect.left) && c.d(j4) < ((float) rect.right) && c.e(j4) >= ((float) rect.top) && c.e(j4) < ((float) rect.bottom)) {
                                    Object obj = h4.f11751a.f295d.f284d.get(tVar);
                                    if (obj == null) {
                                        obj = null;
                                    }
                                    g gVar = (g) obj;
                                    if (gVar != null) {
                                        boolean z5 = gVar.f256c;
                                        int i11 = z5 ? -i4 : i4;
                                        if (i4 == 0 && z5) {
                                            i11 = -1;
                                        }
                                        ?? r4 = gVar.f254a;
                                        if (i11 >= 0 ? ((Number) r4.a()).floatValue() < ((Number) gVar.f255b.a()).floatValue() : ((Number) r4.a()).floatValue() > 0.0f) {
                                            z4 = true;
                                        }
                                    }
                                }
                                i5 = 8;
                            } else {
                                i5 = i8;
                            }
                            j5 >>= i5;
                            i10++;
                            i8 = i5;
                            jArr2 = jArr2;
                            objArr2 = objArr2;
                        }
                        jArr = jArr2;
                        objArr = objArr2;
                        if (i9 != i8) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                        objArr = objArr2;
                    }
                    if (i7 == length) {
                        break;
                    }
                    i7++;
                    jArr2 = jArr;
                    objArr2 = objArr;
                    i6 = 0;
                }
                return z4;
            }
        }
        return false;
    }

    public final void f() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (q()) {
                x(this.f11714d.getSemanticsOwner().a(), this.f11709I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                D(l());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    J();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent g(int i4, int i5) {
        H0 h4;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i5);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        C0897t c0897t = this.f11714d;
        accessibilityEventObtain.setPackageName(c0897t.getContext().getPackageName());
        accessibilityEventObtain.setSource(c0897t, i4);
        if (q() && (h4 = (H0) l().f(i4)) != null) {
            accessibilityEventObtain.setPassword(h4.f11751a.f295d.f284d.containsKey(B0.q.f314B));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent h(int i4, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventG = g(i4, 8192);
        if (num != null) {
            accessibilityEventG.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventG.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventG.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventG.getText().add(charSequence);
        }
        return accessibilityEventG;
    }

    public final void i(n nVar, ArrayList arrayList, s sVar) {
        boolean zG = K.g(nVar);
        Object obj = nVar.f295d.f284d.get(B0.q.f328l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i4 = nVar.f298g;
        if ((zBooleanValue || r(nVar)) && l().c(i4)) {
            arrayList.add(nVar);
        }
        if (zBooleanValue) {
            sVar.i(i4, H(zG, p067r2.l.Z(n.h(nVar, false, 7))));
            return;
        }
        List listH = n.h(nVar, false, 7);
        int size = listH.size();
        for (int i5 = 0; i5 < size; i5++) {
            i((n) listH.get(i5), arrayList, sVar);
        }
    }

    public final int j(n nVar) {
        i iVar = nVar.f295d;
        if (!iVar.f284d.containsKey(B0.q.f317a)) {
            B0.t tVar = B0.q.f340x;
            i iVar2 = nVar.f295d;
            if (iVar2.f284d.containsKey(tVar)) {
                return (int) (4294967295L & ((D0.I) iVar2.a(tVar)).f627a);
            }
        }
        return this.f11731u;
    }

    public final int k(n nVar) {
        i iVar = nVar.f295d;
        if (!iVar.f284d.containsKey(B0.q.f317a)) {
            B0.t tVar = B0.q.f340x;
            i iVar2 = nVar.f295d;
            if (iVar2.f284d.containsKey(tVar)) {
                return (int) (((D0.I) iVar2.a(tVar)).f627a >> 32);
            }
        }
        return this.f11731u;
    }

    public final s l() {
        if (this.f11735y) {
            this.f11735y = false;
            this.f11703A = K.j(this.f11714d.getSemanticsOwner());
            if (q()) {
                q qVar = this.f11705C;
                qVar.a();
                q qVar2 = this.D;
                qVar2.a();
                H0 h4 = (H0) l().f(-1);
                n nVar = h4 != null ? h4.f11751a : null;
                l.b(nVar);
                ArrayList arrayListH = H(K.g(nVar), m.v(nVar));
                int iT = m.t(arrayListH);
                int i4 = 1;
                if (1 <= iT) {
                    while (true) {
                        int i5 = ((n) arrayListH.get(i4 - 1)).f298g;
                        int i6 = ((n) arrayListH.get(i4)).f298g;
                        qVar.f(i5, i6);
                        qVar2.f(i6, i5);
                        if (i4 == iT) {
                            break;
                        }
                        i4++;
                    }
                }
            }
        }
        return this.f11703A;
    }

    public final String n(n nVar) {
        Object string = nVar.f295d.f284d.get(B0.q.f318b);
        String string2 = null;
        if (string == null) {
            string = null;
        }
        B0.t tVar = B0.q.f313A;
        i iVar = nVar.f295d;
        LinkedHashMap linkedHashMap = iVar.f284d;
        Object obj = linkedHashMap.get(tVar);
        if (obj == null) {
            obj = null;
        }
        a aVar = (a) obj;
        Object obj2 = linkedHashMap.get(B0.q.f334r);
        if (obj2 == null) {
            obj2 = null;
        }
        f fVar = (f) obj2;
        int iC = 0;
        C0897t c0897t = this.f11714d;
        if (aVar != null) {
            int iOrdinal = aVar.ordinal();
            if (iOrdinal == 0) {
                if ((fVar == null ? false : f.a(fVar.f253a, 2)) && string == null) {
                    string = c0897t.getContext().getResources().getString(R.string.state_on);
                }
            } else if (iOrdinal == 1) {
                if ((fVar == null ? false : f.a(fVar.f253a, 2)) && string == null) {
                    string = c0897t.getContext().getResources().getString(R.string.state_off);
                }
            } else if (iOrdinal == 2 && string == null) {
                string = c0897t.getContext().getResources().getString(R.string.indeterminate);
            }
        }
        Object obj3 = linkedHashMap.get(B0.q.f342z);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(fVar == null ? false : f.a(fVar.f253a, 4)) && string == null) {
                string = zBooleanValue ? c0897t.getContext().getResources().getString(R.string.selected) : c0897t.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(B0.q.f319c);
        if (obj4 == null) {
            obj4 = null;
        }
        B0.e eVar = (B0.e) obj4;
        if (eVar != null) {
            if (eVar != B0.e.f250c) {
                if (string == null) {
                    K2.a aVar2 = eVar.f251a;
                    float f4 = aVar2.f2461b;
                    float f5 = aVar2.f2460a;
                    float f6 = ((f4 - f5) > 0.0f ? 1 : ((f4 - f5) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (0.0f - f5) / (f4 - f5);
                    if (f6 < 0.0f) {
                        f6 = 0.0f;
                    }
                    if (f6 > 1.0f) {
                        f6 = 1.0f;
                    }
                    if (!(f6 == 0.0f)) {
                        iC = (f6 == 1.0f ? 1 : 0) != 0 ? 100 : b.C(Math.round(f6 * 100), 1, 99);
                    }
                    string = c0897t.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iC));
                }
            } else if (string == null) {
                string = c0897t.getContext().getResources().getString(R.string.in_progress);
            }
        }
        B0.t tVar2 = B0.q.f339w;
        if (linkedHashMap.containsKey(tVar2)) {
            i iVarI = new n(nVar.f292a, true, nVar.f294c, iVar).i();
            B0.t tVar3 = B0.q.f317a;
            LinkedHashMap linkedHashMap2 = iVarI.f284d;
            Object obj5 = linkedHashMap2.get(tVar3);
            if (obj5 == null) {
                obj5 = null;
            }
            Collection collection = (Collection) obj5;
            if (collection == null || collection.isEmpty()) {
                Object obj6 = linkedHashMap2.get(B0.q.f336t);
                if (obj6 == null) {
                    obj6 = null;
                }
                Collection collection2 = (Collection) obj6;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj7 = linkedHashMap2.get(tVar2);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj7;
                    if (charSequence == null || charSequence.length() == 0) {
                        string2 = c0897t.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            string = string2;
        }
        return (String) string;
    }

    public final boolean q() {
        return this.f11717g.isEnabled() && !this.f11721k.isEmpty();
    }

    public final boolean r(n nVar) {
        Object obj = nVar.f295d.f284d.get(B0.q.f317a);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        boolean z3 = ((list != null ? (String) p067r2.l.I(list) : null) == null && o(nVar) == null && n(nVar) == null && !m(nVar)) ? false : true;
        if (K.q(nVar)) {
            if (nVar.f295d.f285e) {
                return true;
            }
            if (nVar.m() && z3) {
                return true;
            }
        }
        return false;
    }

    public final void s(p077u0.D d4) {
        if (this.f11733w.add(d4)) {
            this.f11734x.l(y.f10150a);
        }
    }

    public final int w(int i4) {
        if (i4 == this.f11714d.getSemanticsOwner().a().f298g) {
            return -1;
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008a A[LOOP:1: B:16:0x004d->B:29:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[EDGE_INSN: B:43:0x008c->B:30:0x008c BREAK  A[LOOP:1: B:16:0x004d->B:29:0x008a], SYNTHETIC] */
    public final void x(n nVar, G0 g4) {
        int[] iArr = p041l.l.f8755a;
        t tVar = new t();
        List listH = n.h(nVar, true, 4);
        int size = listH.size();
        int i4 = 0;
        while (true) {
            p077u0.D d4 = nVar.f294c;
            if (i4 >= size) {
                t tVar2 = g4.f11749b;
                int[] iArr2 = tVar2.f8785b;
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
                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j4 & 255) < 128 && !tVar.c(iArr2[(i5 << 3) + i7])) {
                                    s(d4);
                                    return;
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
                for (int i8 = 0; i8 < size2; i8++) {
                    n nVar2 = (n) listH2.get(i8);
                    if (l().b(nVar2.f298g)) {
                        Object objF = this.f11708H.f(nVar2.f298g);
                        l.b(objF);
                        x(nVar2, (G0) objF);
                    }
                }
                return;
            }
            n nVar3 = (n) listH.get(i4);
            if (l().b(nVar3.f298g)) {
                t tVar3 = g4.f11749b;
                int i9 = nVar3.f298g;
                if (!tVar3.c(i9)) {
                    s(d4);
                    return;
                }
                tVar.a(i9);
            }
            i4++;
        }
    }

    public final boolean y(AccessibilityEvent accessibilityEvent) {
        if (!q()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f11726p = true;
        }
        try {
            return ((Boolean) this.f11716f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f11726p = false;
        }
    }

    public final boolean z(int i4, int i5, Integer num, List list) {
        if (i4 == Integer.MIN_VALUE || !q()) {
            return false;
        }
        AccessibilityEvent accessibilityEventG = g(i4, i5);
        if (num != null) {
            accessibilityEventG.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventG.setContentDescription(p046m0.d.J(list, ",", null, 62));
        }
        Trace.beginSection("sendEvent");
        try {
            return y(accessibilityEventG);
        } finally {
            Trace.endSection();
        }
    }
}
