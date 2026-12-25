package p018f;

import A.G;
import B0.j;
import B0.k;
import C.C0028l;
import D2.c;
import D2.e;
import E2.l;
import E2.w;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import N2.o;
import N2.v;
import V.d;
import V.i;
import V.n;
import V.q;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.ui.draw.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.RendererCapabilities;
import com.ar.music.app.R;
import h3.t;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import p009c0.AbstractC0514p;
import p009c0.C0505g;
import p009c0.C0510l;
import p009c0.C0515q;
import p009c0.C0518u;
import p013d1.r;
import p028h1.C0595e;
import p028h1.C0597g;
import p028h1.C0601k;
import p031i0.AbstractC0617b;
import p031i0.C0619d;
import p031i0.C0620e;
import p031i0.F;
import p031i0.I;
import p031i0.J;
import p041l.s;
import p054o0.C;
import p057p.X;
import p057p.Y;
import p064q2.y;
import p065r.S;
import p069s0.InterfaceC0761j;
import p071s2.g;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;
import p079u2.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final void a(p027h0.b bVar, String str, q qVar, d dVar, InterfaceC0761j interfaceC0761j, float f4, C0510l c0510l, C0127p c0127p, int i4) {
        int i5;
        d dVar2;
        C0510l c0510l2;
        float f5;
        c0127p.X(1142754848);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(bVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        int i6 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i6 |= c0127p.g(interfaceC0761j) ? 16384 : 8192;
        }
        int i7 = i6 | 1769472;
        if ((599187 & i7) == 599186 && c0127p.C()) {
            c0127p.Q();
            dVar2 = dVar;
            f5 = f4;
            c0510l2 = c0510l;
        } else {
            i iVar = V.b.f3665h;
            q qVarA = n.f3688a;
            if (str != null) {
                c0127p.V(1040258775);
                boolean z3 = (i7 & 112) == 32;
                Object objL = c0127p.L();
                if (z3 || objL == C0119l.f2024a) {
                    objL = new k(str, 3);
                    c0127p.f0(objL);
                }
                qVarA = j.a(qVarA, (c) objL);
                c0127p.q(false);
            } else {
                c0127p.V(1040398089);
                c0127p.q(false);
            }
            q qVarD = a.d(G2.a.o(qVar.c(qVarA)), bVar, iVar, interfaceC0761j, 1.0f, null, 2);
            X x3 = X.f9812a;
            int i8 = c0127p.f2059P;
            q qVarD2 = V.a.d(c0127p, qVarD);
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, x3);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0103d.V(C0811j.f11349d, c0127p, qVarD2);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !l.a(c0127p.L(), Integer.valueOf(i8))) {
                p046m0.a.h(i8, c0127p, i8, c0809h);
            }
            c0127p.q(true);
            dVar2 = iVar;
            c0510l2 = null;
            f5 = 1.0f;
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new Y(bVar, str, qVar, dVar2, interfaceC0761j, f5, c0510l2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public static final Object b(List list, C0601k c0601k, w2.c cVar) throws Throwable {
        C0595e c0595e;
        List list2;
        w wVar;
        Iterator it;
        Throwable th;
        c cVar2;
        if (cVar instanceof C0595e) {
            c0595e = (C0595e) cVar;
            int i4 = c0595e.f8098g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0595e.f8098g = i4 - Integer.MIN_VALUE;
            } else {
                c0595e = new C0595e(cVar);
            }
        } else {
            c0595e = new C0595e(cVar);
        }
        Object obj = c0595e.f8097f;
        Object obj2 = p083v2.a.f12117d;
        int i5 = c0595e.f8098g;
        if (i5 != 0) {
            if (i5 == 1) {
                list2 = (List) c0595e.f8095d;
                p064q2.a.e(obj);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c0595e.f8096e;
                wVar = (w) c0595e.f8095d;
                try {
                    p064q2.a.e(obj);
                } catch (Throwable th2) {
                    Object obj3 = wVar.f881d;
                    if (obj3 == null) {
                        wVar.f881d = th2;
                    } else {
                        p064q2.a.a((Throwable) obj3, th2);
                    }
                }
            }
            while (it.hasNext()) {
                cVar2 = (c) it.next();
                c0595e.f8095d = wVar;
                c0595e.f8096e = it;
                c0595e.f8098g = 2;
                if (cVar2.invoke(c0595e) == obj2) {
                    return obj2;
                }
            }
            th = (Throwable) wVar.f881d;
            if (th == null) {
                return y.f10150a;
            }
            throw th;
        }
        p064q2.a.e(obj);
        ArrayList arrayList = new ArrayList();
        C0597g c0597g = new C0597g(list, arrayList, null);
        c0595e.f8095d = arrayList;
        c0595e.f8098g = 1;
        if (c0601k.a(c0597g, c0595e) == obj2) {
            return obj2;
        }
        list2 = arrayList;
        wVar = new w();
        it = list2.iterator();
        while (it.hasNext()) {
            cVar2 = (c) it.next();
            c0595e.f8095d = wVar;
            c0595e.f8096e = it;
            c0595e.f8098g = 2;
            if (cVar2.invoke(c0595e) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) wVar.f881d;
        if (th == null) {
            return y.f10150a;
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[LOOP:0: B:22:0x0062->B:26:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x004c A[EDGE_INSN: B:31:0x004c->B:18:0x004c BREAK  A[LOOP:0: B:22:0x0062->B:26:0x006f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0056 -> B:21:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(p054o0.A r7, w2.a r8) {
        /*
            boolean r0 = r8 instanceof p065r.Q
            if (r0 == 0) goto L13
            r0 = r8
            r.Q r0 = (p065r.Q) r0
            int r1 = r0.f10293f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10293f = r1
            goto L18
        L13:
            r.Q r0 = new r.Q
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f10292e
            v2.a r1 = p083v2.a.f12117d
            int r2 = r0.f10293f
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            o0.A r7 = r0.f10291d
            p064q2.a.e(r8)
            goto L59
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            p064q2.a.e(r8)
            o0.C r8 = r7.f9434h
            o0.i r8 = r8.f9442v
            java.lang.Object r8 = r8.f9470a
            int r2 = r8.size()
            r5 = r4
        L40:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            o0.s r6 = (p054o0.s) r6
            boolean r6 = r6.f9491d
            if (r6 == 0) goto L72
        L4c:
            o0.j r8 = p054o0.j.f9475f
            r0.f10291d = r7
            r0.f10293f = r3
            java.lang.Object r8 = r7.c(r8, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            o0.i r8 = (p054o0.i) r8
            java.lang.Object r8 = r8.f9470a
            int r2 = r8.size()
            r5 = r4
        L62:
            if (r5 >= r2) goto L75
            java.lang.Object r6 = r8.get(r5)
            o0.s r6 = (p054o0.s) r6
            boolean r6 = r6.f9491d
            if (r6 == 0) goto L6f
            goto L4c
        L6f:
            int r5 = r5 + 1
            goto L62
        L72:
            int r5 = r5 + 1
            goto L40
        L75:
            q2.y r7 = p064q2.y.f10150a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p018f.b.c(o0.A, w2.a):java.lang.Object");
    }

    public static final Object d(C c4, e eVar, p079u2.d dVar) {
        Object objI0 = c4.I0(new S(dVar.getContext(), eVar, null), dVar);
        return objI0 == p083v2.a.f12117d ? objI0 : y.f10150a;
    }

    public static g e(g gVar) {
        p071s2.e eVar = gVar.f10732d;
        eVar.b();
        return eVar.f10724l > 0 ? gVar : g.f10731e;
    }

    public static final boolean f(int i4, int i5) {
        return i4 == i5;
    }

    public static final int g(int i4, Object obj, p076u.i iVar) {
        int iB;
        return (obj == null || iVar.c() == 0 || (i4 < iVar.c() && obj.equals(iVar.d(i4))) || (iB = iVar.f10986d.b(obj)) == -1) ? i4 : iB;
    }

    public static t h(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return t.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return t.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return t.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return t.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return t.SPDY_3;
        }
        if (str.equals("quic")) {
            return t.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public static p079u2.g i(p079u2.g gVar, h hVar) {
        l.e("key", hVar);
        if (l.a(gVar.getKey(), hVar)) {
            return gVar;
        }
        return null;
    }

    public static final int j(Cursor cursor, String str) {
        String string;
        l.e("c", cursor);
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            l.d("c.columnNames", columnNames);
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "");
            int i4 = 0;
            for (String str2 : columnNames) {
                i4++;
                if (i4 > 1) {
                    sb.append((CharSequence) ", ");
                }
                E1.b.s(sb, str2, null);
            }
            sb.append((CharSequence) "");
            string = sb.toString();
            l.d("toString(...)", string);
        } catch (Exception e4) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e4);
            string = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + string);
    }

    public static p079u2.i k(p079u2.g gVar, h hVar) {
        l.e("key", hVar);
        return l.a(gVar.getKey(), hVar) ? p079u2.j.f11434d : gVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0231  */
    /* JADX WARN: Code duplicated, block: B:102:0x0236  */
    /* JADX WARN: Code duplicated, block: B:104:0x023a A[LOOP:2: B:101:0x0234->B:104:0x023a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:114:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:116:0x0301  */
    /* JADX WARN: Code duplicated, block: B:121:0x030d  */
    /* JADX WARN: Code duplicated, block: B:125:0x036e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0371  */
    /* JADX WARN: Code duplicated, block: B:129:0x037e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0394  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:137:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:139:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:141:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:144:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:146:0x03de  */
    /* JADX WARN: Code duplicated, block: B:149:0x0405  */
    /* JADX WARN: Code duplicated, block: B:150:0x0409  */
    /* JADX WARN: Code duplicated, block: B:153:0x041a  */
    /* JADX WARN: Code duplicated, block: B:155:0x041d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0423  */
    /* JADX WARN: Code duplicated, block: B:159:0x0426  */
    /* JADX WARN: Code duplicated, block: B:160:0x042a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0436  */
    /* JADX WARN: Code duplicated, block: B:164:0x043b  */
    /* JADX WARN: Code duplicated, block: B:167:0x044b  */
    /* JADX WARN: Code duplicated, block: B:169:0x044e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0451  */
    /* JADX WARN: Code duplicated, block: B:171:0x0454  */
    /* JADX WARN: Code duplicated, block: B:174:0x049c  */
    /* JADX WARN: Code duplicated, block: B:175:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:179:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:181:0x04bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:183:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:188:0x04de  */
    /* JADX WARN: Code duplicated, block: B:190:0x04e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:191:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:195:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:196:0x0501  */
    /* JADX WARN: Code duplicated, block: B:199:0x0507  */
    /* JADX WARN: Code duplicated, block: B:204:0x0532  */
    /* JADX WARN: Code duplicated, block: B:207:0x0546  */
    /* JADX WARN: Code duplicated, block: B:209:0x0561  */
    /* JADX WARN: Code duplicated, block: B:211:0x0565  */
    /* JADX WARN: Code duplicated, block: B:214:0x0575  */
    /* JADX WARN: Code duplicated, block: B:216:0x057a  */
    /* JADX WARN: Code duplicated, block: B:219:0x0586  */
    /* JADX WARN: Code duplicated, block: B:255:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x038d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x052a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0523 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x05a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0207  */
    /* JADX WARN: Code duplicated, block: B:95:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0214  */
    /* JADX WARN: Code duplicated, block: B:98:0x0227  */
    public static final p027h0.b l(C0127p c0127p) {
        TypedValue typedValue;
        long jC;
        long j4;
        int i4;
        int i5;
        C0620e c0620e;
        int i6;
        int i7;
        XmlResourceParser xmlResourceParser;
        int eventType;
        C0620e c0620e2;
        Resources resources;
        int i8;
        XmlResourceParser xmlResourceParser2;
        p095z0.c cVar;
        p095z0.b bVar;
        String name;
        C0620e c0620e3;
        Resources resources2;
        int i9;
        int i10;
        int iHashCode;
        List listT;
        G g4;
        String string;
        String str;
        String string2;
        List list;
        TypedArray typedArrayE;
        String string3;
        String str2;
        String string4;
        List list2;
        N1.h hVarA;
        float fA;
        int i11;
        int i12;
        int i13;
        int i14;
        float fA2;
        N1.h hVarA2;
        float fA3;
        float fA4;
        float fA5;
        float fA6;
        float fA7;
        int i15;
        Shader shader;
        AbstractC0514p s3;
        Shader shader2;
        AbstractC0514p s4;
        int i16;
        float fA8;
        float f4;
        float f5;
        float fA9;
        float fA10;
        float fA11;
        float fA12;
        String string5;
        String str3;
        int i17;
        int i18;
        int i19;
        ColorStateList colorStateListA;
        int next;
        int i20 = 2;
        int i21 = 1;
        Context context = (Context) c0127p.l(AndroidCompositionLocals_androidKt.f5871b);
        c0127p.l(AndroidCompositionLocals_androidKt.f5870a);
        Resources resources3 = context.getResources();
        p095z0.d dVar = (p095z0.d) c0127p.l(AndroidCompositionLocals_androidKt.f5873d);
        synchronized (dVar) {
            typedValue = (TypedValue) dVar.f12720a.f(R.drawable.ar_icon);
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources3.getValue(R.drawable.ar_icon, typedValue, true);
                s sVar = dVar.f12720a;
                int iD = sVar.d(R.drawable.ar_icon);
                Object[] objArr = sVar.f8780c;
                Object obj = objArr[iD];
                sVar.f8779b[iD] = R.drawable.ar_icon;
                objArr[iD] = typedValue;
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !o.z0(".xml", charSequence)) {
            c0127p.V(-802884675);
            boolean zG = c0127p.g(context.getTheme()) | c0127p.g(charSequence) | c0127p.e(R.drawable.ar_icon);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                try {
                    Drawable drawable = resources3.getDrawable(R.drawable.ar_icon, null);
                    l.c("null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable", drawable);
                    objL = new C0505g(((BitmapDrawable) drawable).getBitmap());
                    c0127p.f0(objL);
                } catch (Exception e4) {
                    throw new B1.c("Error attempting to load resource: " + ((Object) charSequence), e4);
                }
            }
            C0505g c0505g = (C0505g) objL;
            p027h0.a aVar = new p027h0.a(c0505g, 0L, p3.d.f(c0505g.f7270a.getWidth(), c0505g.f7270a.getHeight()));
            c0127p.q(false);
            return aVar;
        }
        c0127p.V(-803040357);
        Resources.Theme theme = context.getTheme();
        int i22 = typedValue.changingConfigurations;
        p095z0.c cVar2 = (p095z0.c) c0127p.l(AndroidCompositionLocals_androidKt.f5872c);
        p095z0.b bVar2 = new p095z0.b(theme);
        WeakReference weakReference = (WeakReference) cVar2.f12719a.get(bVar2);
        p095z0.a aVar2 = weakReference != null ? (p095z0.a) weakReference.get() : null;
        if (aVar2 == null) {
            XmlResourceParser xml = resources3.getXml(R.drawable.ar_icon);
            int next2 = xml.next();
            while (next2 != 2 && next2 != 1) {
                next2 = xml.next();
            }
            if (next2 != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (!l.a(xml.getName(), "vector")) {
                throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
            }
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            p034j0.a aVar3 = new p034j0.a(xml);
            TypedArray typedArrayE2 = W0.b.e(resources3, theme, attributeSetAsAttributeSet, p034j0.b.f8590a);
            aVar3.b(typedArrayE2.getChangingConfigurations());
            boolean z3 = !W0.b.b(xml, "autoMirrored") ? false : typedArrayE2.getBoolean(5, false);
            aVar3.b(typedArrayE2.getChangingConfigurations());
            float fA13 = aVar3.a(typedArrayE2, "viewportWidth", 7, 0.0f);
            float fA14 = aVar3.a(typedArrayE2, "viewportHeight", 8, 0.0f);
            if (fA13 <= 0.0f) {
                throw new XmlPullParserException(typedArrayE2.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
            }
            if (fA14 <= 0.0f) {
                throw new XmlPullParserException(typedArrayE2.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
            }
            float dimension = typedArrayE2.getDimension(3, 0.0f);
            aVar3.b(typedArrayE2.getChangingConfigurations());
            float dimension2 = typedArrayE2.getDimension(2, 0.0f);
            aVar3.b(typedArrayE2.getChangingConfigurations());
            if (typedArrayE2.hasValue(1)) {
                TypedValue typedValue2 = new TypedValue();
                typedArrayE2.getValue(1, typedValue2);
                if (typedValue2.type == 2) {
                    j4 = C0518u.f7299h;
                } else {
                    if (W0.b.b(xml, "tint")) {
                        TypedValue typedValue3 = new TypedValue();
                        typedArrayE2.getValue(1, typedValue3);
                        int i23 = typedValue3.type;
                        if (i23 == 2) {
                            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue3);
                        }
                        if (i23 < 28 || i23 > 31) {
                            Resources resources4 = typedArrayE2.getResources();
                            int resourceId = typedArrayE2.getResourceId(1, 0);
                            ThreadLocal threadLocal = W0.c.f5157a;
                            try {
                                XmlResourceParser xml2 = resources4.getXml(resourceId);
                                AttributeSet attributeSetAsAttributeSet2 = Xml.asAttributeSet(xml2);
                                do {
                                    next = xml2.next();
                                    if (next == 2) {
                                        break;
                                    }
                                } while (next != 1);
                                if (next != 2) {
                                    throw new XmlPullParserException("No start tag found");
                                }
                                colorStateListA = W0.c.a(resources4, xml2, attributeSetAsAttributeSet2, theme);
                            } catch (Exception e5) {
                                Log.e("CSLCompat", "Failed to inflate ColorStateList.", e5);
                                colorStateListA = null;
                            }
                        } else {
                            colorStateListA = ColorStateList.valueOf(typedValue3.data);
                        }
                    } else {
                        colorStateListA = null;
                    }
                    aVar3.b(typedArrayE2.getChangingConfigurations());
                    jC = colorStateListA != null ? AbstractC0514p.c(colorStateListA.getDefaultColor()) : C0518u.f7299h;
                }
                i4 = typedArrayE2.getInt(6, -1);
                aVar3.b(typedArrayE2.getChangingConfigurations());
                if (i4 == -1) {
                    i5 = 5;
                } else if (i4 != 3) {
                    i5 = 3;
                } else if (i4 == 5) {
                    i5 = 5;
                } else if (i4 != 9) {
                    switch (i4) {
                        case 14:
                            i5 = 13;
                            break;
                        case 15:
                            i5 = 14;
                            break;
                        case 16:
                            i5 = 12;
                            break;
                        default:
                            i5 = 5;
                            break;
                    }
                } else {
                    i5 = 9;
                }
                float f6 = dimension / resources3.getDisplayMetrics().density;
                float f7 = dimension2 / resources3.getDisplayMetrics().density;
                typedArrayE2.recycle();
                c0620e = new C0620e(null, f6, f7, fA13, fA14, j4, i5, z3, 1);
                i6 = 0;
                while (xml.getEventType() != i21) {
                    if (xml.getDepth() < i21) {
                        i7 = 3;
                        if (xml.getEventType() == 3) {
                            p095z0.c cVar3 = cVar2;
                            p095z0.b bVar3 = bVar2;
                            aVar2 = new p095z0.a(c0620e.b(), i22);
                            cVar3.f12719a.put(bVar3, new WeakReference(aVar2));
                        }
                    } else {
                        i7 = 3;
                    }
                    xmlResourceParser = aVar3.f8587a;
                    eventType = xmlResourceParser.getEventType();
                    if (eventType != i20) {
                        c0620e2 = c0620e;
                        resources = resources3;
                        i8 = i22;
                        xmlResourceParser2 = xml;
                        cVar = cVar2;
                        bVar = bVar2;
                        name = xmlResourceParser.getName();
                        if (name != null) {
                            iHashCode = name.hashCode();
                            listT = p067r2.t.f10570d;
                            g4 = aVar3.f8589c;
                            if (iHashCode != -1649314686) {
                                if (iHashCode != 3433509) {
                                    c0620e3 = c0620e2;
                                    resources2 = resources;
                                    if (name.equals("path")) {
                                        typedArrayE = W0.b.e(resources2, theme, attributeSetAsAttributeSet, p034j0.b.f8592c);
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        if (W0.b.b(xmlResourceParser, "pathData")) {
                                            throw new IllegalArgumentException("No path data available");
                                        }
                                        string3 = typedArrayE.getString(0);
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        if (string3 == null) {
                                            str2 = "";
                                        } else {
                                            str2 = string3;
                                        }
                                        string4 = typedArrayE.getString(2);
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        if (string4 == null) {
                                            int i24 = p031i0.G.f8411a;
                                        } else {
                                            listT = G.t(g4, string4);
                                        }
                                        list2 = listT;
                                        hVarA = W0.b.a(typedArrayE, aVar3.f8587a, theme, "fillColor", 1);
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        fA = aVar3.a(typedArrayE, "fillAlpha", 12, 1.0f);
                                        if (W0.b.b(aVar3.f8587a, "strokeLineCap")) {
                                            i11 = typedArrayE.getInt(8, -1);
                                        } else {
                                            i11 = -1;
                                        }
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        if (i11 != 0) {
                                            if (i11 != 1) {
                                                i10 = 2;
                                                if (i11 != 2) {
                                                    i12 = 2;
                                                }
                                            } else {
                                                i10 = 2;
                                                i12 = 1;
                                            }
                                            if (W0.b.b(aVar3.f8587a, "strokeLineJoin")) {
                                                i13 = typedArrayE.getInt(9, -1);
                                            } else {
                                                i13 = -1;
                                            }
                                            aVar3.b(typedArrayE.getChangingConfigurations());
                                            if (i13 != 0) {
                                                i14 = 0;
                                            } else if (i13 != 1) {
                                                i14 = i10;
                                            } else {
                                                i14 = 1;
                                            }
                                            fA2 = aVar3.a(typedArrayE, "strokeMiterLimit", 10, 1.0f);
                                            hVarA2 = W0.b.a(typedArrayE, aVar3.f8587a, theme, "strokeColor", 3);
                                            aVar3.b(typedArrayE.getChangingConfigurations());
                                            fA3 = aVar3.a(typedArrayE, "strokeAlpha", 11, 1.0f);
                                            fA4 = aVar3.a(typedArrayE, "strokeWidth", 4, 1.0f);
                                            fA5 = aVar3.a(typedArrayE, "trimPathEnd", 6, 1.0f);
                                            fA6 = aVar3.a(typedArrayE, "trimPathOffset", 7, 0.0f);
                                            fA7 = aVar3.a(typedArrayE, "trimPathStart", 5, 0.0f);
                                            if (W0.b.b(aVar3.f8587a, "fillType")) {
                                                i15 = typedArrayE.getInt(13, 0);
                                            } else {
                                                i15 = 0;
                                            }
                                            aVar3.b(typedArrayE.getChangingConfigurations());
                                            typedArrayE.recycle();
                                            shader = (Shader) hVarA.f2612f;
                                            if (shader == null && hVarA.f2611e == 0) {
                                                s3 = null;
                                            } else if (shader != null) {
                                                s3 = new C0515q(shader);
                                            } else {
                                                s3 = new p009c0.S(AbstractC0514p.c(hVarA.f2611e));
                                            }
                                            shader2 = (Shader) hVarA2.f2612f;
                                            if (shader2 == null && hVarA2.f2611e == 0) {
                                                s4 = null;
                                            } else if (shader2 != null) {
                                                s4 = new C0515q(shader2);
                                            } else {
                                                s4 = new p009c0.S(AbstractC0514p.c(hVarA2.f2611e));
                                            }
                                            if (i15 == 0) {
                                                i16 = 0;
                                            } else {
                                                i16 = 1;
                                            }
                                            if (!c0620e3.f8478k) {
                                                r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                                throw null;
                                            }
                                            ArrayList arrayList = c0620e3.f8476i;
                                            ((C0619d) arrayList.get(arrayList.size() - 1)).f8467j.add(new J(str2, list2, i16, s3, fA, s4, fA3, fA4, i12, i14, fA2, fA7, fA5, fA6));
                                        } else {
                                            i10 = 2;
                                        }
                                        i12 = 0;
                                        if (W0.b.b(aVar3.f8587a, "strokeLineJoin")) {
                                            i13 = -1;
                                        } else {
                                            i13 = typedArrayE.getInt(9, -1);
                                        }
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        if (i13 != 0) {
                                            i14 = 0;
                                        } else if (i13 != 1) {
                                            i14 = i10;
                                        } else {
                                            i14 = 1;
                                        }
                                        fA2 = aVar3.a(typedArrayE, "strokeMiterLimit", 10, 1.0f);
                                        hVarA2 = W0.b.a(typedArrayE, aVar3.f8587a, theme, "strokeColor", 3);
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        fA3 = aVar3.a(typedArrayE, "strokeAlpha", 11, 1.0f);
                                        fA4 = aVar3.a(typedArrayE, "strokeWidth", 4, 1.0f);
                                        fA5 = aVar3.a(typedArrayE, "trimPathEnd", 6, 1.0f);
                                        fA6 = aVar3.a(typedArrayE, "trimPathOffset", 7, 0.0f);
                                        fA7 = aVar3.a(typedArrayE, "trimPathStart", 5, 0.0f);
                                        if (W0.b.b(aVar3.f8587a, "fillType")) {
                                            i15 = 0;
                                        } else {
                                            i15 = typedArrayE.getInt(13, 0);
                                        }
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        typedArrayE.recycle();
                                        shader = (Shader) hVarA.f2612f;
                                        if (shader == null) {
                                            s3 = null;
                                        } else if (shader != null) {
                                            s3 = new C0515q(shader);
                                        } else {
                                            s3 = new p009c0.S(AbstractC0514p.c(hVarA.f2611e));
                                        }
                                        shader2 = (Shader) hVarA2.f2612f;
                                        if (shader2 == null) {
                                            s4 = null;
                                        } else if (shader2 != null) {
                                            s4 = new C0515q(shader2);
                                        } else {
                                            s4 = new p009c0.S(AbstractC0514p.c(hVarA2.f2611e));
                                        }
                                        if (i15 == 0) {
                                            i16 = 0;
                                        } else {
                                            i16 = 1;
                                        }
                                        if (!c0620e3.f8478k) {
                                            r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                            throw null;
                                        }
                                        ArrayList arrayList2 = c0620e3.f8476i;
                                        ((C0619d) arrayList2.get(arrayList2.size() - 1)).f8467j.add(new J(str2, list2, i16, s3, fA, s4, fA3, fA4, i12, i14, fA2, fA7, fA5, fA6));
                                    }
                                } else if (iHashCode != 98629247 && name.equals("group")) {
                                    resources2 = resources;
                                    TypedArray typedArrayE3 = W0.b.e(resources2, theme, attributeSetAsAttributeSet, p034j0.b.f8591b);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    fA8 = aVar3.a(typedArrayE3, "rotation", 5, 0.0f);
                                    f4 = typedArrayE3.getFloat(1, 0.0f);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    f5 = typedArrayE3.getFloat(2, 0.0f);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    fA9 = aVar3.a(typedArrayE3, "scaleX", 3, 1.0f);
                                    fA10 = aVar3.a(typedArrayE3, "scaleY", 4, 1.0f);
                                    fA11 = aVar3.a(typedArrayE3, "translateX", 6, 0.0f);
                                    fA12 = aVar3.a(typedArrayE3, "translateY", 7, 0.0f);
                                    string5 = typedArrayE3.getString(0);
                                    aVar3.b(typedArrayE3.getChangingConfigurations());
                                    if (string5 == null) {
                                        str3 = "";
                                    } else {
                                        str3 = string5;
                                    }
                                    typedArrayE3.recycle();
                                    int i25 = p031i0.G.f8411a;
                                    c0620e3 = c0620e2;
                                    if (!c0620e3.f8478k) {
                                        r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                        throw null;
                                    }
                                    c0620e3.f8476i.add(new C0619d(str3, fA8, f4, f5, fA9, fA10, fA11, fA12, listT, 512));
                                } else {
                                    c0620e3 = c0620e2;
                                    resources2 = resources;
                                }
                                i9 = 1;
                                i10 = 2;
                            } else {
                                c0620e3 = c0620e2;
                                resources2 = resources;
                                i10 = 2;
                                if (!name.equals("clip-path")) {
                                    TypedArray typedArrayE4 = W0.b.e(resources2, theme, attributeSetAsAttributeSet, p034j0.b.f8593d);
                                    aVar3.b(typedArrayE4.getChangingConfigurations());
                                    string = typedArrayE4.getString(0);
                                    aVar3.b(typedArrayE4.getChangingConfigurations());
                                    if (string == null) {
                                        str = "";
                                    } else {
                                        str = string;
                                    }
                                    string2 = typedArrayE4.getString(1);
                                    aVar3.b(typedArrayE4.getChangingConfigurations());
                                    if (string2 == null) {
                                        int i26 = p031i0.G.f8411a;
                                    } else {
                                        listT = G.t(g4, string2);
                                    }
                                    list = listT;
                                    typedArrayE4.recycle();
                                    if (!c0620e3.f8478k) {
                                        r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                        throw null;
                                    }
                                    c0620e3.f8476i.add(new C0619d(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list, 512));
                                    i9 = 1;
                                    i6++;
                                }
                            }
                            i9 = 1;
                        } else {
                            c0620e3 = c0620e2;
                            resources2 = resources;
                            i9 = 1;
                            i10 = 2;
                        }
                    } else if (eventType != i7) {
                        c0620e3 = c0620e;
                        resources2 = resources3;
                        i8 = i22;
                        xmlResourceParser2 = xml;
                        cVar = cVar2;
                        bVar = bVar2;
                        i10 = i20;
                        i9 = 1;
                    } else if ("group".equals(xmlResourceParser.getName())) {
                        i17 = 1;
                        i18 = i6 + 1;
                        i19 = 0;
                        while (i19 < i18) {
                            if (!c0620e.f8478k) {
                                r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                throw null;
                            }
                            ArrayList arrayList3 = c0620e.f8476i;
                            C0619d c0619d = (C0619d) arrayList3.remove(arrayList3.size() - i17);
                            ((C0619d) arrayList3.get(arrayList3.size() - 1)).f8467j.add(new F(c0619d.f8458a, c0619d.f8459b, c0619d.f8460c, c0619d.f8461d, c0619d.f8462e, c0619d.f8463f, c0619d.f8464g, c0619d.f8465h, c0619d.f8466i, c0619d.f8467j));
                            i19++;
                            i17 = 1;
                            i18 = i18;
                            bVar2 = bVar2;
                            cVar2 = cVar2;
                            i22 = i22;
                            xml = xml;
                            c0620e = c0620e;
                            resources3 = resources3;
                            i20 = 2;
                        }
                        i8 = i22;
                        xmlResourceParser2 = xml;
                        cVar = cVar2;
                        bVar = bVar2;
                        i10 = i20;
                        i9 = i17;
                        resources2 = resources3;
                        i6 = 0;
                        c0620e3 = c0620e;
                    } else {
                        i8 = i22;
                        xmlResourceParser2 = xml;
                        cVar = cVar2;
                        bVar = bVar2;
                        i10 = i20;
                        c0620e3 = c0620e;
                        resources2 = resources3;
                        i9 = 1;
                    }
                    xmlResourceParser2.next();
                    resources3 = resources2;
                    c0620e = c0620e3;
                    cVar2 = cVar;
                    i22 = i8;
                    xml = xmlResourceParser2;
                    i21 = i9;
                    i20 = i10;
                    bVar2 = bVar;
                }
                p095z0.c cVar4 = cVar2;
                p095z0.b bVar4 = bVar2;
                aVar2 = new p095z0.a(c0620e.b(), i22);
                cVar4.f12719a.put(bVar4, new WeakReference(aVar2));
            } else {
                jC = C0518u.f7299h;
            }
            j4 = jC;
            i4 = typedArrayE2.getInt(6, -1);
            aVar3.b(typedArrayE2.getChangingConfigurations());
            if (i4 == -1) {
                i5 = 5;
            } else if (i4 != 3) {
                i5 = 3;
            } else if (i4 == 5) {
                i5 = 5;
            } else if (i4 != 9) {
                switch (i4) {
                    case 14:
                        i5 = 13;
                        break;
                    case 15:
                        i5 = 14;
                        break;
                    case 16:
                        i5 = 12;
                        break;
                    default:
                        i5 = 5;
                        break;
                }
            } else {
                i5 = 9;
            }
            float f8 = dimension / resources3.getDisplayMetrics().density;
            float f9 = dimension2 / resources3.getDisplayMetrics().density;
            typedArrayE2.recycle();
            c0620e = new C0620e(null, f8, f9, fA13, fA14, j4, i5, z3, 1);
            i6 = 0;
            while (xml.getEventType() != i21) {
                if (xml.getDepth() < i21) {
                    i7 = 3;
                    if (xml.getEventType() == 3) {
                        p095z0.c cVar5 = cVar2;
                        p095z0.b bVar5 = bVar2;
                        aVar2 = new p095z0.a(c0620e.b(), i22);
                        cVar5.f12719a.put(bVar5, new WeakReference(aVar2));
                    }
                } else {
                    i7 = 3;
                }
                xmlResourceParser = aVar3.f8587a;
                eventType = xmlResourceParser.getEventType();
                if (eventType != i20) {
                    c0620e2 = c0620e;
                    resources = resources3;
                    i8 = i22;
                    xmlResourceParser2 = xml;
                    cVar = cVar2;
                    bVar = bVar2;
                    name = xmlResourceParser.getName();
                    if (name != null) {
                        iHashCode = name.hashCode();
                        listT = p067r2.t.f10570d;
                        g4 = aVar3.f8589c;
                        if (iHashCode != -1649314686) {
                            if (iHashCode != 3433509) {
                                c0620e3 = c0620e2;
                                resources2 = resources;
                                if (name.equals("path")) {
                                    typedArrayE = W0.b.e(resources2, theme, attributeSetAsAttributeSet, p034j0.b.f8592c);
                                    aVar3.b(typedArrayE.getChangingConfigurations());
                                    if (W0.b.b(xmlResourceParser, "pathData")) {
                                        throw new IllegalArgumentException("No path data available");
                                    }
                                    string3 = typedArrayE.getString(0);
                                    aVar3.b(typedArrayE.getChangingConfigurations());
                                    if (string3 == null) {
                                        str2 = "";
                                    } else {
                                        str2 = string3;
                                    }
                                    string4 = typedArrayE.getString(2);
                                    aVar3.b(typedArrayE.getChangingConfigurations());
                                    if (string4 == null) {
                                        int i27 = p031i0.G.f8411a;
                                    } else {
                                        listT = G.t(g4, string4);
                                    }
                                    list2 = listT;
                                    hVarA = W0.b.a(typedArrayE, aVar3.f8587a, theme, "fillColor", 1);
                                    aVar3.b(typedArrayE.getChangingConfigurations());
                                    fA = aVar3.a(typedArrayE, "fillAlpha", 12, 1.0f);
                                    if (W0.b.b(aVar3.f8587a, "strokeLineCap")) {
                                        i11 = -1;
                                    } else {
                                        i11 = typedArrayE.getInt(8, -1);
                                    }
                                    aVar3.b(typedArrayE.getChangingConfigurations());
                                    if (i11 != 0) {
                                        if (i11 != 1) {
                                            i10 = 2;
                                            if (i11 != 2) {
                                                i12 = 2;
                                            }
                                        } else {
                                            i10 = 2;
                                            i12 = 1;
                                        }
                                        if (W0.b.b(aVar3.f8587a, "strokeLineJoin")) {
                                            i13 = -1;
                                        } else {
                                            i13 = typedArrayE.getInt(9, -1);
                                        }
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        if (i13 != 0) {
                                            i14 = 0;
                                        } else if (i13 != 1) {
                                            i14 = i10;
                                        } else {
                                            i14 = 1;
                                        }
                                        fA2 = aVar3.a(typedArrayE, "strokeMiterLimit", 10, 1.0f);
                                        hVarA2 = W0.b.a(typedArrayE, aVar3.f8587a, theme, "strokeColor", 3);
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        fA3 = aVar3.a(typedArrayE, "strokeAlpha", 11, 1.0f);
                                        fA4 = aVar3.a(typedArrayE, "strokeWidth", 4, 1.0f);
                                        fA5 = aVar3.a(typedArrayE, "trimPathEnd", 6, 1.0f);
                                        fA6 = aVar3.a(typedArrayE, "trimPathOffset", 7, 0.0f);
                                        fA7 = aVar3.a(typedArrayE, "trimPathStart", 5, 0.0f);
                                        if (W0.b.b(aVar3.f8587a, "fillType")) {
                                            i15 = 0;
                                        } else {
                                            i15 = typedArrayE.getInt(13, 0);
                                        }
                                        aVar3.b(typedArrayE.getChangingConfigurations());
                                        typedArrayE.recycle();
                                        shader = (Shader) hVarA.f2612f;
                                        if (shader == null) {
                                            s3 = null;
                                        } else if (shader != null) {
                                            s3 = new C0515q(shader);
                                        } else {
                                            s3 = new p009c0.S(AbstractC0514p.c(hVarA.f2611e));
                                        }
                                        shader2 = (Shader) hVarA2.f2612f;
                                        if (shader2 == null) {
                                            s4 = null;
                                        } else if (shader2 != null) {
                                            s4 = new C0515q(shader2);
                                        } else {
                                            s4 = new p009c0.S(AbstractC0514p.c(hVarA2.f2611e));
                                        }
                                        if (i15 == 0) {
                                            i16 = 0;
                                        } else {
                                            i16 = 1;
                                        }
                                        if (!c0620e3.f8478k) {
                                            r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                            throw null;
                                        }
                                        ArrayList arrayList4 = c0620e3.f8476i;
                                        ((C0619d) arrayList4.get(arrayList4.size() - 1)).f8467j.add(new J(str2, list2, i16, s3, fA, s4, fA3, fA4, i12, i14, fA2, fA7, fA5, fA6));
                                    } else {
                                        i10 = 2;
                                    }
                                    i12 = 0;
                                    if (W0.b.b(aVar3.f8587a, "strokeLineJoin")) {
                                        i13 = -1;
                                    } else {
                                        i13 = typedArrayE.getInt(9, -1);
                                    }
                                    aVar3.b(typedArrayE.getChangingConfigurations());
                                    if (i13 != 0) {
                                        i14 = 0;
                                    } else if (i13 != 1) {
                                        i14 = i10;
                                    } else {
                                        i14 = 1;
                                    }
                                    fA2 = aVar3.a(typedArrayE, "strokeMiterLimit", 10, 1.0f);
                                    hVarA2 = W0.b.a(typedArrayE, aVar3.f8587a, theme, "strokeColor", 3);
                                    aVar3.b(typedArrayE.getChangingConfigurations());
                                    fA3 = aVar3.a(typedArrayE, "strokeAlpha", 11, 1.0f);
                                    fA4 = aVar3.a(typedArrayE, "strokeWidth", 4, 1.0f);
                                    fA5 = aVar3.a(typedArrayE, "trimPathEnd", 6, 1.0f);
                                    fA6 = aVar3.a(typedArrayE, "trimPathOffset", 7, 0.0f);
                                    fA7 = aVar3.a(typedArrayE, "trimPathStart", 5, 0.0f);
                                    if (W0.b.b(aVar3.f8587a, "fillType")) {
                                        i15 = 0;
                                    } else {
                                        i15 = typedArrayE.getInt(13, 0);
                                    }
                                    aVar3.b(typedArrayE.getChangingConfigurations());
                                    typedArrayE.recycle();
                                    shader = (Shader) hVarA.f2612f;
                                    if (shader == null) {
                                        s3 = null;
                                    } else if (shader != null) {
                                        s3 = new C0515q(shader);
                                    } else {
                                        s3 = new p009c0.S(AbstractC0514p.c(hVarA.f2611e));
                                    }
                                    shader2 = (Shader) hVarA2.f2612f;
                                    if (shader2 == null) {
                                        s4 = null;
                                    } else if (shader2 != null) {
                                        s4 = new C0515q(shader2);
                                    } else {
                                        s4 = new p009c0.S(AbstractC0514p.c(hVarA2.f2611e));
                                    }
                                    if (i15 == 0) {
                                        i16 = 0;
                                    } else {
                                        i16 = 1;
                                    }
                                    if (!c0620e3.f8478k) {
                                        r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                        throw null;
                                    }
                                    ArrayList arrayList5 = c0620e3.f8476i;
                                    ((C0619d) arrayList5.get(arrayList5.size() - 1)).f8467j.add(new J(str2, list2, i16, s3, fA, s4, fA3, fA4, i12, i14, fA2, fA7, fA5, fA6));
                                }
                            } else if (iHashCode != 98629247) {
                                c0620e3 = c0620e2;
                                resources2 = resources;
                            } else {
                                resources2 = resources;
                                TypedArray typedArrayE5 = W0.b.e(resources2, theme, attributeSetAsAttributeSet, p034j0.b.f8591b);
                                aVar3.b(typedArrayE5.getChangingConfigurations());
                                fA8 = aVar3.a(typedArrayE5, "rotation", 5, 0.0f);
                                f4 = typedArrayE5.getFloat(1, 0.0f);
                                aVar3.b(typedArrayE5.getChangingConfigurations());
                                f5 = typedArrayE5.getFloat(2, 0.0f);
                                aVar3.b(typedArrayE5.getChangingConfigurations());
                                fA9 = aVar3.a(typedArrayE5, "scaleX", 3, 1.0f);
                                fA10 = aVar3.a(typedArrayE5, "scaleY", 4, 1.0f);
                                fA11 = aVar3.a(typedArrayE5, "translateX", 6, 0.0f);
                                fA12 = aVar3.a(typedArrayE5, "translateY", 7, 0.0f);
                                string5 = typedArrayE5.getString(0);
                                aVar3.b(typedArrayE5.getChangingConfigurations());
                                if (string5 == null) {
                                    str3 = "";
                                } else {
                                    str3 = string5;
                                }
                                typedArrayE5.recycle();
                                int i28 = p031i0.G.f8411a;
                                c0620e3 = c0620e2;
                                if (!c0620e3.f8478k) {
                                    r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                    throw null;
                                }
                                c0620e3.f8476i.add(new C0619d(str3, fA8, f4, f5, fA9, fA10, fA11, fA12, listT, 512));
                            }
                            i9 = 1;
                            i10 = 2;
                        } else {
                            c0620e3 = c0620e2;
                            resources2 = resources;
                            i10 = 2;
                            if (!name.equals("clip-path")) {
                                TypedArray typedArrayE6 = W0.b.e(resources2, theme, attributeSetAsAttributeSet, p034j0.b.f8593d);
                                aVar3.b(typedArrayE6.getChangingConfigurations());
                                string = typedArrayE6.getString(0);
                                aVar3.b(typedArrayE6.getChangingConfigurations());
                                if (string == null) {
                                    str = "";
                                } else {
                                    str = string;
                                }
                                string2 = typedArrayE6.getString(1);
                                aVar3.b(typedArrayE6.getChangingConfigurations());
                                if (string2 == null) {
                                    int i29 = p031i0.G.f8411a;
                                } else {
                                    listT = G.t(g4, string2);
                                }
                                list = listT;
                                typedArrayE6.recycle();
                                if (!c0620e3.f8478k) {
                                    r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                    throw null;
                                }
                                c0620e3.f8476i.add(new C0619d(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list, 512));
                                i9 = 1;
                                i6++;
                            }
                        }
                        i9 = 1;
                    } else {
                        c0620e3 = c0620e2;
                        resources2 = resources;
                        i9 = 1;
                        i10 = 2;
                    }
                } else if (eventType != i7) {
                    c0620e3 = c0620e;
                    resources2 = resources3;
                    i8 = i22;
                    xmlResourceParser2 = xml;
                    cVar = cVar2;
                    bVar = bVar2;
                    i10 = i20;
                    i9 = 1;
                } else if ("group".equals(xmlResourceParser.getName())) {
                    i17 = 1;
                    i18 = i6 + 1;
                    i19 = 0;
                    while (i19 < i18) {
                        if (!c0620e.f8478k) {
                            r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            throw null;
                        }
                        ArrayList arrayList6 = c0620e.f8476i;
                        C0619d c0619d2 = (C0619d) arrayList6.remove(arrayList6.size() - i17);
                        ((C0619d) arrayList6.get(arrayList6.size() - 1)).f8467j.add(new F(c0619d2.f8458a, c0619d2.f8459b, c0619d2.f8460c, c0619d2.f8461d, c0619d2.f8462e, c0619d2.f8463f, c0619d2.f8464g, c0619d2.f8465h, c0619d2.f8466i, c0619d2.f8467j));
                        i19++;
                        i17 = 1;
                        i18 = i18;
                        bVar2 = bVar2;
                        cVar2 = cVar2;
                        i22 = i22;
                        xml = xml;
                        c0620e = c0620e;
                        resources3 = resources3;
                        i20 = 2;
                    }
                    i8 = i22;
                    xmlResourceParser2 = xml;
                    cVar = cVar2;
                    bVar = bVar2;
                    i10 = i20;
                    i9 = i17;
                    resources2 = resources3;
                    i6 = 0;
                    c0620e3 = c0620e;
                } else {
                    i8 = i22;
                    xmlResourceParser2 = xml;
                    cVar = cVar2;
                    bVar = bVar2;
                    i10 = i20;
                    c0620e3 = c0620e;
                    resources2 = resources3;
                    i9 = 1;
                }
                xmlResourceParser2.next();
                resources3 = resources2;
                c0620e = c0620e3;
                cVar2 = cVar;
                i22 = i8;
                xml = xmlResourceParser2;
                i21 = i9;
                i20 = i10;
                bVar2 = bVar;
            }
            p095z0.c cVar6 = cVar2;
            p095z0.b bVar6 = bVar2;
            aVar2 = new p095z0.a(c0620e.b(), i22);
            cVar6.f12719a.put(bVar6, new WeakReference(aVar2));
        }
        I iC = AbstractC0617b.c(aVar2.f12716a, c0127p);
        c0127p.q(false);
        return iC;
    }

    public static C0028l m(String str) throws ProtocolException {
        int i4;
        String strSubstring;
        l.e("statusLine", str);
        boolean zS0 = v.s0(str, false, "HTTP/1.");
        t tVar = t.HTTP_1_0;
        if (zS0) {
            i4 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                tVar = t.HTTP_1_1;
            }
        } else {
            if (!v.s0(str, false, "ICY ")) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i4 = 4;
        }
        int i5 = i4 + 3;
        if (str.length() < i5) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            String strSubstring2 = str.substring(i4, i5);
            l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring2);
            int i6 = Integer.parseInt(strSubstring2);
            if (str.length() <= i5) {
                strSubstring = "";
            } else {
                if (str.charAt(i5) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i4 + 4);
                l.d("this as java.lang.String).substring(startIndex)", strSubstring);
            }
            return new C0028l(tVar, i6, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static p079u2.i n(p079u2.g gVar, p079u2.i iVar) {
        l.e("context", iVar);
        return iVar == p079u2.j.f11434d ? gVar : (p079u2.i) iVar.A(gVar, p079u2.b.f11429g);
    }
}
