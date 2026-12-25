package p067r2;

import B.j;
import B0.n;
import C.Q;
import D2.e;
import E2.l;
import J.C0127p;
import J.C0133s0;
import N2.v;
import R.f;
import S.c;
import android.view.View;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.R;
import f3.q;
import f3.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p000a.a;
import p028h1.InterfaceC0598h;
import p043l1.g;
import p065r.T;
import p076u.i;
import p079u2.d;
import p080v.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v17 ??, still in use, count: 1, list:
          (r1v17 ?? I:java.lang.Object) from 0x03a9: INVOKE (r0v1 ?? I:J.p), (r1v17 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v17 ??, still in use, count: 1, list:
          (r1v17 ?? I:java.lang.Object) from 0x03a9: INVOKE (r0v1 ?? I:J.p), (r1v17 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r44v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static final void b(i iVar, Object obj, int i4, Object obj2, C0127p c0127p, int i5) {
        int i6;
        c0127p.X(1439843069);
        if ((i5 & 6) == 0) {
            i6 = (c0127p.g(iVar) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0127p.g(obj) ? 32 : 16;
        }
        if ((i5 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.e(i4) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= c0127p.g(obj2) ? 2048 : 1024;
        }
        if ((i6 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            ((c) obj).e(obj2, f.b(980966366, new Q(i4, obj2, iVar), c0127p), c0127p, 48);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new w(iVar, obj, i4, obj2, i5);
        }
    }

    public static final void c(Encoder encoder) {
        l.e("<this>", encoder);
        if ((encoder instanceof r ? (r) encoder : null) != null) {
            return;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + E2.x.a(encoder.getClass()));
    }

    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0012, code lost:
    
        if (r2 == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int d(boolean r2, int r3, int r4, int r5) {
        /*
            r0 = 0
            if (r4 < r5) goto L9
            if (r2 == 0) goto L6
            goto L26
        L6:
            int r0 = r5 - r4
            goto L26
        L9:
            if (r2 != 0) goto Le
            if (r4 > r3) goto L18
            goto L12
        Le:
            int r1 = r5 - r4
            if (r1 <= r3) goto L18
        L12:
            if (r2 == 0) goto L15
            goto L16
        L15:
            int r3 = r3 - r4
        L16:
            r0 = r3
            goto L26
        L18:
            if (r2 == 0) goto L1d
            if (r4 > r3) goto L24
            goto L21
        L1d:
            int r1 = r5 - r4
            if (r1 <= r3) goto L24
        L21:
            if (r2 != 0) goto L15
            goto L16
        L24:
            if (r2 != 0) goto L6
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p067r2.x.d(boolean, int, int, int):int");
    }

    public static final q e(Decoder decoder) {
        l.e("<this>", decoder);
        q qVar = decoder instanceof q ? (q) decoder : null;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + E2.x.a(decoder.getClass()));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x007c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [r2.t] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean f(ArrayList arrayList) {
        ?? arrayList2;
        long j4;
        if (arrayList.size() < 2) {
            return true;
        }
        if (arrayList.size() == 0 || arrayList.size() == 1) {
            arrayList2 = t.f10570d;
        } else {
            arrayList2 = new ArrayList();
            Object obj = arrayList.get(0);
            int iT = m.t(arrayList);
            int i4 = 0;
            while (i4 < iT) {
                i4++;
                Object obj2 = arrayList.get(i4);
                n nVar = (n) obj2;
                n nVar2 = (n) obj;
                arrayList2.add(new p005b0.c(a.P(Math.abs(p005b0.c.d(nVar2.e().a()) - p005b0.c.d(nVar.e().a())), Math.abs(p005b0.c.e(nVar2.e().a()) - p005b0.c.e(nVar.e().a())))));
                obj = obj2;
            }
        }
        if (arrayList2.size() == 1) {
            j4 = ((p005b0.c) l.H(arrayList2)).f7060a;
        } else {
            if (arrayList2.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objH = l.H(arrayList2);
            int iT2 = m.t(arrayList2);
            if (1 <= iT2) {
                int i5 = 1;
                while (true) {
                    objH = new p005b0.c(p005b0.c.h(((p005b0.c) objH).f7060a, ((p005b0.c) arrayList2.get(i5)).f7060a));
                    if (i5 == iT2) {
                        break;
                    }
                    i5++;
                }
            }
            j4 = ((p005b0.c) objH).f7060a;
        }
        return p005b0.c.e(j4) < p005b0.c.d(j4);
    }

    public static final void g(long j4, T t4) {
        if (t4 == T.f10318d) {
            if (P0.a.g(j4) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
            }
        } else if (P0.a.h(j4) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static final Object h(InterfaceC0598h interfaceC0598h, e eVar, d dVar) {
        return interfaceC0598h.a(new g(eVar, null), dVar);
    }

    public static h3.q i(String str) {
        l.e("<this>", str);
        Matcher matcher = h3.q.f8271c.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }
        String strGroup = matcher.group(1);
        l.d("typeSubtype.group(1)", strGroup);
        Locale locale = Locale.US;
        l.d("US", locale);
        l.d("this as java.lang.String).toLowerCase(locale)", strGroup.toLowerCase(locale));
        String strGroup2 = matcher.group(2);
        l.d("typeSubtype.group(2)", strGroup2);
        l.d("this as java.lang.String).toLowerCase(locale)", strGroup2.toLowerCase(locale));
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = h3.q.f8272d.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                StringBuilder sb = new StringBuilder("Parameter is not formatted correctly: \"");
                String strSubstring = str.substring(iEnd);
                l.d("this as java.lang.String).substring(startIndex)", strSubstring);
                sb.append(strSubstring);
                sb.append("\" for: \"");
                throw new IllegalArgumentException(j.m(sb, str, '\"').toString());
            }
            String strGroup3 = matcher2.group(1);
            if (strGroup3 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup4 = matcher2.group(2);
                if (strGroup4 == null) {
                    strGroup4 = matcher2.group(3);
                } else if (v.s0(strGroup4, false, "'") && v.l0(strGroup4, false, "'") && strGroup4.length() > 2) {
                    strGroup4 = strGroup4.substring(1, strGroup4.length() - 1);
                    l.d("this as java.lang.String…ing(startIndex, endIndex)", strGroup4);
                }
                arrayList.add(strGroup3);
                arrayList.add(strGroup4);
                iEnd = matcher2.end();
            }
        }
        return new h3.q(str, (String[]) arrayList.toArray(new String[0]));
    }

    public static final p024g1.a j(View view) {
        p024g1.a aVar = (p024g1.a) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (aVar != null) {
            return aVar;
        }
        p024g1.a aVar2 = new p024g1.a();
        view.setTag(R.id.pooling_container_listener_holder_tag, aVar2);
        return aVar2;
    }

    public static final int k(int i4, int i5, int i6) {
        if (i6 > 0) {
            if (i4 >= i5) {
                return i5;
            }
            int i7 = i5 % i6;
            if (i7 < 0) {
                i7 += i6;
            }
            int i8 = i4 % i6;
            if (i8 < 0) {
                i8 += i6;
            }
            int i9 = (i7 - i8) % i6;
            if (i9 < 0) {
                i9 += i6;
            }
            return i5 - i9;
        }
        if (i6 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i4 <= i5) {
            return i5;
        }
        int i10 = -i6;
        int i11 = i4 % i10;
        if (i11 < 0) {
            i11 += i10;
        }
        int i12 = i5 % i10;
        if (i12 < 0) {
            i12 += i10;
        }
        int i13 = (i11 - i12) % i10;
        if (i13 < 0) {
            i13 += i10;
        }
        return i5 + i13;
    }

    public static Object l(Object obj, Map map) {
        l.e("<this>", map);
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static LinkedHashMap m(p064q2.i... iVarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(n(iVarArr.length));
        q(linkedHashMap, iVarArr);
        return linkedHashMap;
    }

    public static int n(int i4) {
        if (i4 < 0) {
            return i4;
        }
        if (i4 < 3) {
            return i4 + 1;
        }
        return i4 < 1073741824 ? (int) ((i4 / 0.75f) + 1.0f) : Log.LOG_LEVEL_OFF;
    }

    public static Map o(p064q2.i... iVarArr) {
        if (iVarArr.length <= 0) {
            return u.f10571d;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(n(iVarArr.length));
        q(linkedHashMap, iVarArr);
        return linkedHashMap;
    }

    public static final boolean p(String str) {
        l.e("method", str);
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static final void q(HashMap map, p064q2.i[] iVarArr) {
        for (p064q2.i iVar : iVarArr) {
            map.put(iVar.f10128d, iVar.f10129e);
        }
    }

    public static Map r(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return u.f10571d;
        }
        if (size == 1) {
            p064q2.i iVar = (p064q2.i) arrayList.get(0);
            l.e("pair", iVar);
            Map mapSingletonMap = Collections.singletonMap(iVar.f10128d, iVar.f10129e);
            l.d("singletonMap(...)", mapSingletonMap);
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(n(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p064q2.i iVar2 = (p064q2.i) it.next();
            linkedHashMap.put(iVar2.f10128d, iVar2.f10129e);
        }
        return linkedHashMap;
    }

    public static Map s(Map map) {
        l.e("<this>", map);
        int size = map.size();
        if (size != 0) {
            return size != 1 ? t(map) : u(map);
        }
        return u.f10571d;
    }

    public static LinkedHashMap t(Map map) {
        l.e("<this>", map);
        return new LinkedHashMap(map);
    }

    public static final Map u(Map map) {
        l.e("<this>", map);
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        l.d("with(...)", mapSingletonMap);
        return mapSingletonMap;
    }
}
