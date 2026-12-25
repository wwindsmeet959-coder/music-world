package p057p;

import D2.a;
import E2.m;

/* JADX INFO: renamed from: p.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0673b0 extends m implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0673b0 f9827f = new C0673b0(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0673b0 f9828g = new C0673b0(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9829e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0673b0(int i4, int i5) {
        super(i4);
        this.f9829e = i5;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f9829e) {
            case 0:
                return D.f9751a;
            default:
                return new o0();
        }
    }
}
