package com.google.common.util.concurrent;

import I0.C0091h;
import Q2.AbstractC0174s;
import Q2.AbstractC0180y;
import Q2.C0164h;
import Q2.O;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f7378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f7379f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ u(Object obj, Object obj2, int i4) {
        this.f7377d = i4;
        this.f7378e = obj;
        this.f7379f = obj2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: com.google.common.util.concurrent.A */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thTryInternalFastPathGetFailure;
        switch (this.f7377d) {
            case 0:
                A a3 = (A) this.f7378e;
                boolean z3 = a3 instanceof p014d2.a;
                t tVar = (t) this.f7379f;
                if (z3 && (thTryInternalFastPathGetFailure = ((p014d2.a) a3).tryInternalFastPathGetFailure()) != null) {
                    tVar.onFailure(thTryInternalFastPathGetFailure);
                } else {
                    try {
                        tVar.onSuccess(android.support.v4.media.session.b.N(a3));
                    } catch (ExecutionException e4) {
                        tVar.onFailure(e4.getCause());
                        return;
                    } catch (Throwable th) {
                        tVar.onFailure(th);
                        return;
                    }
                }
                break;
            case 1:
                ((C0164h) this.f7379f).B((O) this.f7378e);
                break;
            case 2:
                ((C0164h) this.f7378e).B((R2.d) this.f7379f);
                break;
            case 3:
                int i4 = 0;
                while (true) {
                    try {
                        ((Runnable) this.f7378e).run();
                    } catch (Throwable th2) {
                        AbstractC0180y.l(th2, p079u2.j.f11434d);
                    }
                    V2.g gVar = (V2.g) this.f7379f;
                    Runnable runnableV = gVar.V();
                    if (runnableV == null) {
                        break;
                    } else {
                        this.f7378e = runnableV;
                        i4++;
                        if (i4 >= 16) {
                            AbstractC0174s abstractC0174s = gVar.f5105g;
                            if (abstractC0174s.T(gVar)) {
                                abstractC0174s.R(gVar, this);
                                break;
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                p013d1.v.g((View) this.f7378e);
                ((ValueAnimator) this.f7379f).start();
                break;
        }
    }

    public String toString() {
        switch (this.f7377d) {
            case 0:
                C0091h c0091h = new C0091h(u.class.getSimpleName());
                A.A a3 = new A.A(13, false);
                ((A.A) c0091h.f1746g).f1e = a3;
                c0091h.f1746g = a3;
                a3.f2f = (t) this.f7379f;
                return c0091h.toString();
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public u(V2.g gVar, Runnable runnable) {
        this.f7377d = 3;
        this.f7379f = gVar;
        this.f7378e = runnable;
    }

    public u(View view, p013d1.A a3, A.A a4, ValueAnimator valueAnimator) {
        this.f7377d = 4;
        this.f7378e = view;
        this.f7379f = valueAnimator;
    }
}
