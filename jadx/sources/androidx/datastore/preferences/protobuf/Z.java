package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f6043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j0 f6044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j0 f6045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j0 f6046d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f6043a = cls;
        f6044b = A(false);
        f6045c = A(true);
        f6046d = new j0();
    }

    public static j0 A(boolean z3) {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (j0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z3));
        } catch (Throwable unused2) {
            return null;
        }
    }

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
    public static void B(j0 j0Var, Object obj, Object obj2) {
        j0Var.getClass();
        AbstractC0401u abstractC0401u = (AbstractC0401u) obj;
        i0 i0Var = abstractC0401u.unknownFields;
        i0 i0Var2 = ((AbstractC0401u) obj2).unknownFields;
        i0 i0Var3 = i0.f6093f;
        if (!i0Var3.equals(i0Var2)) {
            if (i0Var3.equals(i0Var)) {
                int i4 = i0Var.f6094a + i0Var2.f6094a;
                int[] iArrCopyOf = Arrays.copyOf(i0Var.f6095b, i4);
                System.arraycopy(i0Var2.f6095b, 0, iArrCopyOf, i0Var.f6094a, i0Var2.f6094a);
                Object[] objArrCopyOf = Arrays.copyOf(i0Var.f6096c, i4);
                System.arraycopy(i0Var2.f6096c, 0, objArrCopyOf, i0Var.f6094a, i0Var2.f6094a);
                i0Var = new i0(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                i0Var.getClass();
                if (!i0Var2.equals(i0Var3)) {
                    if (!i0Var.f6098e) {
                        throw new UnsupportedOperationException();
                    }
                    int i5 = i0Var.f6094a + i0Var2.f6094a;
                    i0Var.a(i5);
                    System.arraycopy(i0Var2.f6095b, 0, i0Var.f6095b, i0Var.f6094a, i0Var2.f6094a);
                    System.arraycopy(i0Var2.f6096c, 0, i0Var.f6096c, i0Var.f6094a, i0Var2.f6094a);
                    i0Var.f6094a = i5;
                }
            }
        }
        abstractC0401u.unknownFields = i0Var;
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void D(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.M(i4, ((Boolean) list.get(i5)).booleanValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Boolean) list.get(i7)).getClass();
            Logger logger = C0392k.f6101h;
            i6++;
        }
        c0392k.Z(i6);
        while (i5 < list.size()) {
            c0392k.K(((Boolean) list.get(i5)).booleanValue() ? (byte) 1 : (byte) 0);
            i5++;
        }
    }

    public static void E(int i4, List list, G g4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4.getClass();
        for (int i5 = 0; i5 < list.size(); i5++) {
            ((C0392k) g4.f6002a).N(i4, (C0388g) list.get(i5));
        }
    }

    public static void F(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                double dDoubleValue = ((Double) list.get(i5)).doubleValue();
                c0392k.getClass();
                c0392k.R(i4, Double.doubleToRawLongBits(dDoubleValue));
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Double) list.get(i7)).getClass();
            Logger logger = C0392k.f6101h;
            i6 += 8;
        }
        c0392k.Z(i6);
        while (i5 < list.size()) {
            c0392k.S(Double.doubleToRawLongBits(((Double) list.get(i5)).doubleValue()));
            i5++;
        }
    }

    public static void G(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.T(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int iV = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iV += C0392k.v(((Integer) list.get(i6)).intValue());
        }
        c0392k.Z(iV);
        while (i5 < list.size()) {
            c0392k.U(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void H(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.P(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Integer) list.get(i7)).getClass();
            Logger logger = C0392k.f6101h;
            i6 += 4;
        }
        c0392k.Z(i6);
        while (i5 < list.size()) {
            c0392k.Q(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void I(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.R(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Long) list.get(i7)).getClass();
            Logger logger = C0392k.f6101h;
            i6 += 8;
        }
        c0392k.Z(i6);
        while (i5 < list.size()) {
            c0392k.S(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static void J(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                float fFloatValue = ((Float) list.get(i5)).floatValue();
                c0392k.getClass();
                c0392k.P(i4, Float.floatToRawIntBits(fFloatValue));
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Float) list.get(i7)).getClass();
            Logger logger = C0392k.f6101h;
            i6 += 4;
        }
        c0392k.Z(i6);
        while (i5 < list.size()) {
            c0392k.Q(Float.floatToRawIntBits(((Float) list.get(i5)).floatValue()));
            i5++;
        }
    }

    public static void K(int i4, List list, G g4, Y y3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4.getClass();
        for (int i5 = 0; i5 < list.size(); i5++) {
            g4.h(i4, list.get(i5), y3);
        }
    }

    public static void L(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.T(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int iV = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iV += C0392k.v(((Integer) list.get(i6)).intValue());
        }
        c0392k.Z(iV);
        while (i5 < list.size()) {
            c0392k.U(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void M(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.a0(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int iH = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iH += C0392k.H(((Long) list.get(i6)).longValue());
        }
        c0392k.Z(iH);
        while (i5 < list.size()) {
            c0392k.b0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static void N(int i4, List list, G g4, Y y3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4.getClass();
        for (int i5 = 0; i5 < list.size(); i5++) {
            g4.k(i4, list.get(i5), y3);
        }
    }

    public static void O(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.P(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Integer) list.get(i7)).getClass();
            Logger logger = C0392k.f6101h;
            i6 += 4;
        }
        c0392k.Z(i6);
        while (i5 < list.size()) {
            c0392k.Q(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void P(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.R(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int i6 = 0;
        for (int i7 = 0; i7 < list.size(); i7++) {
            ((Long) list.get(i7)).getClass();
            Logger logger = C0392k.f6101h;
            i6 += 8;
        }
        c0392k.Z(i6);
        while (i5 < list.size()) {
            c0392k.S(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static void Q(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                int iIntValue = ((Integer) list.get(i5)).intValue();
                c0392k.Y(i4, (iIntValue >> 31) ^ (iIntValue << 1));
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int iF = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            int iIntValue2 = ((Integer) list.get(i6)).intValue();
            iF += C0392k.F((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        c0392k.Z(iF);
        while (i5 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i5)).intValue();
            c0392k.Z((iIntValue3 >> 31) ^ (iIntValue3 << 1));
            i5++;
        }
    }

    public static void R(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                long jLongValue = ((Long) list.get(i5)).longValue();
                c0392k.a0(i4, (jLongValue >> 63) ^ (jLongValue << 1));
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int iH = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            long jLongValue2 = ((Long) list.get(i6)).longValue();
            iH += C0392k.H((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        c0392k.Z(iH);
        while (i5 < list.size()) {
            long jLongValue3 = ((Long) list.get(i5)).longValue();
            c0392k.b0((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i5++;
        }
    }

    public static void S(int i4, List list, G g4) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        g4.getClass();
        boolean z3 = list instanceof B;
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.V(i4, (String) list.get(i5));
                i5++;
            }
            return;
        }
        B b4 = (B) list;
        while (i5 < list.size()) {
            Object objE = b4.e(i5);
            if (objE instanceof String) {
                c0392k.V(i4, (String) objE);
            } else {
                c0392k.N(i4, (C0388g) objE);
            }
            i5++;
        }
    }

    public static void T(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.Y(i4, ((Integer) list.get(i5)).intValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int iF = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iF += C0392k.F(((Integer) list.get(i6)).intValue());
        }
        c0392k.Z(iF);
        while (i5 < list.size()) {
            c0392k.Z(((Integer) list.get(i5)).intValue());
            i5++;
        }
    }

    public static void U(int i4, List list, G g4, boolean z3) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0392k c0392k = (C0392k) g4.f6002a;
        int i5 = 0;
        if (!z3) {
            while (i5 < list.size()) {
                c0392k.a0(i4, ((Long) list.get(i5)).longValue());
                i5++;
            }
            return;
        }
        c0392k.X(i4, 2);
        int iH = 0;
        for (int i6 = 0; i6 < list.size(); i6++) {
            iH += C0392k.H(((Long) list.get(i6)).longValue());
        }
        c0392k.Z(iH);
        while (i5 < list.size()) {
            c0392k.b0(((Long) list.get(i5)).longValue());
            i5++;
        }
    }

    public static int a(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0392k.l(i4) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = C0392k.D(i4) * size;
        for (int i5 = 0; i5 < list.size(); i5++) {
            iD += C0392k.n((C0388g) list.get(i5));
        }
        return iD;
    }

    public static int d(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0392k.D(i4) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iV += C0392k.v(((Integer) list.get(i4)).intValue());
        }
        return iV;
    }

    public static int f(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0392k.q(i4) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C0392k.r(i4) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i4, List list, Y y3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = 0;
        for (int i5 = 0; i5 < size; i5++) {
            iT += C0392k.t(i4, (AbstractC0381a) list.get(i5), y3);
        }
        return iT;
    }

    public static int k(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0392k.D(i4) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iV += C0392k.v(((Integer) list.get(i4)).intValue());
        }
        return iV;
    }

    public static int m(int i4, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C0392k.D(i4) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iH += C0392k.H(((Long) list.get(i4)).longValue());
        }
        return iH;
    }

    public static int o(int i4, Object obj, Y y3) {
        int iD = C0392k.D(i4);
        int iA = ((AbstractC0381a) obj).a(y3);
        return C0392k.F(iA) + iA + iD;
    }

    public static int p(int i4, List list, Y y3) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = C0392k.D(i4) * size;
        for (int i5 = 0; i5 < size; i5++) {
            int iA = ((AbstractC0381a) list.get(i5)).a(y3);
            iD += C0392k.F(iA) + iA;
        }
        return iD;
    }

    public static int q(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0392k.D(i4) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF = 0;
        for (int i4 = 0; i4 < size; i4++) {
            int iIntValue = ((Integer) list.get(i4)).intValue();
            iF += C0392k.F((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iF;
    }

    public static int s(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0392k.D(i4) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i4 = 0; i4 < size; i4++) {
            long jLongValue = ((Long) list.get(i4)).longValue();
            iH += C0392k.H((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iH;
    }

    public static int u(int i4, List list) {
        int size = list.size();
        int i5 = 0;
        if (size == 0) {
            return 0;
        }
        int iD = C0392k.D(i4) * size;
        if (list instanceof B) {
            B b4 = (B) list;
            while (i5 < size) {
                Object objE = b4.e(i5);
                iD = (objE instanceof C0388g ? C0392k.n((C0388g) objE) : C0392k.C((String) objE)) + iD;
                i5++;
            }
        } else {
            while (i5 < size) {
                Object obj = list.get(i5);
                iD = (obj instanceof C0388g ? C0392k.n((C0388g) obj) : C0392k.C((String) obj)) + iD;
                i5++;
            }
        }
        return iD;
    }

    public static int v(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0392k.D(i4) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iF = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iF += C0392k.F(((Integer) list.get(i4)).intValue());
        }
        return iF;
    }

    public static int x(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0392k.D(i4) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iH = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iH += C0392k.H(((Long) list.get(i4)).longValue());
        }
        return iH;
    }

    public static Object z(Object obj, int i4, List list, Object obj2, j0 j0Var) {
        return obj2;
    }
}
