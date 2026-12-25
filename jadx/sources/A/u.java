package A;

import C.X;
import android.os.CancellationSignal;
import p090y.C0914b0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements CancellationSignal.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f103b;

    public /* synthetic */ u(int i4, Object obj) {
        this.f102a = i4;
        this.f103b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        switch (this.f102a) {
            case 0:
                X x3 = (X) this.f103b;
                if (x3 != null) {
                    C0914b0 c0914b0 = x3.f424d;
                    if (c0914b0 != null) {
                        c0914b0.e(D0.I.f625b);
                    }
                    C0914b0 c0914b1 = x3.f424d;
                    if (c0914b1 != null) {
                        c0914b1.f(D0.I.f625b);
                        break;
                    }
                }
                break;
            default:
                ((Q2.B) this.f103b).b(null);
                break;
        }
    }
}
