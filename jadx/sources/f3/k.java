package f3;

import d3.C0583s;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0583s f7917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7918b;

    public k(SerialDescriptor serialDescriptor) {
        E2.l.e("descriptor", serialDescriptor);
        this.f7917a = new C0583s(serialDescriptor, new j(2, this, k.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0, 0));
    }
}
