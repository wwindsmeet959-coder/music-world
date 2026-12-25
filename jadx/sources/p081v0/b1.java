package p081v0;

import D2.e;
import E2.w;
import J.C0103d;
import J.C0141w0;
import J.C0145y0;
import J.C0147z0;
import Q2.AbstractC0180y;
import Q2.B;
import Q2.InterfaceC0178w;
import Q2.X;
import T2.O;
import android.view.View;
import androidx.lifecycle.InterfaceC0425t;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class b1 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f11869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f11870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0147z0 f11871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0425t f11872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c1 f11873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f11874j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(w wVar, C0147z0 c0147z0, InterfaceC0425t interfaceC0425t, c1 c1Var, View view, d dVar) {
        super(2, dVar);
        this.f11870f = wVar;
        this.f11871g = c0147z0;
        this.f11872h = interfaceC0425t;
        this.f11873i = c1Var;
        this.f11874j = view;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        b1 b1Var = new b1(this.f11870f, this.f11871g, this.f11872h, this.f11873i, this.f11874j, dVar);
        b1Var.f11869e = obj;
        return b1Var;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b1) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        X x3;
        B bQ;
        a aVar = a.f12117d;
        int i4 = this.f11868d;
        InterfaceC0425t interfaceC0425t = this.f11872h;
        y yVar = y.f10150a;
        c1 c1Var = this.f11873i;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x3 = (X) this.f11869e;
            try {
                p064q2.a.e(obj);
                if (x3 != null) {
                    x3.b(null);
                }
                interfaceC0425t.a().i(c1Var);
                return yVar;
            } catch (Throwable th) {
                th = th;
                if (x3 != null) {
                    x3.b(null);
                }
                interfaceC0425t.a().i(c1Var);
                throw th;
            }
        }
        p064q2.a.e(obj);
        InterfaceC0178w interfaceC0178w = (InterfaceC0178w) this.f11869e;
        try {
            C0898t0 c0898t0 = (C0898t0) this.f11870f.f881d;
            if (c0898t0 != null) {
                O oA = f1.a(this.f11874j.getContext().getApplicationContext());
                c0898t0.f12082d.i(((Number) oA.getValue()).floatValue());
                bQ = AbstractC0180y.q(interfaceC0178w, null, null, new a1(oA, c0898t0, null), 3);
            } else {
                bQ = null;
            }
            try {
                C0147z0 c0147z0 = this.f11871g;
                this.f11869e = bQ;
                this.f11868d = 1;
                Object objY = AbstractC0180y.y(c0147z0.f2179a, new C0141w0(c0147z0, new C0145y0(c0147z0, null), C0103d.I(getContext()), null), this);
                if (objY != aVar) {
                    objY = yVar;
                }
                if (objY != aVar) {
                    objY = yVar;
                }
                if (objY == aVar) {
                    return aVar;
                }
                x3 = bQ;
                if (x3 != null) {
                    x3.b(null);
                }
                interfaceC0425t.a().i(c1Var);
                return yVar;
            } catch (Throwable th2) {
                x3 = bQ;
                th = th2;
                if (x3 != null) {
                    x3.b(null);
                }
                interfaceC0425t.a().i(c1Var);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            x3 = null;
        }
    }
}
