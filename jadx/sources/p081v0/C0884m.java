package p081v0;

import B0.i;
import B0.q;
import D2.c;
import E2.m;
import p064q2.y;
import p077u0.D;

/* JADX INFO: renamed from: v0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0884m extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0884m f11953f = new C0884m(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0884m f11954g = new C0884m(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0884m f11955h = new C0884m(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0884m f11956i = new C0884m(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C0884m f11957j = new C0884m(1, 4);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11958e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0884m(int i4, int i5) {
        super(i4);
        this.f11958e = i5;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    @Override // D2.c
    public final Object invoke(Object obj) {
        boolean z3;
        switch (this.f11958e) {
            case 0:
                return y.f10150a;
            case 1:
                return Boolean.TRUE;
            case 2:
                return Boolean.FALSE;
            case 3:
                i iVarO = ((D) obj).o();
                if (iVarO != null) {
                    if (iVarO.f285e) {
                        z3 = iVarO.f284d.containsKey(q.f339w);
                    }
                }
                return Boolean.valueOf(z3);
            default:
                return Boolean.valueOf(K.h(obj));
        }
    }
}
