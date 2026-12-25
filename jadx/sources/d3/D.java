package d3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes.dex */
public final class D extends AbstractC0566a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f7566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final KSerializer f7567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f7568c;

    public D(KSerializer kSerializer, KSerializer kSerializer2) {
        E2.l.e("kSerializer", kSerializer);
        E2.l.e("vSerializer", kSerializer2);
        this.f7566a = kSerializer;
        this.f7567b = kSerializer2;
        SerialDescriptor descriptor = kSerializer.getDescriptor();
        SerialDescriptor descriptor2 = kSerializer2.getDescriptor();
        E2.l.e("keyDesc", descriptor);
        E2.l.e("valueDesc", descriptor2);
        this.f7568c = new C("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
    }

    @Override // d3.AbstractC0566a
    public final Object a() {
        return new LinkedHashMap();
    }

    @Override // d3.AbstractC0566a
    public final int b(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        E2.l.e("<this>", linkedHashMap);
        return linkedHashMap.size() * 2;
    }

    @Override // d3.AbstractC0566a
    public final Iterator c(Object obj) {
        Map map = (Map) obj;
        E2.l.e("<this>", map);
        return map.entrySet().iterator();
    }

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        Map map = (Map) obj;
        E2.l.e("<this>", map);
        return map.size();
    }

    @Override // d3.AbstractC0566a
    public final void f(c3.a aVar, int i4, Object obj, boolean z3) {
        int iM;
        Map map = (Map) obj;
        E2.l.e("builder", map);
        Object objT = aVar.t(getDescriptor(), i4, this.f7566a, null);
        if (z3) {
            iM = aVar.m(getDescriptor());
            if (iM != i4 + 1) {
                throw new IllegalArgumentException(p046m0.a.d(i4, iM, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
            }
        } else {
            iM = i4 + 1;
        }
        boolean zContainsKey = map.containsKey(objT);
        KSerializer kSerializer = this.f7567b;
        map.put(objT, (!zContainsKey || (kSerializer.getDescriptor().c() instanceof b3.e)) ? aVar.t(getDescriptor(), iM, kSerializer, null) : aVar.t(getDescriptor(), iM, kSerializer, p067r2.x.l(objT, map)));
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        E2.l.e("<this>", null);
        return new LinkedHashMap((Map) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f7568c;
    }

    @Override // d3.AbstractC0566a
    public final Object h(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        E2.l.e("<this>", linkedHashMap);
        return linkedHashMap;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        d(obj);
        SerialDescriptor descriptor = getDescriptor();
        c3.b bVarR = ((f3.r) encoder).r(descriptor);
        Iterator itC = c(obj);
        int i4 = 0;
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i5 = i4 + 1;
            f3.r rVar = (f3.r) bVarR;
            rVar.x(getDescriptor(), i4, this.f7566a, key);
            i4 += 2;
            rVar.x(getDescriptor(), i5, this.f7567b, value);
        }
        bVarR.b(descriptor);
    }
}
