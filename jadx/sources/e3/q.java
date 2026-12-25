package e3;

import d3.C;
import d3.a0;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p067r2.t;

/* JADX INFO: loaded from: classes.dex */
public final class q implements SerialDescriptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f7762b = new q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f7763c = "kotlinx.serialization.json.JsonObject";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f7764a;

    public q() {
        a0 a0Var = a0.f7609a;
        j jVar = j.f7752a;
        a0 a0Var2 = a0.f7609a;
        j jVar2 = j.f7752a;
        SerialDescriptor descriptor = a0Var2.getDescriptor();
        SerialDescriptor descriptor2 = jVar2.getDescriptor();
        E2.l.e("keyDesc", descriptor);
        E2.l.e("valueDesc", descriptor2);
        this.f7764a = new C("kotlin.collections.LinkedHashMap", descriptor, descriptor2);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int a(String str) {
        E2.l.e("name", str);
        return this.f7764a.a(str);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return f7763c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final p3.d c() {
        this.f7764a.getClass();
        return b3.h.f7113l;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List d() {
        this.f7764a.getClass();
        return t.f10570d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        this.f7764a.getClass();
        return 2;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i4) {
        this.f7764a.getClass();
        return String.valueOf(i4);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean g() {
        this.f7764a.getClass();
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i() {
        this.f7764a.getClass();
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List j(int i4) {
        this.f7764a.j(i4);
        return t.f10570d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor k(int i4) {
        return this.f7764a.k(i4);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean l(int i4) {
        this.f7764a.l(i4);
        return false;
    }
}
