package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.LyricsDoc;

/* JADX INFO: renamed from: V1.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0253j0 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4663d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ V.q f4665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f4666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4667h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0253j0(LyricsDoc lyricsDoc, boolean z3, V.q qVar, int i4) {
        this.f4667h = lyricsDoc;
        this.f4664e = z3;
        this.f4665f = qVar;
        this.f4666g = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        int i4 = this.f4663d;
        C0127p c0127p = (C0127p) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                int iZ = C0103d.Z(this.f4666g | 1);
                C0.n(this.f4664e, (D2.c) this.f4667h, this.f4665f, c0127p, iZ);
                break;
            default:
                int iZ2 = C0103d.Z(this.f4666g | 1);
                p000a.a.Q((LyricsDoc) this.f4667h, this.f4664e, this.f4665f, c0127p, iZ2);
                break;
        }
        return p064q2.y.f10150a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0253j0(boolean z3, D2.c cVar, V.q qVar, int i4) {
        this.f4664e = z3;
        this.f4667h = cVar;
        this.f4665f = qVar;
        this.f4666g = i4;
    }
}
