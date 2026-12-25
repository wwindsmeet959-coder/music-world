package f3;

import A.G;
import I0.E;
import V1.Y0;
import java.lang.annotation.Annotation;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p067r2.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f7919a = new m();

    public static final i a(Number number, String str) {
        return new i("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) j(str, -1)));
    }

    public static final i b(String str, CharSequence charSequence, int i4) {
        E2.l.e("message", str);
        E2.l.e("input", charSequence);
        String str2 = str + "\nJSON input: " + ((Object) j(charSequence, i4));
        E2.l.e("message", str2);
        if (i4 >= 0) {
            str2 = "Unexpected JSON token at offset " + i4 + ": " + str2;
        }
        E2.l.e("message", str2);
        return new i(str2);
    }

    public static final void c(LinkedHashMap linkedHashMap, SerialDescriptor serialDescriptor, String str, int i4) {
        String str2 = E2.l.a(serialDescriptor.c(), b3.g.f7110k) ? "enum value" : "property";
        if (!linkedHashMap.containsKey(str)) {
            linkedHashMap.put(str, Integer.valueOf(i4));
            return;
        }
        String str3 = "The suggested name '" + str + "' for " + str2 + ' ' + serialDescriptor.f(i4) + " is already one of the names for " + str2 + ' ' + serialDescriptor.f(((Number) x.l(str, linkedHashMap)).intValue()) + " in " + serialDescriptor;
        E2.l.e("message", str3);
        throw new Z2.d(str3);
    }

    public static final SerialDescriptor d(SerialDescriptor serialDescriptor, E e4) {
        E2.l.e("<this>", serialDescriptor);
        E2.l.e("module", e4);
        if (!E2.l.a(serialDescriptor.c(), b3.g.f7109j)) {
            return serialDescriptor.g() ? d(serialDescriptor.k(0), e4) : serialDescriptor;
        }
        android.support.v4.media.session.b.L(serialDescriptor);
        return serialDescriptor;
    }

    public static final byte e(char c4) {
        if (c4 < '~') {
            return c.f7907b[c4];
        }
        return (byte) 0;
    }

    public static final String f(e3.c cVar, SerialDescriptor serialDescriptor) {
        E2.l.e("<this>", serialDescriptor);
        E2.l.e("json", cVar);
        for (Annotation annotation : serialDescriptor.d()) {
            if (annotation instanceof e3.g) {
                return ((e3.g) annotation).discriminator();
            }
        }
        return cVar.f7710a.f7744j;
    }

    public static final void g(e3.c cVar, N1.h hVar, KSerializer kSerializer, Object obj) {
        E2.l.e("json", cVar);
        E2.l.e("serializer", kSerializer);
        new r(cVar.f7710a.f7739e ? new g(hVar, cVar) : new d(hVar), cVar, w.OBJ, new r[w.f7964k.a()]).k(kSerializer, obj);
    }

    public static final int h(SerialDescriptor serialDescriptor, e3.c cVar, String str) {
        E2.l.e("<this>", serialDescriptor);
        E2.l.e("json", cVar);
        E2.l.e("name", str);
        e3.h hVar = cVar.f7710a;
        boolean z3 = hVar.f7747m;
        m mVar = f7919a;
        G g4 = cVar.f7712c;
        if (z3 && E2.l.a(serialDescriptor.c(), b3.g.f7110k)) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            E2.l.d("toLowerCase(...)", lowerCase);
            Y0 y3 = new Y0(serialDescriptor, cVar, 8);
            g4.getClass();
            Object objI = g4.i(serialDescriptor, mVar);
            if (objI == null) {
                objI = y3.a();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) g4.f30e;
                Object concurrentHashMap2 = concurrentHashMap.get(serialDescriptor);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap(2);
                    concurrentHashMap.put(serialDescriptor, concurrentHashMap2);
                }
                ((Map) concurrentHashMap2).put(mVar, objI);
            }
            Integer num = (Integer) ((Map) objI).get(lowerCase);
            if (num != null) {
                return num.intValue();
            }
            return -3;
        }
        k(cVar, serialDescriptor);
        int iA = serialDescriptor.a(str);
        if (iA != -3 || !hVar.f7746l) {
            return iA;
        }
        Y0 y4 = new Y0(serialDescriptor, cVar, 8);
        g4.getClass();
        Object objI2 = g4.i(serialDescriptor, mVar);
        if (objI2 == null) {
            objI2 = y4.a();
            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) g4.f30e;
            Object concurrentHashMap4 = concurrentHashMap3.get(serialDescriptor);
            if (concurrentHashMap4 == null) {
                concurrentHashMap4 = new ConcurrentHashMap(2);
                concurrentHashMap3.put(serialDescriptor, concurrentHashMap4);
            }
            ((Map) concurrentHashMap4).put(mVar, objI2);
        }
        Integer num2 = (Integer) ((Map) objI2).get(str);
        if (num2 != null) {
            return num2.intValue();
        }
        return -3;
    }

    public static final void i(t tVar, String str) {
        E2.l.e("entity", str);
        tVar.m("Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.", tVar.f7952a - 1);
        throw null;
    }

    public static final CharSequence j(CharSequence charSequence, int i4) {
        E2.l.e("<this>", charSequence);
        if (charSequence.length() < 200) {
            return charSequence;
        }
        if (i4 == -1) {
            int length = charSequence.length() - 60;
            if (length <= 0) {
                return charSequence;
            }
            return "....." + charSequence.subSequence(length, charSequence.length()).toString();
        }
        int i5 = i4 - 30;
        int i6 = i4 + 30;
        String str = i5 <= 0 ? "" : ".....";
        String str2 = i6 >= charSequence.length() ? "" : ".....";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (i5 < 0) {
            i5 = 0;
        }
        int length2 = charSequence.length();
        if (i6 > length2) {
            i6 = length2;
        }
        sb.append(charSequence.subSequence(i5, i6).toString());
        sb.append(str2);
        return sb.toString();
    }

    public static final void k(e3.c cVar, SerialDescriptor serialDescriptor) {
        E2.l.e("<this>", serialDescriptor);
        E2.l.e("json", cVar);
        E2.l.a(serialDescriptor.c(), b3.h.f7111j);
    }

    public static final w l(e3.c cVar, SerialDescriptor serialDescriptor) {
        E2.l.e("<this>", cVar);
        E2.l.e("desc", serialDescriptor);
        p3.d dVarC = serialDescriptor.c();
        if (dVarC instanceof b3.c) {
            return w.POLY_OBJ;
        }
        if (E2.l.a(dVarC, b3.h.f7112k)) {
            return w.LIST;
        }
        if (!E2.l.a(dVarC, b3.h.f7113l)) {
            return w.OBJ;
        }
        SerialDescriptor serialDescriptorD = d(serialDescriptor.k(0), cVar.f7711b);
        p3.d dVarC2 = serialDescriptorD.c();
        if ((dVarC2 instanceof b3.e) || E2.l.a(dVarC2, b3.g.f7110k)) {
            return w.MAP;
        }
        if (cVar.f7710a.f7738d) {
            return w.LIST;
        }
        throw new i("Value of type '" + serialDescriptorD.b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + serialDescriptorD.c() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final void m(t tVar, Number number) {
        t.n(tVar, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    public static final String n(byte b4) {
        if (b4 == 1) {
            return "quotation mark '\"'";
        }
        if (b4 == 2) {
            return "string escape sequence '\\'";
        }
        if (b4 == 4) {
            return "comma ','";
        }
        if (b4 == 5) {
            return "colon ':'";
        }
        if (b4 == 6) {
            return "start of the object '{'";
        }
        if (b4 == 7) {
            return "end of the object '}'";
        }
        if (b4 == 8) {
            return "start of the array '['";
        }
        if (b4 == 9) {
            return "end of the array ']'";
        }
        if (b4 == 10) {
            return "end of the input";
        }
        return b4 == 127 ? "invalid token" : "valid token";
    }
}
