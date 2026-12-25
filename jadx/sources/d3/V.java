package d3;

import java.util.List;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class V implements SerialDescriptor, InterfaceC0575j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SerialDescriptor f7601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f7603c;

    public V(SerialDescriptor serialDescriptor) {
        E2.l.e("original", serialDescriptor);
        this.f7601a = serialDescriptor;
        this.f7602b = serialDescriptor.b() + '?';
        this.f7603c = M.b(serialDescriptor);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        E2.l.e("name", str);
        return this.f7601a.a(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return this.f7602b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final p3.d c() {
        return this.f7601a.c();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List d() {
        return this.f7601a.d();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.f7601a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof V) {
            return E2.l.a(this.f7601a, ((V) obj).f7601a);
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i4) {
        return this.f7601a.f(i4);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean g() {
        return this.f7601a.g();
    }

    @Override // d3.InterfaceC0575j
    public final Set h() {
        return this.f7603c;
    }

    public final int hashCode() {
        return this.f7601a.hashCode() * 31;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i() {
        return true;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List j(int i4) {
        return this.f7601a.j(i4);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor k(int i4) {
        return this.f7601a.k(i4);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean l(int i4) {
        return this.f7601a.l(i4);
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap kotlinx.serialization.descriptors.SerialDescriptor:IGET), 63 */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7601a);
        sb.append('?');
        return sb.toString();
    }
}
