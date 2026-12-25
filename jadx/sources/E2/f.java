package E2;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f implements L2.b, e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f869d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f870a;

    static {
        List listU = p067r2.m.u(D2.a.class, D2.c.class, D2.e.class, D2.f.class, D2.g.class, R.a.class, R.a.class, R.a.class, R.a.class, R.a.class, R.a.class, R.a.class, D2.b.class, R.a.class, R.a.class, R.a.class, R.a.class, R.a.class, R.a.class, R.a.class, R.a.class, R.a.class, D2.d.class);
        ArrayList arrayList = new ArrayList(p067r2.n.y(listU, 10));
        int i4 = 0;
        for (Object obj : listU) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                p067r2.m.x();
                throw null;
            }
            arrayList.add(new p064q2.i((Class) obj, Integer.valueOf(i4)));
            i4 = i5;
        }
        f867b = p067r2.x.r(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        l.d("<get-values>(...)", collectionValues);
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            l.b(str);
            sb.append(N2.o.X0(str, '.', str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f867b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        f868c = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(p067r2.x.n(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            linkedHashMap.put(key, N2.o.X0(str2, '.', str2));
        }
        f869d = linkedHashMap;
    }

    public f(Class cls) {
        l.e("jClass", cls);
        this.f870a = cls;
    }

    @Override // E2.e
    public final Class a() {
        return this.f870a;
    }

    public final String b() {
        String str;
        Class cls = this.f870a;
        l.e("jClass", cls);
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = f869d;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return N2.o.W0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return N2.o.V0(simpleName, '$', simpleName);
        }
        return N2.o.W0(simpleName, enclosingConstructor.getName() + '$');
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f) && E1.b.L(this).equals(E1.b.L((L2.b) obj));
    }

    public final int hashCode() {
        return E1.b.L(this).hashCode();
    }

    public final String toString() {
        return this.f870a.toString() + " (Kotlin reflection is not available)";
    }
}
