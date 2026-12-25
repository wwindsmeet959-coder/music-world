package V1;

import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Palette;
import p009c0.C0518u;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I1 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3922d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Palette f3923e;

    public /* synthetic */ I1(Palette palette, int i4) {
        this.f3922d = i4;
        this.f3923e = palette;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f3922d) {
            case 0:
                p015e0.d dVar = (p015e0.d) obj;
                E2.l.e("$this$Canvas", dVar);
                Palette palette = this.f3923e;
                C0518u c0518u = new C0518u(C0518u.c(0.22f, ModelsKt.asColor(palette.getGlow())));
                long j4 = C0518u.f7298g;
                p015e0.d.b0(dVar, I0.E.q(p067r2.m.u(c0518u, new C0518u(j4)), p000a.a.P(p005b0.f.e(dVar.b()) * 0.2f, p005b0.f.b(dVar.b()) * 0.12f), p005b0.f.c(dVar.b()) * 0.7f, 8), 0L, 0L, 0.0f, null, 126);
                p015e0.d.b0(dVar, I0.E.q(p067r2.m.u(new C0518u(C0518u.c(0.16f, ModelsKt.asColor(palette.getAccent()))), new C0518u(j4)), p000a.a.P(p005b0.f.e(dVar.b()) * 0.9f, p005b0.f.b(dVar.b()) * 0.9f), p005b0.f.c(dVar.b()) * 0.65f, 8), 0L, 0L, 0.0f, null, 126);
                break;
            case 1:
                p015e0.d dVar2 = (p015e0.d) obj;
                E2.l.e("$this$Canvas", dVar2);
                Palette palette2 = this.f3923e;
                p015e0.d.C(dVar2, I0.E.q(p067r2.m.u(new C0518u(C0518u.c(0.62f, ModelsKt.asColor(palette2.getGlow()))), new C0518u(C0518u.c(0.34f, ModelsKt.asColor(palette2.getAccent()))), new C0518u(C0518u.f7298g)), p000a.a.P(p005b0.f.e(dVar2.b()) * 0.46f, p005b0.f.b(dVar2.b()) * 0.42f), p005b0.f.d(dVar2.b()) * 0.64f, 8), p005b0.f.d(dVar2.b()) * 0.64f, p000a.a.P(p005b0.f.e(dVar2.b()) * 0.46f, p005b0.f.b(dVar2.b()) * 0.42f), 0.0f, 120);
                break;
            default:
                p015e0.d dVar3 = (p015e0.d) obj;
                E2.l.e("$this$Canvas", dVar3);
                Palette palette3 = this.f3923e;
                C0518u c0518u2 = new C0518u(C0518u.c(0.26f, ModelsKt.asColor(palette3.getGlow())));
                long j5 = C0518u.f7298g;
                p015e0.d.b0(dVar3, I0.E.q(p067r2.m.u(c0518u2, new C0518u(j5)), p000a.a.P(p005b0.f.e(dVar3.b()) * 0.25f, p005b0.f.b(dVar3.b()) * 0.2f), p005b0.f.c(dVar3.b()) * 0.75f, 8), 0L, 0L, 0.0f, null, 126);
                p015e0.d.b0(dVar3, I0.E.q(p067r2.m.u(new C0518u(C0518u.c(0.2f, ModelsKt.asColor(palette3.getAccent()))), new C0518u(j5)), p000a.a.P(p005b0.f.e(dVar3.b()) * 0.85f, p005b0.f.b(dVar3.b()) * 0.85f), p005b0.f.c(dVar3.b()) * 0.7f, 8), 0L, 0L, 0.0f, null, 126);
                break;
        }
        return p064q2.y.f10150a;
    }
}
