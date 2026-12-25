package f3;

import d3.d0;
import d3.g0;
import d3.j0;
import d3.m0;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p067r2.A;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f7951a = A.p(g0.f7628b, j0.f7636b, d0.f7618b, m0.f7646b);

    public static final boolean a(SerialDescriptor serialDescriptor) {
        E2.l.e("<this>", serialDescriptor);
        return serialDescriptor.g() && f7951a.contains(serialDescriptor);
    }
}
