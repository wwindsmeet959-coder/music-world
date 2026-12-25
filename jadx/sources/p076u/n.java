package p076u;

import D2.c;
import E2.m;
import java.util.List;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class n extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f11033f = new n(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f11034g = new n(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f11035h = new n(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11036e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i4, int i5) {
        super(i4);
        this.f11036e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f11036e) {
            case 0:
                return y.f10150a;
            case 1:
                ((Number) obj).intValue();
                return null;
            default:
                List list = (List) obj;
                return new w(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
        }
    }
}
