package V1;

import J.InterfaceC0102c0;
import androidx.media3.session.MediaController;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f3732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f3733f;

    public /* synthetic */ B(S2 s3, InterfaceC0102c0 interfaceC0102c0, int i4) {
        this.f3731d = i4;
        this.f3732e = s3;
        this.f3733f = interfaceC0102c0;
    }

    @Override // D2.a
    public final Object a() {
        int currentMediaItemIndex;
        T2.Q q4;
        Object value;
        j4 j4Var;
        switch (this.f3731d) {
            case 0:
                InterfaceC0102c0 interfaceC0102c0 = this.f3733f;
                F0 f4 = ((j4) interfaceC0102c0.getValue()).f4709n;
                S2 s3 = this.f3732e;
                if (f4 != null) {
                    s3.k();
                } else {
                    T2 t4 = ((j4) interfaceC0102c0.getValue()).f4707l;
                    T2 t5 = T2.HOME;
                    if (t4 != t5) {
                        s3.w(t5);
                    }
                }
                break;
            case 1:
                InterfaceC0102c0 interfaceC0102c1 = this.f3733f;
                if (p000a.a.J(interfaceC0102c1)) {
                    interfaceC0102c1.setValue(Boolean.FALSE);
                } else {
                    this.f3732e.l();
                }
                break;
            case 2:
                android.support.v4.media.session.b.r(this.f3733f, this.f3732e);
                break;
            case 3:
                S2 s4 = this.f3732e;
                MediaController mediaController = s4.f4235u;
                if (mediaController != null && (currentMediaItemIndex = mediaController.getCurrentMediaItemIndex()) >= 0) {
                    for (int mediaItemCount = mediaController.getMediaItemCount() - 1; mediaItemCount > 0 && mediaController.getMediaItemCount() > 1; mediaItemCount--) {
                        int i4 = currentMediaItemIndex + 1;
                        if (i4 >= mediaController.getMediaItemCount()) {
                            i4 = 0;
                        }
                        mediaController.removeMediaItem(i4);
                    }
                    s4.c0();
                    do {
                        q4 = s4.f4227m;
                        value = q4.getValue();
                        j4Var = (j4) value;
                    } while (!q4.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, p016e1.f.l(j4Var.E), 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1, 65529)));
                    s4.G();
                    s4.Z("Queue cleared", "default");
                }
                this.f3733f.setValue(Boolean.FALSE);
                s4.X(false);
                break;
            default:
                this.f3733f.setValue("");
                this.f3732e.R("");
                break;
        }
        return p064q2.y.f10150a;
    }
}
