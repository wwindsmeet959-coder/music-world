package V1;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: V1.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0316w implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4982f;

    public /* synthetic */ C0316w(Object obj, int i4, int i5) {
        this.f4980d = i5;
        this.f4982f = obj;
        this.f4981e = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        Integer num = (Integer) obj2;
        switch (this.f4980d) {
            case 0:
                num.intValue();
                android.support.v4.media.session.b.a((S2) this.f4982f, c0127p, C0103d.Z(this.f4981e | 1));
                break;
            case 1:
                num.intValue();
                android.support.v4.media.session.b.j((j4) this.f4982f, c0127p, C0103d.Z(this.f4981e | 1));
                break;
            case 2:
                num.getClass();
                C0.a((V.q) this.f4982f, c0127p, C0103d.Z(this.f4981e | 1));
                break;
            default:
                num.intValue();
                E1.b.c((String) this.f4982f, c0127p, C0103d.Z(this.f4981e | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
