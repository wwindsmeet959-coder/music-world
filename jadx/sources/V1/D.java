package V1;

import Q2.InterfaceC0178w;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import p013d1.C0555h;

/* JADX INFO: loaded from: classes.dex */
public final class D extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f3771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f3772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f3773f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(Activity activity, boolean z3, boolean z4, p079u2.d dVar) {
        super(2, dVar);
        this.f3771d = activity;
        this.f3772e = z3;
        this.f3773f = z4;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new D(this.f3771d, this.f3772e, this.f3773f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        D d4 = (D) create((InterfaceC0178w) obj, (p079u2.d) obj2);
        p064q2.y yVar = p064q2.y.f10150a;
        d4.invokeSuspend(yVar);
        return yVar;
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        p013d1.S p4;
        p064q2.a.e(obj);
        p064q2.y yVar = p064q2.y.f10150a;
        Activity activity = this.f3771d;
        if (activity == null) {
            return yVar;
        }
        Window window = activity.getWindow();
        View decorView = activity.getWindow().getDecorView();
        if (Build.VERSION.SDK_INT >= 30) {
            new C0555h(23, decorView).f7531f = decorView;
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            p4 = new p013d1.Q(window);
        } else {
            p4 = i4 >= 30 ? new p013d1.P(window) : new p013d1.O(window);
        }
        boolean z3 = this.f3773f;
        boolean z4 = this.f3772e;
        p4.r(!(z4 ? z3 : false));
        p4.q(!(z4 ? z3 : false));
        return yVar;
    }
}
