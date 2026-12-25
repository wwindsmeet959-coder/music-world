package p072t;

import P0.a;
import java.util.List;
import p067r2.u;
import p069s0.H;
import p069s0.I;
import p069s0.J;

/* JADX INFO: renamed from: t.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0789m implements H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0789m f10880b = new C0789m(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0789m f10881c = new C0789m(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10882a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [t.m.<clinit>():void] */
    public /* synthetic */ C0789m(int i4) {
        this.f10882a = i4;
    }

    @Override // p069s0.H
    public final I e(J j4, List list, long j5) {
        switch (this.f10882a) {
            case 0:
                return j4.R(a.j(j5), a.i(j5), u.f10571d, C0788l.f10874f);
            default:
                return j4.R(a.f(j5) ? a.h(j5) : 0, a.e(j5) ? a.g(j5) : 0, u.f10571d, C0788l.f10878j);
        }
    }
}
