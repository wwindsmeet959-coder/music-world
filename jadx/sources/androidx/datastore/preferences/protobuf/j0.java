package androidx.datastore.preferences.protobuf;

import C.C0031o;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public static i0 a(Object obj) {
        AbstractC0401u abstractC0401u = (AbstractC0401u) obj;
        i0 i0Var = abstractC0401u.unknownFields;
        if (i0Var != i0.f6093f) {
            return i0Var;
        }
        i0 i0Var2 = new i0(0, new int[8], new Object[8], true);
        abstractC0401u.unknownFields = i0Var2;
        return i0Var2;
    }

    public static void b(Object obj) {
        ((AbstractC0401u) obj).unknownFields.f6098e = false;
    }

    public static boolean c(Object obj, C0031o c0031o) throws C0405y {
        int i4 = c0031o.f514b;
        int i5 = i4 >>> 3;
        int i6 = i4 & 7;
        AbstractC0391j abstractC0391j = (AbstractC0391j) c0031o.f517e;
        if (i6 == 0) {
            c0031o.A(0);
            ((i0) obj).c(i5 << 3, Long.valueOf(abstractC0391j.n()));
            return true;
        }
        if (i6 == 1) {
            c0031o.A(1);
            ((i0) obj).c((i5 << 3) | 1, Long.valueOf(abstractC0391j.k()));
            return true;
        }
        if (i6 == 2) {
            ((i0) obj).c((i5 << 3) | 2, c0031o.i());
            return true;
        }
        if (i6 != 3) {
            if (i6 == 4) {
                return false;
            }
            if (i6 != 5) {
                throw C0405y.b();
            }
            c0031o.A(5);
            ((i0) obj).c((i5 << 3) | 5, Integer.valueOf(abstractC0391j.j()));
            return true;
        }
        i0 i0Var = new i0(0, new int[8], new Object[8], true);
        int i7 = i5 << 3;
        int i8 = i7 | 4;
        while (c0031o.c() != Integer.MAX_VALUE && c(i0Var, c0031o)) {
        }
        if (i8 != c0031o.f514b) {
            throw new C0405y("Protocol message end-group tag did not match expected tag.");
        }
        i0Var.f6098e = false;
        ((i0) obj).c(i7 | 3, i0Var);
        return true;
    }
}
