package V1;

import com.ar.music.app.data.ModelsKt;
import com.ar.music.app.data.Palette;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3912f;

    public I(Palette palette) {
        E2.l.e("palette", palette);
        this.f3907a = ModelsKt.asColor(palette.getInk());
        this.f3908b = ModelsKt.asColor(palette.getBase());
        this.f3909c = ModelsKt.asColor(palette.getDeep());
        this.f3910d = ModelsKt.asColor(palette.getAccent());
        this.f3911e = ModelsKt.asColor(palette.getGlow());
        this.f3912f = ModelsKt.asColor(palette.getPaper());
    }
}
