package p081v0;

import D2.e;
import J.C0137u0;
import J.C0147z0;
import Q2.InterfaceC0178w;
import T2.F;
import android.view.View;
import com.ar.music.app.R;
import p064q2.y;
import p079u2.d;
import p083v2.a;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class W0 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0147z0 f11843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f11844f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(C0147z0 c0147z0, View view, d dVar) {
        super(2, dVar);
        this.f11843e = c0147z0;
        this.f11844f = view;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        return new W0(this.f11843e, this.f11844f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((W0) create((InterfaceC0178w) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f12117d;
        int i4 = this.f11842d;
        y yVar = y.f10150a;
        C0147z0 c0147z0 = this.f11843e;
        View view = this.f11844f;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                this.f11842d = 1;
                Object objI = F.i(c0147z0.f2196r, new C0137u0(2, null), this);
                if (objI != aVar) {
                    objI = yVar;
                }
                if (objI == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
            }
            if (f1.b(view) == c0147z0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return yVar;
        } catch (Throwable th) {
            if (f1.b(view) == c0147z0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th;
        }
    }
}
