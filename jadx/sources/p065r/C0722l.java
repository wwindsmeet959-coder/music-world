package p065r;

import D2.e;
import E2.t;
import Q2.InterfaceC0178w;
import java.util.concurrent.CancellationException;
import p053o.AbstractC0644e;
import p053o.C0640a;
import p053o.C0652m;
import p053o.C0660v;
import p053o.C0661w;
import p053o.o0;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: r.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0722l extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f10429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0652m f10430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f10432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0724m f10433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0734r0 f10434i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0722l(float f4, C0724m c0724m, C0734r0 c0734r0, d dVar) {
        super(2, dVar);
        this.f10432g = f4;
        this.f10433h = c0724m;
        this.f10434i = c0734r0;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new C0722l(this.f10432g, this.f10433h, this.f10434i, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0722l) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        float f4;
        t tVar;
        C0652m c0652m;
        Object obj2 = a.f12117d;
        int i4 = this.f10431f;
        if (i4 == 0) {
            p064q2.a.e(obj);
            f4 = this.f10432g;
            if (Math.abs(f4) > 1.0f) {
                tVar = new t();
                tVar.f878d = f4;
                t tVar2 = new t();
                C0652m c0652mB = AbstractC0644e.b(f4, 28);
                try {
                    C0724m c0724m = this.f10433h;
                    C0661w c0661w = c0724m.f10439a;
                    C0640a c0640a = new C0640a(tVar2, this.f10434i, tVar, c0724m, 2);
                    this.f10429d = tVar;
                    this.f10430e = c0652mB;
                    this.f10431f = 1;
                    Object objC = AbstractC0644e.c(c0652mB, new C0660v(c0661w, o0.f9387a, c0652mB.f9374e.getValue(), c0652mB.f9375f), Long.MIN_VALUE, c0640a, this);
                    if (objC != obj2) {
                        objC = y.f10150a;
                    }
                    if (objC == obj2) {
                        return obj2;
                    }
                } catch (CancellationException unused) {
                    c0652m = c0652mB;
                    tVar.f878d = ((Number) c0652m.f9373d.f9384b.invoke(c0652m.f9375f)).floatValue();
                }
                f4 = tVar.f878d;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0652m = this.f10430e;
            tVar = this.f10429d;
            try {
                p064q2.a.e(obj);
            } catch (CancellationException unused2) {
                tVar.f878d = ((Number) c0652m.f9373d.f9384b.invoke(c0652m.f9375f)).floatValue();
            }
            f4 = tVar.f878d;
        }
        return new Float(f4);
    }
}
