package p081v0;

import E2.w;
import J.C0120l0;
import J.C0147z0;
import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.EnumC0179x;
import Q2.InterfaceC0162f;
import V2.c;
import android.view.View;
import androidx.lifecycle.EnumC0420n;
import androidx.lifecycle.InterfaceC0425t;
import androidx.lifecycle.r;
import java.util.ArrayList;
import p064q2.y;
import p079u2.d;

/* JADX INFO: loaded from: classes.dex */
public final class c1 implements r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f11880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0120l0 f11881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0147z0 f11882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f11883g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f11884h;

    public c1(c cVar, C0120l0 c0120l0, C0147z0 c0147z0, w wVar, View view) {
        this.f11880d = cVar;
        this.f11881e = c0120l0;
        this.f11882f = c0147z0;
        this.f11883g = wVar;
        this.f11884h = view;
    }

    @Override // androidx.lifecycle.r
    public final void f(InterfaceC0425t interfaceC0425t, EnumC0420n enumC0420n) {
        boolean z3;
        int i4 = Z0.f11852a[enumC0420n.ordinal()];
        InterfaceC0162f interfaceC0162fT = null;
        if (i4 == 1) {
            AbstractC0180y.q(this.f11880d, null, EnumC0179x.f2999g, new b1(this.f11883g, this.f11882f, interfaceC0425t, this, this.f11884h, null), 1);
            return;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    return;
                }
                this.f11882f.s();
                return;
            } else {
                C0147z0 c0147z0 = this.f11882f;
                synchronized (c0147z0.f2180b) {
                    c0147z0.f2195q = true;
                }
                return;
            }
        }
        C0120l0 c0120l0 = this.f11881e;
        if (c0120l0 != null) {
            I1.c cVar = (I1.c) c0120l0.f2027f;
            synchronized (cVar.f1788b) {
                try {
                    synchronized (cVar.f1788b) {
                        z3 = cVar.f1787a;
                    }
                    if (!z3) {
                        ArrayList arrayList = (ArrayList) cVar.f1789c;
                        cVar.f1789c = (ArrayList) cVar.f1790d;
                        cVar.f1790d = arrayList;
                        cVar.f1787a = true;
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            ((d) arrayList.get(i5)).resumeWith(y.f10150a);
                        }
                        arrayList.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        C0147z0 c0147z1 = this.f11882f;
        synchronized (c0147z1.f2180b) {
            if (c0147z1.f2195q) {
                c0147z1.f2195q = false;
                interfaceC0162fT = c0147z1.t();
            }
        }
        if (interfaceC0162fT != null) {
            ((C0164h) interfaceC0162fT).resumeWith(y.f10150a);
        }
    }
}
