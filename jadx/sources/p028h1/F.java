package p028h1;

import D2.c;
import E2.u;
import E2.w;
import java.io.Serializable;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class F extends i implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f8011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f8013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ P f8014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u f8015h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(w wVar, P p4, u uVar, d dVar) {
        super(1, dVar);
        this.f8013f = wVar;
        this.f8014g = p4;
        this.f8015h = uVar;
    }

    @Override // w2.a
    public final d create(d dVar) {
        return new F(this.f8013f, this.f8014g, this.f8015h, dVar);
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        return ((F) create((d) obj)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        w wVar;
        u uVar;
        a aVar = a.f12117d;
        int i4 = this.f8012e;
        u uVar2 = this.f8015h;
        w wVar2 = this.f8013f;
        P p4 = this.f8014g;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    wVar = (w) this.f8011d;
                    p064q2.a.e(obj);
                } else {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        uVar2 = (u) this.f8011d;
                        p064q2.a.e(obj);
                        uVar2.f879d = ((Number) obj).intValue();
                        return y.f10150a;
                    }
                    uVar = (u) this.f8011d;
                    p064q2.a.e(obj);
                }
                uVar.f879d = ((Number) obj).intValue();
                return y.f10150a;
            }
            p064q2.a.e(obj);
            this.f8011d = wVar2;
            this.f8012e = 1;
            obj = p4.h(this);
            if (obj == aVar) {
                return aVar;
            }
            wVar = wVar2;
            wVar.f881d = obj;
            Z zF = p4.f();
            this.f8011d = uVar2;
            this.f8012e = 2;
            obj = zF.a();
            if (obj == aVar) {
                return aVar;
            }
            uVar = uVar2;
            uVar.f879d = ((Number) obj).intValue();
            return y.f10150a;
        } catch (C0592b unused) {
            Object obj2 = wVar2.f881d;
            this.f8011d = uVar2;
            this.f8012e = 3;
            obj = p4.i(obj2, true, this);
            if (obj == aVar) {
                return aVar;
            }
        }
    }
}
