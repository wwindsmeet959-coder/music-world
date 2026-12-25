package e3;

import d3.C0567b;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class d implements SerialDescriptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f7713b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f7714c = "kotlinx.serialization.json.JsonArray";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0567b f7715a;

    public d() {
        SerialDescriptor descriptor = j.f7752a.getDescriptor();
        E2.l.e("elementDesc", descriptor);
        this.f7715a = new C0567b(descriptor);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        E2.l.e("name", str);
        return this.f7715a.a(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return f7714c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final p3.d c() {
        this.f7715a.getClass();
        return b3.h.f7112k;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List d() {
        this.f7715a.getClass();
        return t.f10570d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        this.f7715a.getClass();
        return 1;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i4) {
        this.f7715a.getClass();
        return String.valueOf(i4);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean g() {
        this.f7715a.getClass();
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i() {
        this.f7715a.getClass();
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List j(int i4) {
        this.f7715a.j(i4);
        return t.f10570d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor k(int i4) {
        return this.f7715a.k(i4);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean l(int i4) {
        this.f7715a.l(i4);
        return false;
    }
}
