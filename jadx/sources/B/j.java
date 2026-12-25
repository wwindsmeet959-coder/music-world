package B;

import E2.z;
import J.C0103d;
import J.C0127p;
import V.n;
import V.q;
import androidx.datastore.preferences.protobuf.C0392k;
import androidx.media3.common.util.Log;
import java.util.HashMap;
import java.util.List;
import p041l.C0630e;
import p072t.AbstractC0778b;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class j {
    public static int a(int i4, int i5, int i6, int i7) {
        return C0392k.F(i4) + i5 + i6 + i7;
    }

    public static int b(int i4, int i5, String str) {
        return (str.hashCode() + i4) * i5;
    }

    public static int c(List list, int i4, int i5) {
        return (list.hashCode() + i4) * i5;
    }

    public static z d(float f4, float f5) {
        z zVar = new z(3, false);
        zVar.m(f4, f5);
        return zVar;
    }

    public static q e(n nVar, float f4, C0127p c0127p, n nVar2, float f5) {
        AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(nVar, f4));
        return androidx.compose.foundation.layout.a.h(nVar2, f5);
    }

    public static Object f(C0127p c0127p, boolean z3, int i4) {
        c0127p.q(z3);
        c0127p.V(i4);
        return c0127p.L();
    }

    public static String g(int i4, String str) {
        return str + i4;
    }

    public static String h(long j4, String str, StringBuilder sb) {
        sb.append(j4);
        sb.append(str);
        return sb.toString();
    }

    public static String i(String str, String str2) {
        return str + str2;
    }

    public static String j(String str, String str2, int i4) {
        return str + i4 + str2;
    }

    public static String k(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String l(StringBuilder sb, int i4, char c4) {
        sb.append(i4);
        sb.append(c4);
        return sb.toString();
    }

    public static String m(StringBuilder sb, String str, char c4) {
        sb.append(str);
        sb.append(c4);
        return sb.toString();
    }

    public static String n(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder o(String str, String str2) {
        E2.l.d(str2, str);
        return new StringBuilder();
    }

    public static StringBuilder p(String str, String str2, int i4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i4);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder q(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static /* synthetic */ void r(int i4) {
        if (i4 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        E2.l.h(nullPointerException, E2.l.class.getName());
        throw nullPointerException;
    }

    public static /* synthetic */ void s(int i4, String str) {
        if (i4 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = E2.l.class.getName();
            int i5 = 0;
            while (!stackTrace[i5].getClassName().equals(name)) {
                i5++;
            }
            while (stackTrace[i5].getClassName().equals(name)) {
                i5++;
            }
            StackTraceElement stackTraceElement = stackTrace[i5];
            StringBuilder sbQ = q("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
            sbQ.append(str);
            NullPointerException nullPointerException = new NullPointerException(sbQ.toString());
            E2.l.h(nullPointerException, E2.l.class.getName());
            throw nullPointerException;
        }
    }

    public static void t(int i4, HashMap map, String str, int i5, String str2) {
        map.put(str, Integer.valueOf(i4));
        map.put(str2, Integer.valueOf(i5));
    }

    public static void u(int i4, C0630e c0630e, String str, int i5, String str2) {
        c0630e.put(str, Integer.valueOf(i4));
        c0630e.put(str2, Integer.valueOf(i5));
    }

    public static void v(String str, String str2, int i4) {
        Log.w(str2, str + i4);
    }

    public static void w(String str, String str2, String str3) {
        Log.w(str3, str + str2);
    }

    public static void x(StringBuilder sb, int i4, String str, String str2, String str3) {
        sb.append(i4);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static String y(String str, String str2) {
        return str + str2;
    }

    public static void z(StringBuilder sb, int i4, String str, String str2, String str3) {
        sb.append(i4);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        C0103d.Y(sb.toString());
        throw null;
    }
}
