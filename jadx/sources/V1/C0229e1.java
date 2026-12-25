package V1;

import java.util.List;

/* JADX INFO: renamed from: V1.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0229e1 extends E2.m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f4553f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0229e1(List list, int i4) {
        super(1);
        this.f4552e = i4;
        this.f4553f = list;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f4552e) {
            case 0:
                this.f4553f.get(((Number) obj).intValue());
                break;
            default:
                this.f4553f.get(((Number) obj).intValue());
                break;
        }
        return null;
    }
}
