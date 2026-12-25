package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.LyricsDoc;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.remote.ArApi;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: V1.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0334z2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f5081e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Track f5082f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0334z2(S2 s3, Track track, p079u2.d dVar) {
        super(2, dVar);
        this.f5081e = s3;
        this.f5082f = track;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new C0334z2(this.f5081e, this.f5082f, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0334z2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object value;
        j4 j4VarA;
        Object objLyrics;
        Object value2;
        j4 j4VarA2;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f5080d;
        Track track = this.f5082f;
        S2 s3 = this.f5081e;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                ArApi arApi = s3.f4217c;
                this.f5080d = 1;
                objLyrics = arApi.lyrics(track, this);
                if (objLyrics == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
                objLyrics = obj;
            }
            LyricsDoc lyricsDoc = (LyricsDoc) objLyrics;
            if (!E2.l.a(lyricsDoc.getStatus(), "error")) {
                s3.f4214O.put(track.getId(), lyricsDoc);
            }
            T2.Q q4 = s3.f4227m;
            do {
                value2 = q4.getValue();
                j4VarA2 = (j4) value2;
                if (E2.l.a(j4VarA2.f4693T.f4453a, track.getId())) {
                    j4VarA2 = j4.a(j4VarA2, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, new C0210a2(track.getId(), false, lyricsDoc, null), false, null, -1, 57343);
                }
            } while (!q4.h(value2, j4VarA2));
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            T2.Q q5 = s3.f4227m;
            do {
                value = q5.getValue();
                j4VarA = (j4) value;
                if (E2.l.a(j4VarA.f4693T.f4453a, track.getId())) {
                    String id = track.getId();
                    String message = e5.getMessage();
                    if (message == null) {
                        message = "Lyrics could not be loaded right now.";
                    }
                    j4VarA = j4.a(j4VarA, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, new C0210a2(id, false, null, message), false, null, -1, 57343);
                }
            } while (!q5.h(value, j4VarA));
        }
        return p064q2.y.f10150a;
    }
}
