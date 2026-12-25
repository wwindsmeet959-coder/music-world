package V1;

import J.C0127p;
import com.ar.music.app.data.LyricsDoc;
import com.ar.music.app.data.LyricsKt;

/* JADX INFO: loaded from: classes.dex */
public final class Q1 implements D2.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LyricsDoc f4145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4146f;

    public /* synthetic */ Q1(LyricsDoc lyricsDoc, String str, int i4) {
        this.f4144d = i4;
        this.f4145e = lyricsDoc;
        this.f4146f = str;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f4144d) {
            case 0:
                C0127p c0127p = (C0127p) obj2;
                int iIntValue = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue & 17) == 16 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    C0.c("AR Stream", null, true, false, c0127p, 390, 10);
                    c0127p.V(-100795331);
                    LyricsDoc lyricsDoc = this.f4145e;
                    if (E2.l.a(lyricsDoc != null ? lyricsDoc.getStatus() : null, "synced")) {
                        C0.c(lyricsDoc.getHasWordSync() ? "Word-synced" : "Synced", null, false, false, c0127p, 0, 14);
                    }
                    c0127p.q(false);
                    c0127p.V(-100791784);
                    if (E2.l.a(lyricsDoc != null ? lyricsDoc.getStatus() : null, "plain")) {
                        C0.c("Plain text", null, false, false, c0127p, 6, 14);
                    }
                    c0127p.q(false);
                    C0.c(B.j.i(LyricsKt.lyricStyleLabel(this.f4146f), " style"), null, false, true, c0127p, 3072, 6);
                }
                break;
            default:
                C0127p c0127p2 = (C0127p) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                E2.l.e("$this$FlowRow", (p072t.P) obj);
                if ((iIntValue2 & 17) == 16 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    C0.c("AR Stream", null, true, false, c0127p2, 390, 10);
                    c0127p2.V(496481342);
                    LyricsDoc lyricsDoc2 = this.f4145e;
                    if (E2.l.a(lyricsDoc2 != null ? lyricsDoc2.getStatus() : null, "synced")) {
                        C0.c(lyricsDoc2.getHasWordSync() ? "Word-synced" : "Synced", null, false, false, c0127p2, 0, 14);
                    }
                    c0127p2.q(false);
                    c0127p2.V(496484761);
                    if (E2.l.a(lyricsDoc2 != null ? lyricsDoc2.getStatus() : null, "plain")) {
                        C0.c("Plain text", null, false, false, c0127p2, 6, 14);
                    }
                    c0127p2.q(false);
                    C0.c(B.j.i(LyricsKt.lyricStyleLabel(this.f4146f), " style"), null, false, true, c0127p2, 3072, 6);
                }
                break;
        }
        return p064q2.y.f10150a;
    }
}
