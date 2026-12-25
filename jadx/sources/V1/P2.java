package V1;

import Q2.InterfaceC0178w;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.Track;
import com.ar.music.app.playback.OfflineDownloadManager;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class P2 extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ S2 f4119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Track f4120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f4121g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P2(S2 s3, Track track, String str, p079u2.d dVar) {
        super(2, dVar);
        this.f4119e = s3;
        this.f4120f = track;
        this.f4121g = str;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new P2(this.f4119e, this.f4120f, this.f4121g, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((P2) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(p064q2.y.f10150a);
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        Object value;
        j4 j4Var;
        LinkedHashSet linkedHashSetO;
        Map map;
        Object objDownload;
        Object value2;
        j4 j4Var2;
        LinkedHashSet linkedHashSetO2;
        Map map2;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f4118d;
        p067r2.u uVar = p067r2.u.f10571d;
        String str = this.f4121g;
        S2 s3 = this.f4119e;
        try {
            if (i4 == 0) {
                p064q2.a.e(obj);
                OfflineDownloadManager offlineDownloadManager = s3.f4222h;
                Track track = this.f4120f;
                R2.c cVar = new R2.c(s3, str, 5);
                this.f4118d = 1;
                objDownload = offlineDownloadManager.download(track, cVar, this);
                if (objDownload == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p064q2.a.e(obj);
                objDownload = obj;
            }
            DownloadRecord downloadRecord = (DownloadRecord) objDownload;
            T2.Q q4 = s3.f4227m;
            do {
                value2 = q4.getValue();
                j4Var2 = (j4) value2;
                linkedHashSetO2 = p067r2.A.o(j4Var2.f4705j, str);
                Map map3 = j4Var2.f4706k;
                E2.l.e("<this>", map3);
                Map mapT = p067r2.x.t(map3);
                mapT.remove(str);
                int size = mapT.size();
                if (size != 0) {
                    if (size == 1) {
                        mapT = p067r2.x.u(mapT);
                    }
                    map2 = mapT;
                } else {
                    map2 = uVar;
                }
            } while (!q4.h(value2, j4.a(j4Var2, null, false, null, null, null, null, null, null, linkedHashSetO2, map2, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1537, 65535)));
            String quality = downloadRecord.getQuality();
            if (quality == null) {
                quality = "High quality";
            }
            s3.Z("Downloaded · " + quality, "success");
        } catch (CancellationException e4) {
            throw e4;
        } catch (Exception e5) {
            T2.Q q5 = s3.f4227m;
            do {
                value = q5.getValue();
                j4Var = (j4) value;
                linkedHashSetO = p067r2.A.o(j4Var.f4705j, str);
                Map map4 = j4Var.f4706k;
                E2.l.e("<this>", map4);
                Map mapT2 = p067r2.x.t(map4);
                mapT2.remove(str);
                int size2 = mapT2.size();
                if (size2 != 0) {
                    if (size2 == 1) {
                        mapT2 = p067r2.x.u(mapT2);
                    }
                    map = mapT2;
                } else {
                    map = uVar;
                }
            } while (!q5.h(value, j4.a(j4Var, null, false, null, null, null, null, null, null, linkedHashSetO, map, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -1537, 65535)));
            String message = e5.getMessage();
            if (message == null) {
                message = "Download failed. Please try again.";
            }
            s3.Z(message, "warning");
        }
        return p064q2.y.f10150a;
    }
}
