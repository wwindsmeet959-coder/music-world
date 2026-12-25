package p077u0;

import D2.a;
import E2.l;
import E2.m;
import V.o;
import p064q2.y;
import p072t.T;

/* JADX INFO: renamed from: u0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0803b extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11303e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0804c f11304f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0803b(C0804c c0804c, int i4) {
        super(0);
        this.f11303e = i4;
        this.f11304f = c0804c;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f11303e) {
            case 0:
                this.f11304f.K0();
                break;
            default:
                C0804c c0804c = this.f11304f;
                o oVar = c0804c.f11305q;
                l.c("null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer", oVar);
                ((T) oVar).f(c0804c);
                break;
        }
        return y.f10150a;
    }
}
