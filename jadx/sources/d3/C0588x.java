package d3;

import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: renamed from: d3.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0588x extends O {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f7669l;

    public C0588x(String str, C0589y c0589y) {
        super(str, c0589y, 1);
        this.f7669l = true;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, q2.f] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, q2.f] */
    @Override // d3.O
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0588x) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.f7585a.equals(serialDescriptor.b())) {
                C0588x c0588x = (C0588x) obj;
                if (c0588x.f7669l && Arrays.equals((SerialDescriptor[]) this.f7594j.getValue(), (SerialDescriptor[]) c0588x.f7594j.getValue())) {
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
        }
        return false;
    }

    @Override // d3.O, kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean g() {
        return this.f7669l;
    }

    @Override // d3.O
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
