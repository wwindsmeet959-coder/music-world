package V1;

import J.C0108f0;

/* JADX INFO: renamed from: V1.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0254j1 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0108f0 f4669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4670f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0254j1(C0108f0 c0108f0, boolean z3) {
        this.f4668d = 1;
        this.f4669e = c0108f0;
        this.f4670f = z3;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        float fExp;
        p009c0.M m4 = (p009c0.M) obj;
        switch (this.f4668d) {
            case 0:
                E2.l.e("$this$graphicsLayer", m4);
                boolean z3 = this.f4670f;
                C0108f0 c0108f0 = this.f4669e;
                m4.c(1.0f - (z3 ? G2.a.K((c0108f0.f() - 0.22f) / 0.33f) : G2.a.K((c0108f0.f() - 5.95f) / 0.6500001f)));
                break;
            case 1:
                E2.l.e("$this$graphicsLayer", m4);
                float f4 = this.f4669e.f();
                boolean z4 = this.f4670f;
                float fK = 1.0f;
                if (z4) {
                    fExp = 1.0f;
                } else if (f4 < 4.9f) {
                    fExp = (((float) Math.sin(((double) E1.b.B((f4 - 3.9f) / 1.0f, 0.0f, 1.0f)) * 3.141592653589793d)) * 0.018f) + 0.72f;
                } else {
                    float f5 = f4 - 4.9f;
                    fExp = 1.0f - ((((float) Math.exp((-11.0f) * f5)) * 0.28f) * ((float) Math.cos(f5 * 14.0f)));
                }
                m4.j(fExp);
                m4.k(fExp);
                if (!z4) {
                    fK = ((G2.a.K((f4 - 4.9f) / 0.7f) * 0.65f) + 0.35f) * G2.a.K((f4 - 3.9f) / 0.35f);
                }
                m4.c(fK);
                break;
            default:
                E2.l.e("$this$graphicsLayer", m4);
                float fK2 = this.f4670f ? 1.0f : G2.a.K((this.f4669e.f() - 5.7f) / 0.55f);
                m4.c(fK2);
                m4.F(m4.f7229v.a() * 18 * (1.0f - fK2));
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0254j1(boolean z3, C0108f0 c0108f0, int i4) {
        this.f4668d = i4;
        this.f4670f = z3;
        this.f4669e = c0108f0;
    }
}
