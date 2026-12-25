package C;

import p053o.C0652m;

/* JADX INFO: loaded from: classes.dex */
public final class G extends E2.m implements D2.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0652m f373f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i4, C0652m c0652m) {
        super(0);
        this.f372e = i4;
        this.f373f = c0652m;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f372e) {
            case 0:
                return new p005b0.c(((p005b0.c) this.f373f.f9374e.getValue()).f7060a);
            case 1:
                this.f373f.f9378i = false;
                return p064q2.y.f10150a;
            default:
                this.f373f.f9378i = false;
                return p064q2.y.f10150a;
        }
    }
}
