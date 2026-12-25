package V1;

import com.ar.music.app.data.Track;

/* JADX INFO: renamed from: V1.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0221c3 implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Track f4505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f4506f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0221c3(float f4, Track track) {
        this.f4504d = 0;
        this.f4506f = f4;
        this.f4505e = track;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        p009c0.M m4 = (p009c0.M) obj;
        switch (this.f4504d) {
            case 0:
                E2.l.e("$this$graphicsLayer", m4);
                float f4 = this.f4506f;
                float f5 = 1.0f - f4;
                float fSin = (float) Math.sin(((double) f5) * 3.141592653589793d);
                m4.j(1.0f - (0.36f * fSin));
                m4.k(1.0f - (fSin * 0.18f));
                m4.i(f5 * 12.0f);
                m4.c(this.f4505e != null ? E1.b.B(f4, 0.0f, 1.0f) : 1.0f);
                break;
            case 1:
                E2.l.e("$this$graphicsLayer", m4);
                Track track = this.f4505e;
                float f6 = this.f4506f;
                m4.c(track != null ? E1.b.B(f6, 0.0f, 1.0f) : 1.0f);
                float f7 = (f6 * 0.06f) + 0.94f;
                m4.j(f7);
                m4.k(f7);
                break;
            default:
                E2.l.e("$this$graphicsLayer", m4);
                Track track2 = this.f4505e;
                float f8 = this.f4506f;
                m4.c(track2 != null ? E1.b.B(f8, 0.0f, 1.0f) : 1.0f);
                float f9 = (0.14f * f8) + 0.86f;
                m4.j(f9);
                m4.k(f9);
                m4.i((1.0f - f8) * (-6.0f));
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0221c3(Track track, float f4, int i4) {
        this.f4504d = i4;
        this.f4505e = track;
        this.f4506f = f4;
    }
}
