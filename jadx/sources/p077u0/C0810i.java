package p077u0;

import D2.a;
import E2.m;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: u0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0810i extends m implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0810i f11342f = new C0810i(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0810i f11343g = new C0810i(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0810i f11344h = new C0810i(0, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0810i(int i4, int i5) {
        super(i4);
        this.f11345e = i5;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f11345e) {
            case 0:
                return new D(true, 2, 0);
            case 1:
                return new LinkedHashMap();
            default:
                return new D(false, 3, 0);
        }
    }
}
