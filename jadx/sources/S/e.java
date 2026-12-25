package S;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class e extends E2.m implements D2.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f3057f = new e(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f3058g = new e(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3059e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, int i5) {
        super(i4);
        this.f3059e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f3059e) {
            case 0:
                return new i((Map) obj);
            default:
                return obj;
        }
    }
}
