package V1;

import androidx.media3.extractor.ts.PsExtractor;
import p009c0.C0518u;

/* JADX INFO: renamed from: V1.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0238g0 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ W1.a f4601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f4602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f4603g;

    public /* synthetic */ C0238g0(W1.a aVar, float f4, float f5, int i4) {
        this.f4600d = i4;
        this.f4601e = aVar;
        this.f4602f = f4;
        this.f4603g = f5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        long j4;
        float f4;
        float f5;
        switch (this.f4600d) {
            case 0:
                p015e0.d dVar = (p015e0.d) obj;
                E2.l.e("$this$Canvas", dVar);
                float fE = dVar.E(6);
                float fB = p005b0.f.b(dVar.b()) / 2.0f;
                W1.a aVar = this.f4601e;
                if (aVar.f5172a) {
                    j4 = C0518u.f7295d;
                    f4 = 0.14f;
                } else {
                    j4 = C0518u.f7293b;
                    f4 = 0.1f;
                }
                float f6 = fE / 2.0f;
                float f7 = fB - f6;
                p015e0.d.Q(dVar, C0518u.c(f4, j4), p000a.a.P(0.0f, f7), p3.d.m(p005b0.f.e(dVar.b()), fE), p3.l.f(f6, f6), null, PsExtractor.VIDEO_STREAM_MASK);
                float fE2 = p005b0.f.e(dVar.b());
                float f8 = this.f4602f;
                float f9 = this.f4603g;
                float f10 = (fE2 - f8) * f9;
                long j5 = aVar.f5179h;
                if (f10 > 0.0f) {
                    p015e0.d.T(dVar, I0.E.m(p067r2.m.u(new C0518u(C0518u.c(0.75f, j5)), new C0518u(j5))), p000a.a.P(f8 / 2.0f, f7), p3.d.m(E1.b.y(f10, fE), fE), p3.l.f(f6, f6), 0.0f, null, PsExtractor.VIDEO_STREAM_MASK);
                }
                float f11 = f8 / 2.0f;
                float fE3 = ((p005b0.f.e(dVar.b()) - f8) * f9) + f11;
                float f12 = 2;
                dVar.h0(C0518u.c(0.18f, C0518u.f7293b), dVar.E(f12) + f11, (120 & 4) != 0 ? dVar.W() : p000a.a.P(fE3, dVar.E(f12) + fB), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                dVar.h0(C0518u.f7295d, f11, (120 & 4) != 0 ? dVar.W() : p000a.a.P(fE3, fB), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                dVar.h0(C0518u.c(0.55f, j5), f8 / 6.0f, (120 & 4) != 0 ? dVar.W() : p000a.a.P(fE3, fB), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                break;
            default:
                p015e0.d dVar2 = (p015e0.d) obj;
                E2.l.e("$this$Canvas", dVar2);
                float fE4 = dVar2.E(5);
                float fB2 = p005b0.f.b(dVar2.b()) / 2.0f;
                W1.a aVar2 = this.f4601e;
                float f13 = fE4 / 2.0f;
                float f14 = fB2 - f13;
                p015e0.d.Q(dVar2, C0518u.c(0.55f, aVar2.f5178g), p000a.a.P(0.0f, f14), p3.d.m(p005b0.f.e(dVar2.b()), fE4), p3.l.f(f13, f13), null, PsExtractor.VIDEO_STREAM_MASK);
                float f15 = this.f4602f;
                if (f15 > 0.0f) {
                    f5 = f13;
                    p015e0.d.Q(dVar2, C0518u.c(0.45f, aVar2.f5175d), p000a.a.P(0.0f, f14), p3.d.m(p005b0.f.e(dVar2.b()) * f15, fE4), p3.l.f(f13, f13), null, PsExtractor.VIDEO_STREAM_MASK);
                } else {
                    f5 = f13;
                }
                float f16 = this.f4603g;
                if (f16 > r12) {
                    p009c0.C cM = I0.E.m(p067r2.m.u(new C0518u(aVar2.f5179h), new C0518u(aVar2.f5180i)));
                    long jP = p000a.a.P(0.0f, f14);
                    long jM = p3.d.m(E1.b.y(p005b0.f.e(dVar2.b()) * f16, fE4), fE4);
                    float f17 = f5;
                    p015e0.d.T(dVar2, cM, jP, jM, p3.l.f(f17, f17), 0.0f, null, PsExtractor.VIDEO_STREAM_MASK);
                }
                float f18 = 8;
                float fB3 = E1.b.B(p005b0.f.e(dVar2.b()) * f16, dVar2.E(f18), p005b0.f.e(dVar2.b()) - dVar2.E(f18));
                dVar2.h0(C0518u.c(0.18f, C0518u.f7293b), dVar2.E(f18), (120 & 4) != 0 ? dVar2.W() : p000a.a.P(fB3, dVar2.E((float) 1.5d) + fB2), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                dVar2.h0(C0518u.f7295d, dVar2.E(7), (120 & 4) != 0 ? dVar2.W() : p000a.a.P(fB3, fB2), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                dVar2.h0(aVar2.f5179h, dVar2.E(3), (120 & 4) != 0 ? dVar2.W() : p000a.a.P(fB3, fB2), (120 & 8) != 0 ? 1.0f : 0.0f, (120 & 16) != 0 ? p015e0.f.f7684b : null, null, 3);
                break;
        }
        return p064q2.y.f10150a;
    }
}
