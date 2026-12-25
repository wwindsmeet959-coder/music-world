package p013d1;

import A.A;
import D2.e;
import E2.l;
import G.p;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import L2.c;
import N2.a;
import N2.o;
import N2.v;
import R.f;
import V.q;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.ar.music.app.R;
import h3.m;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import k3.d;
import p046m0.b;
import p049n.D;
import p053o.C0661w;
import p057p.C0;
import p057p.x0;
import p065r.C0724m;
import p067r2.x;
import p080v.E;
import p081v0.AbstractC0871f0;

/* JADX INFO: renamed from: d1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0551d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f7525a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f7526b;

    public static final long a(int i4) {
        long j4 = (((long) i4) << 32) | (((long) 0) & 4294967295L);
        int i5 = b.f8941n;
        return j4;
    }

    public static final void b(c cVar, q qVar, E e4, e eVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(2002163445);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(cVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(e4) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.i(eVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && c0127p.C()) {
            c0127p.Q();
        } else {
            L.a(f.b(-1488997347, new androidx.compose.foundation.lazy.layout.b(e4, qVar, eVar, C0103d.R(cVar, c0127p)), c0127p), c0127p, 6);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new p(cVar, qVar, e4, eVar, i4, 2);
        }
    }

    public static final boolean c(Object[] objArr, int i4, int i5, List list) {
        if (i5 != list.size()) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (!l.a(objArr[i4 + i6], list.get(i6))) {
                return false;
            }
        }
        return true;
    }

    public static final String d(Object[] objArr, int i4, int i5, p067r2.f fVar) {
        StringBuilder sb = new StringBuilder((i5 * 3) + 2);
        sb.append("[");
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i4 + i6];
            if (obj == fVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        l.d("toString(...)", string);
        return string;
    }

    public static final boolean e(byte[] bArr, int i4, int i5, byte[] bArr2, int i6) {
        l.e(CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, bArr);
        l.e("b", bArr2);
        for (int i7 = 0; i7 < i6; i7++) {
            if (bArr[i7 + i4] != bArr2[i7 + i5]) {
                return false;
            }
        }
        return true;
    }

    public static final void f(long j4, long j5, long j6) {
        if ((j5 | j6) < 0 || j5 > j4 || j4 - j5 < j6) {
            throw new ArrayIndexOutOfBoundsException("size=" + j4 + " offset=" + j5 + " byteCount=" + j6);
        }
    }

    public static F0.f g(String str, h3.q qVar) {
        Charset charset = a.f2613a;
        if (qVar != null) {
            Pattern pattern = h3.q.f8271c;
            Charset charsetA = qVar.a(null);
            if (charsetA == null) {
                String str2 = qVar + "; charset=utf-8";
                l.e("<this>", str2);
                try {
                    qVar = x.i(str2);
                } catch (IllegalArgumentException unused) {
                    qVar = null;
                }
            } else {
                charset = charsetA;
            }
        }
        byte[] bytes = str.getBytes(charset);
        l.d("this as java.lang.String).getBytes(charset)", bytes);
        int length = bytes.length;
        i3.b.c(bytes.length, 0, length);
        return new F0.f(qVar, length, bytes, 0);
    }

    public static boolean h(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        int i4 = AbstractC0563p.f7539a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = C0562o.f7535d;
        C0562o c0562o = (C0562o) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (c0562o == null) {
            c0562o = new C0562o();
            c0562o.f7536a = null;
            c0562o.f7537b = null;
            c0562o.f7538c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, c0562o);
        }
        WeakReference weakReference2 = c0562o.f7538c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c0562o.f7538c = new WeakReference(keyEvent);
        if (c0562o.f7537b == null) {
            c0562o.f7537b = new SparseArray();
        }
        SparseArray sparseArray = c0562o.f7537b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    public static final boolean i(int i4, int i5) {
        return i4 == i5;
    }

    public static C0724m j(C0127p c0127p) {
        float f4 = D.f9024a;
        P0.b bVar = (P0.b) c0127p.l(AbstractC0871f0.f11906f);
        boolean zD = c0127p.d(bVar.a());
        Object objL = c0127p.L();
        Object obj = C0119l.f2024a;
        if (zD || objL == obj) {
            objL = new C0661w(new d(bVar));
            c0127p.f0(objL);
        }
        C0661w c0661w = (C0661w) objL;
        boolean zG = c0127p.g(c0661w);
        Object objL2 = c0127p.L();
        if (zG || objL2 == obj) {
            objL2 = new C0724m(c0661w);
            c0127p.f0(objL2);
        }
        return (C0724m) objL2;
    }

    public static p096z1.b k(p096z1.c cVar, SQLiteDatabase sQLiteDatabase) {
        l.e("refHolder", cVar);
        l.e("sqLiteDatabase", sQLiteDatabase);
        p096z1.b bVar = cVar.f12725a;
        if (bVar != null && l.a(bVar.f12724d, sQLiteDatabase)) {
            return bVar;
        }
        p096z1.b bVar2 = new p096z1.b(sQLiteDatabase);
        cVar.f12725a = bVar2;
        return bVar2;
    }

    public static q l(q qVar, C0 c4) {
        return V.a.b(qVar, new androidx.compose.foundation.e(c4, false, null, true, false));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x006a A[EDGE_INSN: B:133:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x004c->B:20:0x005d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0047  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[LOOP:2: B:16:0x004c->B:20:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:79:0x019f  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    public static h3.c m(m mVar) {
        int i4;
        int i5;
        int length;
        int length2;
        String string;
        String string2;
        int i6;
        m mVar2 = mVar;
        l.e("headers", mVar2);
        int size = mVar.size();
        int i7 = 0;
        boolean z3 = true;
        String str = null;
        boolean z4 = false;
        boolean z5 = false;
        int iY = -1;
        int iY2 = -1;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int iY3 = -1;
        int iY4 = -1;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (i7 < size) {
            String strG = mVar2.g(i7);
            String strI = mVar2.i(i7);
            if (v.m0(strG, "Cache-Control")) {
                if (str == null) {
                    str = strI;
                }
                i5 = 0;
                while (i5 < strI.length()) {
                    length = strI.length();
                    length2 = i5;
                    while (true) {
                        if (length2 < length) {
                            size = size;
                            length2 = strI.length();
                            break;
                        }
                        size = size;
                        if (o.w0("=,;", strI.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = size;
                    }
                    String strSubstring = strI.substring(i5, length2);
                    l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
                    string = o.b1(strSubstring).toString();
                    if (length2 != strI.length() || strI.charAt(length2) == ',' || strI.charAt(length2) == ';') {
                        z3 = z3;
                        i5 = length2 + 1;
                        string2 = null;
                    } else {
                        int length3 = length2 + 1;
                        byte[] bArr = i3.b.f8574a;
                        int length4 = strI.length();
                        while (true) {
                            if (length3 >= length4) {
                                i6 = 1;
                                length3 = strI.length();
                                break;
                            }
                            char cCharAt = strI.charAt(length3);
                            int i8 = length4;
                            if (cCharAt != ' ' && cCharAt != '\t') {
                                i6 = 1;
                                break;
                            }
                            length3++;
                            length4 = i8;
                        }
                        if (length3 < strI.length()) {
                            z3 = z3;
                            if (strI.charAt(length3) == '\"') {
                                int i9 = length3 + i6;
                                int iD0 = o.D0(strI, '\"', i9, false, 4);
                                string2 = strI.substring(i9, iD0);
                                l.d("this as java.lang.String…ing(startIndex, endIndex)", string2);
                                i5 = iD0 + 1;
                            }
                        } else {
                            z3 = z3;
                        }
                        int length5 = strI.length();
                        int length6 = length3;
                        while (true) {
                            if (length6 >= length5) {
                                length6 = strI.length();
                                break;
                            }
                            int i10 = length5;
                            if (o.w0(",;", strI.charAt(length6))) {
                                break;
                            }
                            length6++;
                            length5 = i10;
                        }
                        String strSubstring2 = strI.substring(length3, length6);
                        l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring2);
                        string2 = o.b1(strSubstring2).toString();
                        i5 = length6;
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z4 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z5 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iY = i3.b.y(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iY2 = i3.b.y(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z6 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z7 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iY3 = i3.b.y(Log.LOG_LEVEL_OFF, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iY4 = i3.b.y(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z9 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z10 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z11 = true;
                    }
                }
                i4 = size;
                i7++;
                mVar2 = mVar;
                size = i4;
            } else {
                if (!v.m0(strG, "Pragma")) {
                    i4 = size;
                }
                i7++;
                mVar2 = mVar;
                size = i4;
            }
            z3 = false;
            i5 = 0;
            while (i5 < strI.length()) {
                length = strI.length();
                length2 = i5;
                while (true) {
                    if (length2 < length) {
                        size = size;
                        length2 = strI.length();
                        break;
                    }
                    size = size;
                    if (o.w0("=,;", strI.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = size;
                }
                String strSubstring3 = strI.substring(i5, length2);
                l.d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring3);
                string = o.b1(strSubstring3).toString();
                if (length2 != strI.length()) {
                    z3 = z3;
                    i5 = length2 + 1;
                    string2 = null;
                } else {
                    z3 = z3;
                    i5 = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    z4 = true;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    z5 = true;
                } else if ("max-age".equalsIgnoreCase(string)) {
                    iY = i3.b.y(-1, string2);
                } else if ("s-maxage".equalsIgnoreCase(string)) {
                    iY2 = i3.b.y(-1, string2);
                } else if ("private".equalsIgnoreCase(string)) {
                    z6 = true;
                } else if ("public".equalsIgnoreCase(string)) {
                    z7 = true;
                } else if ("must-revalidate".equalsIgnoreCase(string)) {
                    z8 = true;
                } else if ("max-stale".equalsIgnoreCase(string)) {
                    iY3 = i3.b.y(Log.LOG_LEVEL_OFF, string2);
                } else if ("min-fresh".equalsIgnoreCase(string)) {
                    iY4 = i3.b.y(-1, string2);
                } else if ("only-if-cached".equalsIgnoreCase(string)) {
                    z9 = true;
                } else if ("no-transform".equalsIgnoreCase(string)) {
                    z10 = true;
                } else if ("immutable".equalsIgnoreCase(string)) {
                    z11 = true;
                }
            }
            i4 = size;
            i7++;
            mVar2 = mVar;
            size = i4;
        }
        return new h3.c(z4, z5, iY, iY2, z6, z7, z8, iY3, iY4, z9, z10, z11, !z3 ? null : str);
    }

    public static final Cursor n(androidx.room.v vVar, p092y1.d dVar) {
        l.e("db", vVar);
        l.e("sqLiteQuery", dVar);
        return vVar.query(dVar, (CancellationSignal) null);
    }

    public static final C0 o(C0127p c0127p) {
        Object[] objArr = new Object[0];
        A a3 = C0.f9742i;
        boolean zE = c0127p.e(0);
        Object objL = c0127p.L();
        if (zE || objL == C0119l.f2024a) {
            objL = new x0(0);
            c0127p.f0(objL);
        }
        return (C0) p3.l.Z(objArr, a3, (D2.a) objL, c0127p, 0, 4);
    }

    public static final void p(Object[] objArr, int i4, int i5) {
        l.e("<this>", objArr);
        while (i4 < i5) {
            objArr[i4] = null;
            i4++;
        }
    }

    public static final String q(int i4) {
        int i5 = 0;
        if (i4 == 0) {
            return "0";
        }
        char[] cArr = v3.b.f12128a;
        char[] cArr2 = {cArr[(i4 >> 28) & 15], cArr[(i4 >> 24) & 15], cArr[(i4 >> 20) & 15], cArr[(i4 >> 16) & 15], cArr[(i4 >> 12) & 15], cArr[(i4 >> 8) & 15], cArr[(i4 >> 4) & 15], cArr[i4 & 15]};
        while (i5 < 8 && cArr2[i5] == '0') {
            i5++;
        }
        L.d(i5, 8, 8);
        return new String(cArr2, i5, 8 - i5);
    }

    public static q r(q qVar, C0 c4) {
        return V.a.b(qVar, new androidx.compose.foundation.e(c4, false, null, true, true));
    }
}
