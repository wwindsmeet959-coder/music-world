package p081v0;

import A.H;
import J0.x;
import Q2.AbstractC0180y;
import Q2.InterfaceC0178w;
import V.t;
import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import p079u2.i;
import p080v.M;
import p083v2.a;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class Q implements InterfaceC0178w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f11816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f11817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0178w f11818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f11819g = new AtomicReference(null);

    public Q(View view, x xVar, InterfaceC0178w interfaceC0178w) {
        this.f11816d = view;
        this.f11817e = xVar;
        this.f11818f = interfaceC0178w;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(H h4, c cVar) {
        O o4;
        if (cVar instanceof O) {
            o4 = (O) cVar;
            int i4 = o4.f11792f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o4.f11792f = i4 - Integer.MIN_VALUE;
            } else {
                o4 = new O(this, cVar);
            }
        } else {
            o4 = new O(this, cVar);
        }
        Object obj = o4.f11790d;
        a aVar = a.f12117d;
        int i5 = o4.f11792f;
        if (i5 == 0) {
            p064q2.a.e(obj);
            AtomicReference atomicReference = this.f11819g;
            M m4 = new M(h4, this, 3);
            P p4 = new P(this, null);
            o4.f11792f = 1;
            if (AbstractC0180y.e(new t(m4, atomicReference, p4, null), o4) == aVar) {
                return;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        throw new B1.c();
    }

    @Override // Q2.InterfaceC0178w
    public final i n() {
        return this.f11818f.n();
    }
}
