package p046m0;

import I0.C0091h;
import J.C0127p;
import p009c0.C0518u;
import p013d1.AbstractC0551d;
import p077u0.C0809h;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static int a(float f4, int i4, int i5) {
        return (Float.hashCode(f4) + i4) * i5;
    }

    public static int b(int i4, int i5, boolean z3) {
        return (Boolean.hashCode(z3) + i4) * i5;
    }

    public static int c(int i4, long j4, int i5) {
        return (Long.hashCode(j4) + i4) * i5;
    }

    public static String d(int i4, int i5, String str, String str2) {
        return str + i4 + str2 + i5;
    }

    public static String e(String str, long j4) {
        return str + j4;
    }

    public static String f(StringBuilder sb, float f4, char c4) {
        sb.append(f4);
        sb.append(c4);
        return sb.toString();
    }

    public static void g(int i4, int i5, int i6, int i7, int i8) {
        AbstractC0551d.a(i4);
        AbstractC0551d.a(i5);
        AbstractC0551d.a(i6);
        AbstractC0551d.a(i7);
        AbstractC0551d.a(i8);
    }

    public static void h(int i4, C0127p c0127p, int i5, C0809h c0809h) {
        c0127p.f0(Integer.valueOf(i4));
        c0127p.b(Integer.valueOf(i5), c0809h);
    }

    public static void i(long j4, String str, StringBuilder sb) {
        sb.append((Object) C0518u.j(j4));
        sb.append(str);
    }

    public static void j(C0091h c0091h, long j4) {
        c0091h.j().l();
        c0091h.z(j4);
    }

    public static /* synthetic */ void k(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void l(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static /* synthetic */ String m(int i4) {
        if (i4 == 1) {
            return "Measuring";
        }
        if (i4 == 2) {
            return "LookaheadMeasuring";
        }
        if (i4 == 3) {
            return "LayingOut";
        }
        if (i4 != 4) {
            return i4 != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }
}
