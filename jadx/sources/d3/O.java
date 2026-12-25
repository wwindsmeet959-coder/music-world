package d3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public class O implements SerialDescriptor, InterfaceC0575j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0587w f7586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7588d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f7589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List[] f7590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f7591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f7592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f7593i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f7594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f7595k;

    public O(String str, InterfaceC0587w interfaceC0587w, int i4) {
        this.f7585a = str;
        this.f7586b = interfaceC0587w;
        this.f7587c = i4;
        String[] strArr = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            strArr[i5] = "[UNINITIALIZED]";
        }
        this.f7589e = strArr;
        int i6 = this.f7587c;
        this.f7590f = new List[i6];
        this.f7591g = new boolean[i6];
        this.f7592h = p067r2.u.f10571d;
        p064q2.g gVar = p064q2.g.f10125d;
        final int i7 = 0;
        this.f7593i = p064q2.a.c(gVar, new D2.a(this) { // from class: d3.N

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ O f7584e;

            {
                this.f7584e = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, q2.f] */
            @Override // D2.a
            public final Object a() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                switch (i7) {
                    case 0:
                        InterfaceC0587w interfaceC0587w2 = this.f7584e.f7586b;
                        return (interfaceC0587w2 == null || (kSerializerArrChildSerializers = interfaceC0587w2.childSerializers()) == null) ? M.f7582b : kSerializerArrChildSerializers;
                    case 1:
                        InterfaceC0587w interfaceC0587w3 = this.f7584e.f7586b;
                        if (interfaceC0587w3 == null || (kSerializerArrTypeParametersSerializers = interfaceC0587w3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return M.c(arrayList);
                    default:
                        O o4 = this.f7584e;
                        return Integer.valueOf(M.d(o4, (SerialDescriptor[]) o4.f7594j.getValue()));
                }
            }
        });
        final int i8 = 1;
        this.f7594j = p064q2.a.c(gVar, new D2.a(this) { // from class: d3.N

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ O f7584e;

            {
                this.f7584e = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, q2.f] */
            @Override // D2.a
            public final Object a() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                switch (i8) {
                    case 0:
                        InterfaceC0587w interfaceC0587w2 = this.f7584e.f7586b;
                        return (interfaceC0587w2 == null || (kSerializerArrChildSerializers = interfaceC0587w2.childSerializers()) == null) ? M.f7582b : kSerializerArrChildSerializers;
                    case 1:
                        InterfaceC0587w interfaceC0587w3 = this.f7584e.f7586b;
                        if (interfaceC0587w3 == null || (kSerializerArrTypeParametersSerializers = interfaceC0587w3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return M.c(arrayList);
                    default:
                        O o4 = this.f7584e;
                        return Integer.valueOf(M.d(o4, (SerialDescriptor[]) o4.f7594j.getValue()));
                }
            }
        });
        final int i9 = 2;
        this.f7595k = p064q2.a.c(gVar, new D2.a(this) { // from class: d3.N

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ O f7584e;

            {
                this.f7584e = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, q2.f] */
            @Override // D2.a
            public final Object a() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                switch (i9) {
                    case 0:
                        InterfaceC0587w interfaceC0587w2 = this.f7584e.f7586b;
                        return (interfaceC0587w2 == null || (kSerializerArrChildSerializers = interfaceC0587w2.childSerializers()) == null) ? M.f7582b : kSerializerArrChildSerializers;
                    case 1:
                        InterfaceC0587w interfaceC0587w3 = this.f7584e.f7586b;
                        if (interfaceC0587w3 == null || (kSerializerArrTypeParametersSerializers = interfaceC0587w3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return M.c(arrayList);
                    default:
                        O o4 = this.f7584e;
                        return Integer.valueOf(M.d(o4, (SerialDescriptor[]) o4.f7594j.getValue()));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        E2.l.e("name", str);
        Integer num = (Integer) this.f7592h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return this.f7585a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public p3.d c() {
        return b3.h.f7111j;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List d() {
        return p067r2.t.f10570d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.f7587c;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, q2.f] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof O) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.f7585a.equals(serialDescriptor.b()) && Arrays.equals((SerialDescriptor[]) this.f7594j.getValue(), (SerialDescriptor[]) ((O) obj).f7594j.getValue())) {
                int iE = serialDescriptor.e();
                int i4 = this.f7587c;
                if (i4 == iE) {
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (E2.l.a(k(i5).b(), serialDescriptor.k(i5).b()) && E2.l.a(k(i5).c(), serialDescriptor.k(i5).c())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i4) {
        return this.f7589e[i4];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public boolean g() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // d3.InterfaceC0575j
    public final Set h() {
        return this.f7592h.keySet();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, q2.f] */
    public int hashCode() {
        return ((Number) this.f7595k.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List j(int i4) {
        List list = this.f7590f[i4];
        return list == null ? p067r2.t.f10570d : list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, q2.f] */
    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor k(int i4) {
        return ((KSerializer[]) this.f7593i.getValue())[i4].getDescriptor();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean l(int i4) {
        return this.f7591g[i4];
    }

    public final void m(String str, boolean z3) {
        E2.l.e("name", str);
        int i4 = this.f7588d + 1;
        this.f7588d = i4;
        String[] strArr = this.f7589e;
        strArr[i4] = str;
        this.f7591g[i4] = z3;
        this.f7590f[i4] = null;
        if (i4 == this.f7587c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i5 = 0; i5 < length; i5++) {
                map.put(strArr[i5], Integer.valueOf(i5));
            }
            this.f7592h = map;
        }
    }

    public String toString() {
        return p067r2.l.M(E1.b.h0(0, this.f7587c), ", ", this.f7585a.concat("("), ")", new I1.b(11, this), 24);
    }
}
