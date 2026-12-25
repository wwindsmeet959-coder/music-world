package V1;

import J.C0103d;
import J.C0127p;

/* JADX INFO: renamed from: V1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0222d implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f4512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4514g;

    public /* synthetic */ C0222d(int i4, int i5, String str, String str2) {
        this.f4511d = i5;
        this.f4512e = str;
        this.f4513f = str2;
        this.f4514g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4511d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).intValue();
        switch (i4) {
            case 0:
                AbstractC0287q.c(this.f4512e, this.f4513f, c0127p, C0103d.Z(this.f4514g | 1));
                break;
            case 1:
                E1.b.a(this.f4512e, this.f4513f, c0127p, C0103d.Z(this.f4514g | 1));
                break;
            default:
                E1.b.h(this.f4512e, this.f4513f, c0127p, C0103d.Z(this.f4514g | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
