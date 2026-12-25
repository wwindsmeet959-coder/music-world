package p053o;

import D2.c;
import E2.s;
import N1.h;
import java.util.concurrent.CancellationException;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: renamed from: o.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0641b extends i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0652m f9281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f9282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0643d f9284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f9285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Z f9286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f9287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f9288k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0641b(C0643d c0643d, Object obj, Z z3, long j4, c cVar, d dVar) {
        super(1, dVar);
        this.f9284g = c0643d;
        this.f9285h = obj;
        this.f9286i = z3;
        this.f9287j = j4;
        this.f9288k = cVar;
    }

    @Override // w2.a
    public final d create(d dVar) {
        return new C0641b(this.f9284g, this.f9285h, this.f9286i, this.f9287j, this.f9288k, dVar);
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        return ((C0641b) create((d) obj)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        s sVar;
        C0652m c0652m;
        a aVar = a.f12117d;
        int i4 = this.f9283f;
        int i5 = 1;
        C0643d c0643d = this.f9284g;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                c0643d.f9298c.f9375f = (r) c0643d.f9296a.f9383a.invoke(this.f9285h);
                Z z3 = this.f9286i;
                c0643d.f9300e.setValue(z3.f9265c);
                c0643d.f9299d.setValue(Boolean.TRUE);
                C0652m c0652m2 = c0643d.f9298c;
                C0652m c0652m3 = new C0652m(c0652m2.f9373d, c0652m2.f9374e.getValue(), AbstractC0644e.f(c0652m2.f9375f), c0652m2.f9376g, Long.MIN_VALUE, c0652m2.f9378i);
                s sVar2 = new s();
                long j4 = this.f9287j;
                C0640a c0640a = new C0640a(c0643d, c0652m3, this.f9288k, sVar2, 0);
                this.f9281d = c0652m3;
                this.f9282e = sVar2;
                this.f9283f = 1;
                if (AbstractC0644e.c(c0652m3, z3, j4, c0640a, this) == aVar) {
                    return aVar;
                }
                sVar = sVar2;
                c0652m = c0652m3;
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sVar = this.f9282e;
                c0652m = this.f9281d;
                p064q2.a.e(obj);
            }
            if (!sVar.f877d) {
                i5 = 2;
            }
            C0643d.b(c0643d);
            return new h(c0652m, i5, 6);
        } catch (CancellationException e4) {
            C0643d.b(c0643d);
            throw e4;
        }
    }
}
