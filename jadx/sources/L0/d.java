package L0;

import A.A;
import A.G;
import C.H;
import D0.AbstractC0049h;
import D0.B;
import D0.C0046e;
import D0.J;
import D0.s;
import D0.v;
import D0.w;
import E0.n;
import I0.AbstractC0095l;
import I0.C0091h;
import I0.C0096m;
import I0.E;
import I0.InterfaceC0094k;
import I0.L;
import I0.M;
import I0.y;
import J.X0;
import O0.o;
import P0.m;
import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import androidx.media3.common.util.Log;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p009c0.N;
import p009c0.O;
import p009c0.S;
import p047m1.r;
import p047m1.t;

/* JADX INFO: loaded from: classes.dex */
public final class d implements s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final J f2494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f2495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f2496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0094k f2497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final P0.b f2498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f2499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f2500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f2501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0091h f2502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f2504o;

    /* JADX WARN: Code duplicated, block: B:11:0x0074  */
    /* JADX WARN: Code duplicated, block: B:14:0x007d  */
    /* JADX WARN: Code duplicated, block: B:241:0x044b  */
    /* JADX WARN: Code duplicated, block: B:263:0x0495  */
    /* JADX WARN: Code duplicated, block: B:265:0x0499  */
    /* JADX WARN: Code duplicated, block: B:266:0x049c  */
    /* JADX WARN: Code duplicated, block: B:269:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:272:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:275:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:277:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:280:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:281:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:283:0x0504  */
    /* JADX WARN: Code duplicated, block: B:284:0x0509  */
    /* JADX WARN: Code duplicated, block: B:287:0x0512  */
    /* JADX WARN: Code duplicated, block: B:292:0x0521  */
    /* JADX WARN: Code duplicated, block: B:297:0x0538  */
    /* JADX WARN: Code duplicated, block: B:298:0x053b  */
    /* JADX WARN: Code duplicated, block: B:301:0x0541  */
    /* JADX WARN: Code duplicated, block: B:302:0x0544  */
    /* JADX WARN: Code duplicated, block: B:304:0x055a  */
    /* JADX WARN: Code duplicated, block: B:307:0x0561  */
    /* JADX WARN: Code duplicated, block: B:318:0x0599  */
    /* JADX WARN: Code duplicated, block: B:319:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:321:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:322:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:325:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:326:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:328:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:329:0x05db  */
    /* JADX WARN: Code duplicated, block: B:331:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:334:0x060d  */
    /* JADX WARN: Code duplicated, block: B:342:0x0628  */
    /* JADX WARN: Code duplicated, block: B:348:0x0634  */
    /* JADX WARN: Code duplicated, block: B:358:0x064b  */
    /* JADX WARN: Code duplicated, block: B:364:0x0655  */
    /* JADX WARN: Code duplicated, block: B:367:0x068f  */
    /* JADX WARN: Code duplicated, block: B:369:0x0695  */
    /* JADX WARN: Code duplicated, block: B:372:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:374:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:376:0x06d0 A[LOOP:7: B:375:0x06ce->B:376:0x06d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:379:0x06e1 A[LOOP:8: B:378:0x06df->B:379:0x06e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:382:0x0703  */
    /* JADX WARN: Code duplicated, block: B:384:0x0708  */
    /* JADX WARN: Code duplicated, block: B:386:0x0712  */
    /* JADX WARN: Code duplicated, block: B:388:0x071a  */
    /* JADX WARN: Code duplicated, block: B:389:0x0722  */
    /* JADX WARN: Code duplicated, block: B:391:0x072a  */
    /* JADX WARN: Code duplicated, block: B:402:0x0763  */
    /* JADX WARN: Code duplicated, block: B:407:0x077b  */
    /* JADX WARN: Code duplicated, block: B:415:0x0795  */
    /* JADX WARN: Code duplicated, block: B:468:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:470:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:490:0x0928  */
    /* JADX WARN: Code duplicated, block: B:494:0x0938  */
    /* JADX WARN: Code duplicated, block: B:496:0x0943  */
    /* JADX WARN: Code duplicated, block: B:498:0x0951 A[LOOP:6: B:497:0x094f->B:498:0x0951, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:501:0x095f  */
    /* JADX WARN: Code duplicated, block: B:505:0x0973  */
    /* JADX WARN: Instruction removed from duplicated block: B:496:0x0943, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v96, types: [I0.h, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public d(String str, J j4, List list, List list2, InterfaceC0094k interfaceC0094k, P0.b bVar) {
        Locale locale;
        int i4;
        ?? r4;
        Spannable spannableString;
        O0.e eVar;
        long j5;
        long jB;
        float fC0;
        float fC;
        float f4;
        int i5;
        O0.n nVar;
        c cVar;
        List list3;
        ArrayList arrayList;
        int size;
        int i6;
        B b4;
        AbstractC0095l abstractC0095l;
        boolean z3;
        B b5;
        H h4;
        int size2;
        int i7;
        Integer[] numArr;
        int i8;
        int size3;
        int i9;
        Integer[] numArr2;
        int iIntValue;
        int i10;
        Integer num;
        int iIntValue2;
        int size4;
        B bC;
        int i11;
        ArrayList arrayList2;
        B b6;
        Integer[] numArr3;
        int i12;
        int i13;
        int i14;
        int size5;
        boolean z4;
        int i15;
        C0046e c0046e;
        int i16;
        int size6;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        Object obj;
        B b7;
        boolean z5;
        long j6;
        boolean zA;
        long j7;
        long jB2;
        float fC2;
        long jB3;
        float fC3;
        int length;
        int i25;
        boolean z6;
        boolean z7;
        ?? r5;
        ?? r6;
        t tVar;
        int iMin;
        r[] rVarArr;
        int i26;
        C0046e c0046e2;
        K0.b bVar2;
        Typeface typeface;
        this.f2493d = str;
        this.f2494e = j4;
        List list4 = list;
        this.f2495f = list4;
        this.f2496g = list2;
        this.f2497h = interfaceC0094k;
        this.f2498i = bVar;
        float fA = bVar.a();
        f fVar = new f(1);
        ((TextPaint) fVar).density = fA;
        fVar.f2509b = O0.h.f2696b;
        fVar.f2510c = 3;
        fVar.f2511d = O.f7235d;
        this.f2499j = fVar;
        w wVar = j4.f631c;
        G g4 = j.f2520a;
        G g5 = j.f2520a;
        X0 x0L = (X0) g5.f30e;
        if (x0L == null) {
            if (p047m1.h.c()) {
                x0L = g5.l();
                g5.f30e = x0L;
            } else {
                x0L = k.f2521a;
            }
        }
        this.f2503n = ((Boolean) x0L.getValue()).booleanValue();
        int i27 = j4.f630b.f703b;
        K0.b bVar3 = j4.f629a.f593k;
        if (O0.i.a(i27, 4)) {
            i4 = 2;
        } else if (O0.i.a(i27, 5)) {
            i4 = 3;
        } else if (O0.i.a(i27, 1)) {
            i4 = 0;
        } else if (O0.i.a(i27, 2)) {
            i4 = 1;
        } else {
            if (!(O0.i.a(i27, 3) ? true : O0.i.a(i27, Integer.MIN_VALUE))) {
                throw new IllegalStateException("Invalid TextDirection.");
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((bVar3 == null || (locale = ((K0.a) bVar3.f2384d.get(0)).f2382a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i4 = 2;
            } else {
                i4 = 3;
            }
        }
        this.f2504o = i4;
        c cVar2 = new c(0, this);
        o oVar = j4.f630b.f710i;
        oVar = oVar == null ? o.f2710c : oVar;
        fVar.setFlags(oVar.f2713b ? fVar.getFlags() | 128 : fVar.getFlags() & (-129));
        int i28 = oVar.f2712a;
        if (i28 == 1) {
            fVar.setFlags(fVar.getFlags() | 64);
            fVar.setHinting(0);
        } else if (i28 == 2) {
            fVar.getFlags();
            fVar.setHinting(1);
        } else if (i28 == 3) {
            fVar.getFlags();
            fVar.setHinting(0);
        } else {
            fVar.getFlags();
        }
        B b8 = j4.f629a;
        boolean zIsEmpty = list.isEmpty();
        long jB4 = m.b(b8.f584b);
        boolean zA2 = P0.n.a(jB4, 4294967296L);
        long j8 = b8.f584b;
        if (zA2) {
            fVar.setTextSize(bVar.c0(j8));
        } else if (P0.n.a(jB4, 8589934592L)) {
            fVar.setTextSize(m.c(j8) * fVar.getTextSize());
        }
        AbstractC0095l abstractC0095l2 = b8.f588f;
        if ((abstractC0095l2 == null && b8.f586d == null && b8.f585c == null) ? false : true) {
            y yVar = b8.f585c;
            yVar = yVar == null ? y.f1772h : yVar;
            I0.s sVar = b8.f586d;
            int i29 = sVar != null ? sVar.f1763a : 0;
            I0.t tVar2 = b8.f587e;
            M mB = ((C0096m) interfaceC0094k).b(abstractC0095l2, yVar, i29, tVar2 != null ? tVar2.f1764a : 1);
            if (mB instanceof L) {
                Object obj2 = ((L) mB).f1717d;
                E2.l.c("null cannot be cast to non-null type android.graphics.Typeface", obj2);
                typeface = (Typeface) obj2;
            } else {
                C0091h c0091h = new C0091h(mB, this.f2502m);
                this.f2502m = c0091h;
                Object obj3 = c0091h.f1746g;
                E2.l.c("null cannot be cast to non-null type android.graphics.Typeface", obj3);
                typeface = (Typeface) obj3;
            }
            fVar.setTypeface(typeface);
        }
        K0.b bVar4 = b8.f593k;
        if (bVar4 != null) {
            K0.b bVar5 = K0.b.f2383f;
            C0091h c0091h2 = K0.c.f2386a;
            c0091h2.getClass();
            LocaleList localeList = LocaleList.getDefault();
            synchronized (((E) c0091h2.f1746g)) {
                try {
                    bVar2 = (K0.b) c0091h2.f1745f;
                    if (bVar2 == null || localeList != ((LocaleList) c0091h2.f1744e)) {
                        int size7 = localeList.size();
                        ArrayList arrayList3 = new ArrayList(size7);
                        for (int i30 = 0; i30 < size7; i30++) {
                            arrayList3.add(new K0.a(localeList.get(i30)));
                        }
                        bVar2 = new K0.b(arrayList3);
                        c0091h2.f1744e = localeList;
                        c0091h2.f1745f = bVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!bVar4.equals(bVar2)) {
                M0.a.f2527a.b(fVar, bVar4);
            }
        }
        String str2 = b8.f589g;
        if (str2 != null && !str2.equals("")) {
            fVar.setFontFeatureSettings(str2);
        }
        O0.m mVar = b8.f592j;
        if (mVar != null && !mVar.equals(O0.m.f2704c)) {
            fVar.setTextScaleX(fVar.getTextScaleX() * mVar.f2705a);
            fVar.setTextSkewX(fVar.getTextSkewX() + mVar.f2706b);
        }
        O0.l lVar = b8.f583a;
        fVar.d(lVar.b());
        fVar.c(lVar.c(), 9205357640488583168L, lVar.a());
        fVar.f(b8.f596n);
        fVar.g(b8.f595m);
        fVar.e(b8.f597o);
        long j9 = b8.f590h;
        if (P0.n.a(m.b(j9), 4294967296L) && m.c(j9) != 0.0f) {
            float textScaleX = fVar.getTextScaleX() * fVar.getTextSize();
            float fC1 = bVar.c0(j9);
            if (textScaleX != 0.0f) {
                fVar.setLetterSpacing(fC1 / textScaleX);
            }
        } else if (P0.n.a(m.b(j9), 8589934592L)) {
            fVar.setLetterSpacing(m.c(j9));
        }
        boolean z8 = (zIsEmpty || !P0.n.a(m.b(j9), 4294967296L) || m.c(j9) == 0.0f) ? false : true;
        long j10 = C0518u.f7299h;
        long j11 = b8.f594l;
        boolean z9 = (C0518u.d(j11, j10) || C0518u.d(j11, C0518u.f7298g)) ? false : true;
        O0.a aVar = b8.f591i;
        boolean z10 = (aVar == null || Float.compare(aVar.f2682a, 0.0f) == 0) ? false : true;
        B b9 = (z8 || z9 || z10) ? new B(0L, 0L, (y) null, (I0.s) null, (I0.t) null, (AbstractC0095l) null, (String) null, z8 ? j9 : m.f2776c, z10 ? aVar : null, (O0.m) null, (K0.b) null, z9 ? j11 : j10, (O0.h) null, (O) null, 63103) : null;
        if (b9 != null) {
            int size8 = list.size() + 1;
            ArrayList arrayList4 = new ArrayList(size8);
            int i31 = 0;
            while (i31 < size8) {
                if (i31 == 0) {
                    c0046e2 = new C0046e(b9, 0, this.f2493d.length());
                    i26 = 1;
                } else {
                    i26 = 1;
                    c0046e2 = (C0046e) this.f2495f.get(i31 - 1);
                }
                arrayList4.add(c0046e2);
                i31 += i26;
            }
            list4 = arrayList4;
        }
        ?? r0 = this.f2493d;
        float textSize = this.f2499j.getTextSize();
        J j12 = this.f2494e;
        List list5 = this.f2496g;
        P0.b bVar6 = this.f2498i;
        boolean z11 = this.f2503n;
        a aVar2 = b.f2490a;
        if (z11 && p047m1.h.c()) {
            w wVar2 = j12.f631c;
            if (wVar2 != null) {
                v vVar = wVar2.f713a;
            }
            p047m1.h hVarA = p047m1.h.a();
            int length2 = r0.length();
            if (!(hVarA.b() == 1)) {
                throw new IllegalStateException("Not initialized yet");
            }
            if (length2 < 0) {
                throw new IllegalArgumentException("end cannot be negative");
            }
            if (!(length2 >= 0)) {
                throw new IllegalArgumentException("start should be <= than end");
            }
            if (!(r0.length() >= 0)) {
                throw new IllegalArgumentException("start should be < than charSequence length");
            }
            if (!(length2 <= r0.length())) {
                throw new IllegalArgumentException("end should be < than charSequence length");
            }
            if (r0.length() == 0 || length2 == 0) {
                r6 = r0;
            } else {
                ?? r7 = hVarA.f8968e.f8958b;
                r7.getClass();
                if (r0 instanceof Spannable) {
                    tVar = new t((Spannable) r0);
                } else if (!(r0 instanceof Spanned) || ((Spanned) r0).nextSpanTransition(-1, length2 + 1, r.class) > length2) {
                    tVar = null;
                } else {
                    tVar = new t();
                    tVar.f9003a = false;
                    tVar.f9004b = new SpannableString(r0);
                }
                if (tVar == null || (rVarArr = (r[]) tVar.f9004b.getSpans(0, length2, r.class)) == null || rVarArr.length <= 0) {
                    iMin = 0;
                } else {
                    int length3 = rVarArr.length;
                    iMin = 0;
                    int i32 = 0;
                    while (i32 < length3) {
                        int i33 = length3;
                        r rVar = rVarArr[i32];
                        r[] rVarArr2 = rVarArr;
                        int spanStart = tVar.f9004b.getSpanStart(rVar);
                        int spanEnd = tVar.f9004b.getSpanEnd(rVar);
                        if (spanStart != length2) {
                            tVar.removeSpan(rVar);
                        }
                        iMin = Math.min(spanStart, iMin);
                        length2 = Math.max(spanEnd, length2);
                        i32++;
                        rVarArr = rVarArr2;
                        length3 = i33;
                    }
                }
                if (iMin == length2 || iMin >= r0.length()) {
                    r6 = r0;
                } else {
                    t tVar3 = (t) r7.t(r0, iMin, length2, Log.LOG_LEVEL_OFF, false, new A(tVar, (E) r7.f1744e, 17));
                    if (tVar3 != null) {
                        r6 = tVar3.f9004b;
                    } else {
                        r6 = r0;
                    }
                }
            }
            E2.l.b(r6);
            r4 = r6;
        } else {
            r4 = r0;
        }
        if (list4.isEmpty() && list5.isEmpty() && E2.l.a(j12.f630b.f705d, O0.n.f2707c)) {
            r5 = r4;
            if (!p3.l.U(j12.f630b.f704c)) {
                if (r4 instanceof Spannable) {
                    spannableString = (Spannable) r4;
                } else {
                    spannableString = new SpannableString(r4);
                }
                if (E2.l.a(j12.f629a.f595m, O0.h.f2697c)) {
                    spannableString.setSpan(b.f2490a, 0, r0.length(), 33);
                }
                D0.t tVar4 = j12.f630b;
                eVar = tVar4.f707f;
                if (eVar == null) {
                }
                j5 = tVar4.f704c;
                jB = m.b(j5);
                if (P0.n.a(jB, 4294967296L)) {
                    if (bVar6.p() > 1.05d) {
                        fC = m.c(j5) / m.c(bVar6.l0(textSize));
                        fC0 = fC * textSize;
                    } else {
                        fC0 = bVar6.c0(j5);
                    }
                } else if (P0.n.a(jB, 8589934592L)) {
                    fC = m.c(j5);
                    fC0 = fC * textSize;
                } else {
                    fC0 = Float.NaN;
                }
                f4 = fC0;
                if (Float.isNaN(f4)) {
                    i5 = 0;
                } else {
                    if (spannableString.length() == 0) {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                    int i34 = length;
                    i25 = eVar.f2691b;
                    if ((i25 & 1) > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((i25 & 16) > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    i5 = 0;
                    spannableString.setSpan(new G0.g(f4, i34, z6, z7, eVar.f2690a), 0, spannableString.length(), 33);
                }
                nVar = j12.f630b.f705d;
                if (nVar != null) {
                    long jM = p3.l.M(i5);
                    j6 = nVar.f2708a;
                    zA = m.a(j6, jM);
                    j7 = nVar.f2709b;
                    cVar = cVar2;
                    list3 = list5;
                    if (zA) {
                        jB2 = m.b(j6);
                        if (P0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar6.c0(j6);
                        } else if (P0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j6) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j7);
                        if (P0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar6.c0(j7);
                        } else if (P0.n.a(jB3, 8589934592L)) {
                            fC3 = m.c(j7) * textSize;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    } else {
                        jB2 = m.b(j6);
                        if (P0.n.a(jB2, 4294967296L)) {
                            fC2 = bVar6.c0(j6);
                        } else if (P0.n.a(jB2, 8589934592L)) {
                            fC2 = m.c(j6) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        jB3 = m.b(j7);
                        if (P0.n.a(jB3, 4294967296L)) {
                            fC3 = bVar6.c0(j7);
                        } else if (P0.n.a(jB3, 8589934592L)) {
                            fC3 = m.c(j7) * textSize;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                } else {
                    cVar = cVar2;
                    list3 = list5;
                }
                arrayList = new ArrayList(list4.size());
                size = list4.size();
                for (i6 = 0; i6 < size; i6++) {
                    obj = list4.get(i6);
                    Object obj4 = ((C0046e) obj).f651a;
                    b7 = (B) obj4;
                    if (b7.f588f != null) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        arrayList.add(obj);
                    } else {
                        arrayList.add(obj);
                    }
                }
                b4 = j12.f629a;
                abstractC0095l = b4.f588f;
                if (abstractC0095l != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (z3) {
                    b5 = new B(0L, 0L, b4.f585c, b4.f586d, b4.f587e, abstractC0095l, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (O) null, 65475);
                } else {
                    b5 = new B(0L, 0L, b4.f585c, b4.f586d, b4.f587e, abstractC0095l, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (O) null, 65475);
                }
                h4 = new H(spannableString, cVar, 1);
                if (arrayList.size() <= 1) {
                    size2 = arrayList.size();
                    i7 = size2 * 2;
                    numArr = new Integer[i7];
                    for (i8 = 0; i8 < i7; i8++) {
                        numArr[i8] = 0;
                    }
                    size3 = arrayList.size();
                    for (i9 = 0; i9 < size3; i9++) {
                        C0046e c0046e3 = (C0046e) arrayList.get(i9);
                        numArr[i9] = Integer.valueOf(c0046e3.f652b);
                        numArr[i9 + size2] = Integer.valueOf(c0046e3.f653c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i7 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i10 = 0;
                    while (i10 < i7) {
                        num = numArr[i10];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList2 = arrayList;
                            b6 = b5;
                            numArr3 = numArr;
                            i12 = 1;
                        } else {
                            size4 = arrayList.size();
                            bC = b5;
                            i11 = 0;
                            while (i11 < size4) {
                                ArrayList arrayList5 = arrayList;
                                C0046e c0046e4 = (C0046e) arrayList.get(i11);
                                B b10 = b5;
                                i13 = c0046e4.f652b;
                                Integer[] numArr4 = numArr;
                                i14 = c0046e4.f653c;
                                if (i13 == i14) {
                                }
                                i11++;
                                arrayList = arrayList5;
                                b5 = b10;
                                numArr = numArr4;
                            }
                            arrayList2 = arrayList;
                            b6 = b5;
                            numArr3 = numArr;
                            i12 = 1;
                            if (bC != null) {
                                h4.b(bC, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i10 += i12;
                        arrayList = arrayList2;
                        b5 = b6;
                        numArr = numArr3;
                    }
                } else if (!arrayList.isEmpty()) {
                    B b11 = (B) ((C0046e) arrayList.get(0)).f651a;
                    h4.b(b5 != null ? b5.c(b11) : b11, Integer.valueOf(((C0046e) arrayList.get(0)).f652b), Integer.valueOf(((C0046e) arrayList.get(0)).f653c));
                }
                size5 = list4.size();
                z4 = false;
                for (i15 = 0; i15 < size5; i15++) {
                    C0046e c0046e5 = (C0046e) list4.get(i15);
                    i21 = c0046e5.f652b;
                    if (i21 < 0) {
                    }
                }
                if (z4) {
                    size6 = list4.size();
                    i17 = 0;
                    while (i17 < size6) {
                        C0046e c0046e6 = (C0046e) list4.get(i17);
                        i18 = c0046e6.f652b;
                        B b12 = (B) c0046e6.f651a;
                        i19 = i18 < 0 ? 1 : 1;
                        i17 += i19;
                    }
                }
                r5 = spannableString;
                if (list3.size() > 0) {
                    c0046e = (C0046e) list3.get(0);
                    if (c0046e.f651a == null) {
                        throw new ClassCastException();
                    }
                    for (Object obj5 : spannableString.getSpans(c0046e.f652b, c0046e.f653c, r.class)) {
                        spannableString.removeSpan((r) obj5);
                    }
                    throw null;
                }
            }
        } else {
            if (r4 instanceof Spannable) {
                spannableString = (Spannable) r4;
            } else {
                spannableString = new SpannableString(r4);
            }
            if (E2.l.a(j12.f629a.f595m, O0.h.f2697c)) {
                spannableString.setSpan(b.f2490a, 0, r0.length(), 33);
            }
            D0.t tVar5 = j12.f630b;
            eVar = tVar5.f707f;
            eVar = eVar == null ? O0.e.f2689c : eVar;
            j5 = tVar5.f704c;
            jB = m.b(j5);
            if (P0.n.a(jB, 4294967296L)) {
                if (bVar6.p() > 1.05d) {
                    fC = m.c(j5) / m.c(bVar6.l0(textSize));
                    fC0 = fC * textSize;
                } else {
                    fC0 = bVar6.c0(j5);
                }
            } else if (P0.n.a(jB, 8589934592L)) {
                fC = m.c(j5);
                fC0 = fC * textSize;
            } else {
                fC0 = Float.NaN;
            }
            f4 = fC0;
            if (Float.isNaN(f4)) {
                if (spannableString.length() == 0 && N2.o.H0(spannableString) != '\n') {
                    length = spannableString.length();
                } else {
                    length = spannableString.length() + 1;
                }
                int i35 = length;
                i25 = eVar.f2691b;
                if ((i25 & 1) > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((i25 & 16) > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                i5 = 0;
                spannableString.setSpan(new G0.g(f4, i35, z6, z7, eVar.f2690a), 0, spannableString.length(), 33);
            } else {
                i5 = 0;
            }
            nVar = j12.f630b.f705d;
            if (nVar != null) {
                long jM2 = p3.l.M(i5);
                j6 = nVar.f2708a;
                zA = m.a(j6, jM2);
                j7 = nVar.f2709b;
                cVar = cVar2;
                list3 = list5;
                if ((zA || !m.a(j7, p3.l.M(i5))) && !p3.l.U(j6) && !p3.l.U(j7)) {
                    jB2 = m.b(j6);
                    if (P0.n.a(jB2, 4294967296L)) {
                        fC2 = bVar6.c0(j6);
                    } else if (P0.n.a(jB2, 8589934592L)) {
                        fC2 = m.c(j6) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    jB3 = m.b(j7);
                    if (P0.n.a(jB3, 4294967296L)) {
                        fC3 = bVar6.c0(j7);
                    } else if (P0.n.a(jB3, 8589934592L)) {
                        fC3 = m.c(j7) * textSize;
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                }
            } else {
                cVar = cVar2;
                list3 = list5;
            }
            arrayList = new ArrayList(list4.size());
            size = list4.size();
            while (i6 < size) {
                obj = list4.get(i6);
                Object obj6 = ((C0046e) obj).f651a;
                b7 = (B) obj6;
                if (b7.f588f != null && b7.f586d == null && b7.f585c == null) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5 || ((B) obj6).f587e != null) {
                    arrayList.add(obj);
                }
            }
            b4 = j12.f629a;
            abstractC0095l = b4.f588f;
            if (abstractC0095l != null && b4.f586d == null && b4.f585c == null) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 || b4.f587e != null) {
                b5 = new B(0L, 0L, b4.f585c, b4.f586d, b4.f587e, abstractC0095l, (String) null, 0L, (O0.a) null, (O0.m) null, (K0.b) null, 0L, (O0.h) null, (O) null, 65475);
            } else {
                b5 = null;
            }
            h4 = new H(spannableString, cVar, 1);
            if (arrayList.size() <= 1) {
                size2 = arrayList.size();
                i7 = size2 * 2;
                numArr = new Integer[i7];
                while (i8 < i7) {
                    numArr[i8] = 0;
                }
                size3 = arrayList.size();
                while (i9 < size3) {
                    C0046e c0046e7 = (C0046e) arrayList.get(i9);
                    numArr[i9] = Integer.valueOf(c0046e7.f652b);
                    numArr[i9 + size2] = Integer.valueOf(c0046e7.f653c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                if (i7 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                iIntValue = numArr[0].intValue();
                i10 = 0;
                while (i10 < i7) {
                    num = numArr[i10];
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList2 = arrayList;
                        b6 = b5;
                        numArr3 = numArr;
                        i12 = 1;
                    } else {
                        size4 = arrayList.size();
                        bC = b5;
                        i11 = 0;
                        while (i11 < size4) {
                            ArrayList arrayList6 = arrayList;
                            C0046e c0046e8 = (C0046e) arrayList.get(i11);
                            B b13 = b5;
                            i13 = c0046e8.f652b;
                            Integer[] numArr5 = numArr;
                            i14 = c0046e8.f653c;
                            if (i13 == i14 && AbstractC0049h.c(iIntValue, iIntValue2, i13, i14)) {
                                B b14 = (B) c0046e8.f651a;
                                bC = bC != null ? bC.c(b14) : b14;
                            }
                            i11++;
                            arrayList = arrayList6;
                            b5 = b13;
                            numArr = numArr5;
                        }
                        arrayList2 = arrayList;
                        b6 = b5;
                        numArr3 = numArr;
                        i12 = 1;
                        if (bC != null) {
                            h4.b(bC, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i10 += i12;
                    arrayList = arrayList2;
                    b5 = b6;
                    numArr = numArr3;
                }
            } else if (!arrayList.isEmpty()) {
                B b15 = (B) ((C0046e) arrayList.get(0)).f651a;
                h4.b(b5 != null ? b5.c(b15) : b15, Integer.valueOf(((C0046e) arrayList.get(0)).f652b), Integer.valueOf(((C0046e) arrayList.get(0)).f653c));
            }
            size5 = list4.size();
            z4 = false;
            while (i15 < size5) {
                C0046e c0046e9 = (C0046e) list4.get(i15);
                i21 = c0046e9.f652b;
                if (i21 < 0 && i21 < spannableString.length() && (i22 = c0046e9.f653c) > i21 && i22 <= spannableString.length()) {
                    B b16 = (B) c0046e9.f651a;
                    O0.a aVar3 = b16.f591i;
                    int i36 = c0046e9.f652b;
                    int i37 = c0046e9.f653c;
                    if (aVar3 != null) {
                        spannableString.setSpan(new G0.a(aVar3.f2682a, 0), i36, i37, 33);
                    }
                    O0.l lVar2 = b16.f583a;
                    p000a.a.x0(spannableString, lVar2.b(), i36, i37);
                    AbstractC0514p abstractC0514pC = lVar2.c();
                    float fA2 = lVar2.a();
                    if (abstractC0514pC != null) {
                        if (abstractC0514pC instanceof S) {
                            p000a.a.x0(spannableString, ((S) abstractC0514pC).f7255e, i36, i37);
                        } else {
                            spannableString.setSpan(new N0.b((N) abstractC0514pC, fA2), i36, i37, 33);
                        }
                    }
                    O0.h hVar = b16.f595m;
                    if (hVar != null) {
                        int i38 = hVar.f2699a;
                        spannableString.setSpan(new G0.j((i38 | 1) == i38, (i38 | 2) == i38), i36, i37, 33);
                    }
                    p000a.a.y0(spannableString, b16.f584b, bVar6, i36, i37);
                    String str3 = b16.f589g;
                    if (str3 != null) {
                        G0.b bVar7 = new G0.b(0, str3);
                        i23 = 33;
                        spannableString.setSpan(bVar7, i36, i37, 33);
                    } else {
                        i23 = 33;
                    }
                    O0.m mVar2 = b16.f592j;
                    if (mVar2 != null) {
                        spannableString.setSpan(new ScaleXSpan(mVar2.f2705a), i36, i37, i23);
                        spannableString.setSpan(new G0.a(mVar2.f2706b, 1), i36, i37, i23);
                    }
                    K0.b bVar8 = b16.f593k;
                    if (bVar8 != null) {
                        spannableString.setSpan(M0.a.f2527a.a(bVar8), i36, i37, i23);
                    }
                    long j13 = b16.f594l;
                    if (j13 != 16) {
                        spannableString.setSpan(new BackgroundColorSpan(AbstractC0514p.F(j13)), i36, i37, 33);
                    }
                    O o4 = b16.f596n;
                    if (o4 != null) {
                        int iF = AbstractC0514p.F(o4.f7236a);
                        long j14 = o4.f7237b;
                        float fD = p005b0.c.d(j14);
                        float fE = p005b0.c.e(j14);
                        float f5 = o4.f7238c;
                        G0.i iVar = new G0.i(fD, fE, f5 == 0.0f ? Float.MIN_VALUE : f5, iF);
                        i24 = 33;
                        spannableString.setSpan(iVar, i36, i37, 33);
                    } else {
                        i24 = 33;
                    }
                    p015e0.c cVar3 = b16.f597o;
                    if (cVar3 != null) {
                        spannableString.setSpan(new N0.a(cVar3), i36, i37, i24);
                    }
                    if (P0.n.a(m.b(b16.f590h), 4294967296L) || P0.n.a(m.b(b16.f590h), 8589934592L)) {
                        z4 = true;
                    }
                }
            }
            if (z4) {
                size6 = list4.size();
                i17 = 0;
                while (i17 < size6) {
                    C0046e c0046e10 = (C0046e) list4.get(i17);
                    i18 = c0046e10.f652b;
                    B b17 = (B) c0046e10.f651a;
                    if (i18 < 0 && i18 < spannableString.length() && (i20 = c0046e10.f653c) > i18) {
                        if (i20 > spannableString.length()) {
                            i19 = 1;
                        } else {
                            long j15 = b17.f590h;
                            long jB5 = m.b(j15);
                            Object fVar2 = P0.n.a(jB5, 4294967296L) ? new G0.f(bVar6.c0(j15)) : P0.n.a(jB5, 8589934592L) ? new G0.e(m.c(j15)) : null;
                            if (fVar2 != null) {
                                spannableString.setSpan(fVar2, i18, i20, 33);
                            }
                        }
                        i17 += i19;
                    }
                    i17 += i19;
                }
            }
            r5 = spannableString;
            if (list3.size() > 0) {
                c0046e = (C0046e) list3.get(0);
                if (c0046e.f651a == null) {
                    throw new ClassCastException();
                }
                while (i16 < r3) {
                    spannableString.removeSpan((r) obj5);
                }
                throw null;
            }
        }
        this.f2500k = r5;
        this.f2501l = new n(r5, this.f2499j, this.f2504o);
    }

    @Override // D0.s
    public final float a() {
        n nVar = this.f2501l;
        if (!Float.isNaN(nVar.f799e)) {
            return nVar.f799e;
        }
        TextPaint textPaint = nVar.f796b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = nVar.f795a;
        lineInstance.setText(new E0.k(charSequence, charSequence.length()));
        PriorityQueue<p064q2.i> priorityQueue = new PriorityQueue(10, new E0.o(0));
        int i4 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new p064q2.i(Integer.valueOf(i4), Integer.valueOf(next)));
            } else {
                p064q2.i iVar = (p064q2.i) priorityQueue.peek();
                if (iVar != null && ((Number) iVar.f10129e).intValue() - ((Number) iVar.f10128d).intValue() < next - i4) {
                    priorityQueue.poll();
                    priorityQueue.add(new p064q2.i(Integer.valueOf(i4), Integer.valueOf(next)));
                }
            }
            i4 = next;
        }
        float fMax = 0.0f;
        for (p064q2.i iVar2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) iVar2.f10128d).intValue(), ((Number) iVar2.f10129e).intValue(), textPaint));
        }
        nVar.f799e = fMax;
        return fMax;
    }

    @Override // D0.s
    public final boolean b() {
        C0091h c0091h = this.f2502m;
        if (!(c0091h != null ? c0091h.r() : false)) {
            if (this.f2503n) {
                return false;
            }
            w wVar = this.f2494e.f631c;
            G g4 = j.f2520a;
            G g5 = j.f2520a;
            X0 x0L = (X0) g5.f30e;
            if (x0L == null) {
                if (p047m1.h.c()) {
                    x0L = g5.l();
                    g5.f30e = x0L;
                } else {
                    x0L = k.f2521a;
                }
            }
            if (!((Boolean) x0L.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // D0.s
    public final float c() {
        return this.f2501l.b();
    }
}
