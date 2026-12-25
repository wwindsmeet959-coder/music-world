package p080v;

import D2.e;
import E2.m;
import J.C0103d;
import J.C0127p;
import R.a;
import p013d1.r;
import p064q2.y;
import p067r2.x;
import p076u.i;

/* JADX INFO: loaded from: classes.dex */
public final class w extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11662e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f11663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f11665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f11666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f11667j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Object obj, int i4, B b4, a aVar, int i5) {
        super(2);
        this.f11663f = obj;
        this.f11664g = i4;
        this.f11666i = b4;
        this.f11667j = aVar;
        this.f11665h = i5;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11662e) {
            case 0:
                ((Number) obj2).intValue();
                int iZ = C0103d.Z(this.f11665h | 1);
                Object obj3 = this.f11667j;
                x.b((i) this.f11666i, this.f11663f, this.f11664g, obj3, (C0127p) obj, iZ);
                break;
            default:
                ((Number) obj2).intValue();
                int iZ2 = C0103d.Z(this.f11665h | 1);
                a aVar = (a) this.f11667j;
                r.a(this.f11663f, this.f11664g, (B) this.f11666i, aVar, (C0127p) obj, iZ2);
                break;
        }
        return y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(i iVar, Object obj, int i4, Object obj2, int i5) {
        super(2);
        this.f11666i = iVar;
        this.f11663f = obj;
        this.f11664g = i4;
        this.f11667j = obj2;
        this.f11665h = i5;
    }
}
