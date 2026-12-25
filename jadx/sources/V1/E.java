package V1;

import J.InterfaceC0102c0;
import Q2.InterfaceC0178w;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class E extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f3797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f3798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f3799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f3800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d.i f3801i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(Context context, S2 s3, InterfaceC0102c0 interfaceC0102c0, InterfaceC0102c0 interfaceC0102c1, d.i iVar, p079u2.d dVar) {
        super(2, dVar);
        this.f3797e = context;
        this.f3798f = s3;
        this.f3799g = interfaceC0102c0;
        this.f3800h = interfaceC0102c1;
        this.f3801i = iVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        E e4 = new E(this.f3797e, this.f3798f, this.f3799g, this.f3800h, this.f3801i, dVar);
        e4.f3796d = obj;
        return e4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        E e4 = (E) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        e4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p064q2.a.e(obj);
        boolean z3 = ((j4) this.f3799g.getValue()).f4698c;
        p064q2.y yVar = p064q2.y.f10150a;
        if (!z3) {
            return yVar;
        }
        Context context = this.f3797e;
        this.f3798f.y(p000a.a.a0(context, "android.permission.RECORD_AUDIO") == 0);
        if (Build.VERSION.SDK_INT >= 33) {
            InterfaceC0102c0 interfaceC0102c0 = this.f3800h;
            if (!((Boolean) interfaceC0102c0.getValue()).booleanValue()) {
                interfaceC0102c0.setValue(Boolean.TRUE);
                if (p000a.a.a0(context, "android.permission.POST_NOTIFICATIONS") != 0) {
                    try {
                        this.f3801i.o("android.permission.POST_NOTIFICATIONS");
                    } catch (Throwable th) {
                        p064q2.a.b(th);
                    }
                }
            }
        }
        return yVar;
    }
}
