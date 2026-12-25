package V1;

import com.ar.music.app.data.LyricCue;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class Y1 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4391d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4393f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Y1(D2.c cVar, LyricCue lyricCue) {
        this.f4392e = cVar;
        this.f4393f = lyricCue;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f4391d) {
            case 0:
                ((D2.c) this.f4392e).invoke(Double.valueOf(((double) ((LyricCue) this.f4393f).getStartMs()) / 1000.0d));
                return p064q2.y.f10150a;
            default:
                o3.o oVar = (o3.o) this.f4393f;
                o3.s sVar = (o3.s) this.f4392e;
                try {
                    if (!sVar.b(true, this)) {
                        throw new IOException("Required SETTINGS preface not received");
                    }
                    while (sVar.b(false, this)) {
                    }
                    oVar.b(1, 9, null);
                    i3.b.d(sVar);
                    return p064q2.y.f10150a;
                } catch (IOException e4) {
                    oVar.b(2, 2, e4);
                } catch (Throwable th) {
                    oVar.b(3, 3, null);
                    i3.b.d(sVar);
                    throw th;
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Y1(o3.o oVar, o3.s sVar) {
        this.f4393f = oVar;
        this.f4392e = sVar;
    }
}
