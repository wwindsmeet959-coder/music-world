package G;

import J.C0116j0;
import J.InterfaceC0102c0;
import p009c0.U;
import p053o.d0;

/* JADX INFO: loaded from: classes.dex */
public final class t extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f1250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p053o.M f1251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f1252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d0 f1253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d0 f1254i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z3, p053o.M m4, InterfaceC0102c0 interfaceC0102c0, d0 d0Var, d0 d0Var2) {
        super(1);
        this.f1250e = z3;
        this.f1251f = m4;
        this.f1252g = interfaceC0102c0;
        this.f1253h = d0Var;
        this.f1254i = d0Var2;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        float fFloatValue;
        p009c0.M m4 = (p009c0.M) obj;
        p053o.M m5 = this.f1251f;
        float fFloatValue2 = 0.8f;
        d0 d0Var = this.f1253h;
        float fFloatValue3 = 1.0f;
        C0116j0 c0116j0 = m5.f9197c;
        boolean z3 = this.f1250e;
        if (z3) {
            fFloatValue = ((Boolean) c0116j0.getValue()).booleanValue() ? 1.0f : 0.8f;
        } else {
            fFloatValue = ((Number) d0Var.f9313k.getValue()).floatValue();
        }
        m4.j(fFloatValue);
        if (!z3) {
            fFloatValue2 = ((Number) d0Var.f9313k.getValue()).floatValue();
        } else if (((Boolean) c0116j0.getValue()).booleanValue()) {
            fFloatValue2 = 1.0f;
        }
        m4.k(fFloatValue2);
        if (!z3) {
            fFloatValue3 = ((Number) this.f1254i.f9313k.getValue()).floatValue();
        } else if (!((Boolean) c0116j0.getValue()).booleanValue()) {
            fFloatValue3 = 0.0f;
        }
        m4.c(fFloatValue3);
        m4.z(((U) this.f1252g.getValue()).f7259a);
        return p064q2.y.f10150a;
    }
}
