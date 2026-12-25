package J;

import Q2.C0164h;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class C implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1833d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0164h f1834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D2.c f1835f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C(D2.c cVar, C0164h c0164h) {
        this.f1834e = c0164h;
        this.f1835f = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) {
        Object objB;
        Object objB2;
        C0164h c0164h = this.f1834e;
        D2.c cVar = this.f1835f;
        switch (this.f1833d) {
            case 0:
                D d4 = D.f1838d;
                try {
                    objB2 = cVar.invoke(Long.valueOf(j4));
                } catch (Throwable th) {
                    objB2 = p064q2.a.b(th);
                }
                c0164h.resumeWith(objB2);
                break;
            default:
                try {
                    objB = cVar.invoke(Long.valueOf(j4));
                } catch (Throwable th2) {
                    objB = p064q2.a.b(th2);
                }
                c0164h.resumeWith(objB);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C(C0164h c0164h, C0120l0 c0120l0, D2.c cVar) {
        this.f1834e = c0164h;
        this.f1835f = cVar;
    }
}
