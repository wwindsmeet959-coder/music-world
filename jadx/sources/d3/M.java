package d3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SerialDescriptor[] f7581a = new SerialDescriptor[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final KSerializer[] f7582b = new KSerializer[0];

    public static final C0588x a(String str, KSerializer kSerializer) {
        return new C0588x(str, new C0589y(kSerializer));
    }

    public static final Set b(SerialDescriptor serialDescriptor) {
        E2.l.e("<this>", serialDescriptor);
        if (serialDescriptor instanceof InterfaceC0575j) {
            return ((InterfaceC0575j) serialDescriptor).h();
        }
        HashSet hashSet = new HashSet(serialDescriptor.e());
        int iE = serialDescriptor.e();
        for (int i4 = 0; i4 < iE; i4++) {
            hashSet.add(serialDescriptor.f(i4));
        }
        return hashSet;
    }

    public static final SerialDescriptor[] c(List list) {
        SerialDescriptor[] serialDescriptorArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? f7581a : serialDescriptorArr;
    }

    public static final int d(SerialDescriptor serialDescriptor, SerialDescriptor[] serialDescriptorArr) {
        E2.l.e("<this>", serialDescriptor);
        E2.l.e("typeParams", serialDescriptorArr);
        int iHashCode = (serialDescriptor.b().hashCode() * 31) + Arrays.hashCode(serialDescriptorArr);
        int iE = serialDescriptor.e();
        int i4 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iE > 0)) {
                break;
            }
            int i5 = iE - 1;
            int i6 = i4 * 31;
            String strB = serialDescriptor.k(serialDescriptor.e() - iE).b();
            if (strB != null) {
                iHashCode2 = strB.hashCode();
            }
            i4 = i6 + iHashCode2;
            iE = i5;
        }
        int iE2 = serialDescriptor.e();
        int iHashCode3 = 1;
        while (true) {
            if (!(iE2 > 0)) {
                return (((iHashCode * 31) + i4) * 31) + iHashCode3;
            }
            int i7 = iE2 - 1;
            int i8 = iHashCode3 * 31;
            p3.d dVarC = serialDescriptor.k(serialDescriptor.e() - iE2).c();
            iHashCode3 = i8 + (dVarC != null ? dVarC.hashCode() : 0);
            iE2 = i7;
        }
    }

    public static final void e(int i4, int i5, SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        ArrayList arrayList = new ArrayList();
        int i6 = (~i4) & i5;
        for (int i7 = 0; i7 < 32; i7++) {
            if ((i6 & 1) != 0) {
                arrayList.add(serialDescriptor.f(i7));
            }
            i6 >>>= 1;
        }
        String strB = serialDescriptor.b();
        E2.l.e("serialName", strB);
        throw new Z2.a(arrayList, arrayList.size() == 1 ? "Field '" + ((String) arrayList.get(0)) + "' is required for type with serial name '" + strB + "', but it was missing" : "Fields " + arrayList + " are required for type with serial name '" + strB + "', but they were missing", null);
    }

    public static final void f(String str, L2.b bVar) {
        String string;
        E2.l.e("baseClass", bVar);
        StringBuilder sb = new StringBuilder("in the polymorphic scope of '");
        E2.f fVar = (E2.f) bVar;
        sb.append(fVar.b());
        sb.append('\'');
        String string2 = sb.toString();
        if (str == null) {
            string = "Class discriminator was missing and no default serializers were registered " + string2 + '.';
        } else {
            StringBuilder sbQ = B.j.q("Serializer for subclass '", str, "' is not found ", string2, ".\nCheck if class with serial name '");
            p046m0.a.l(sbQ, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbQ.append(fVar.b());
            sbQ.append("' has to be sealed and '@Serializable'.");
            string = sbQ.toString();
        }
        throw new Z2.c(string);
    }
}
