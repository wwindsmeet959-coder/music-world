package V1;

import J.C0103d;
import J.C0127p;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ V.q f4247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4248g;

    public /* synthetic */ T(String str, V.q qVar, int i4, int i5) {
        this.f4245d = i5;
        this.f4246e = str;
        this.f4247f = qVar;
        this.f4248g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4245d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                p3.d.c(this.f4246e, this.f4247f, c0127p, C0103d.Z(this.f4248g | 1));
                break;
            case 1:
                g4.j(this.f4246e, this.f4247f, c0127p, C0103d.Z(this.f4248g | 1));
                break;
            default:
                g4.b(this.f4246e, this.f4247f, c0127p, C0103d.Z(this.f4248g | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
