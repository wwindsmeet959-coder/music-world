package E2;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class A {
    public static Collection a(LinkedHashSet linkedHashSet) {
        if (!(linkedHashSet instanceof F2.a) || (linkedHashSet instanceof F2.b)) {
            return linkedHashSet;
        }
        f("kotlin.collections.MutableCollection", linkedHashSet);
        throw null;
    }

    public static List b(Object obj) {
        if ((obj instanceof F2.a) && !(obj instanceof F2.c)) {
            f("kotlin.collections.MutableList", obj);
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e4) {
            l.h(e4, A.class.getName());
            throw e4;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof F2.a) && !(obj instanceof F2.d)) {
            f("kotlin.collections.MutableMap", obj);
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e4) {
            l.h(e4, A.class.getName());
            throw e4;
        }
    }

    public static void d(int i4, Object obj) {
        if (obj == null || e(i4, obj)) {
            return;
        }
        f("kotlin.jvm.functions.Function" + i4, obj);
        throw null;
    }

    public static boolean e(int i4, Object obj) {
        int arity;
        if (!(obj instanceof p064q2.e)) {
            return false;
        }
        if (obj instanceof i) {
            arity = ((i) obj).getArity();
        } else if (obj instanceof D2.a) {
            arity = 0;
        } else if (obj instanceof D2.c) {
            arity = 1;
        } else if (obj instanceof D2.e) {
            arity = 2;
        } else if (obj instanceof D2.f) {
            arity = 3;
        } else if (obj instanceof D2.g) {
            arity = 4;
        } else {
            boolean z3 = obj instanceof R.a;
            if (z3) {
                arity = 5;
            } else if (z3) {
                arity = 6;
            } else if (z3) {
                arity = 7;
            } else if (z3) {
                arity = 8;
            } else if (z3) {
                arity = 9;
            } else if (z3) {
                arity = 10;
            } else if (z3) {
                arity = 11;
            } else if (z3) {
                arity = 13;
            } else if (z3) {
                arity = 14;
            } else if (z3) {
                arity = 15;
            } else if (z3) {
                arity = 16;
            } else if (z3) {
                arity = 17;
            } else if (z3) {
                arity = 18;
            } else if (z3) {
                arity = 19;
            } else if (z3) {
                arity = 20;
            } else {
                arity = z3 ? 21 : -1;
            }
        }
        return arity == i4;
    }

    public static void f(String str, Object obj) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        l.h(classCastException, A.class.getName());
        throw classCastException;
    }
}
