package S;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j extends E2.m implements D2.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final j f3075f = new j(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f3076g = new j(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3077e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i4, int i5) {
        super(i4);
        this.f3077e = i5;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f3077e) {
            case 0:
                return new i(new LinkedHashMap());
            default:
                return null;
        }
    }
}
