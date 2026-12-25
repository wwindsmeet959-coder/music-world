package d;

import E2.m;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m implements D2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f7389f = new b(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f7390g = new b(0, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f7391h = new b(0, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7392e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4, int i5) {
        super(i4);
        this.f7392e = i5;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f7392e) {
            case 0:
                return UUID.randomUUID().toString();
            case 1:
                return null;
            default:
                return null;
        }
    }
}
