package d3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: renamed from: d3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0568c extends AbstractC0579n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0567b f7613b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0568c(KSerializer kSerializer) {
        super(kSerializer);
        E2.l.e("element", kSerializer);
        SerialDescriptor descriptor = kSerializer.getDescriptor();
        E2.l.e("elementDesc", descriptor);
        this.f7613b = new C0567b(descriptor);
    }

    @Override // d3.AbstractC0566a
    public final Object a() {
        return new ArrayList();
    }

    @Override // d3.AbstractC0566a
    public final int b(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        E2.l.e("<this>", arrayList);
        return arrayList.size();
    }

    @Override // d3.AbstractC0566a
    public final Iterator c(Object obj) {
        Collection collection = (Collection) obj;
        E2.l.e("<this>", collection);
        return collection.iterator();
    }

    @Override // d3.AbstractC0566a
    public final int d(Object obj) {
        Collection collection = (Collection) obj;
        E2.l.e("<this>", collection);
        return collection.size();
    }

    @Override // d3.AbstractC0566a
    public final Object g(Object obj) {
        E2.l.e("<this>", null);
        return new ArrayList((Collection) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.f7613b;
    }

    @Override // d3.AbstractC0566a
    public final Object h(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        E2.l.e("<this>", arrayList);
        return arrayList;
    }

    @Override // d3.AbstractC0579n
    public final void i(Object obj, int i4, Object obj2) {
        ArrayList arrayList = (ArrayList) obj;
        E2.l.e("<this>", arrayList);
        arrayList.add(i4, obj2);
    }
}
