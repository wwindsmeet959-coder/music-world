package androidx.media3.common.util;

import I0.C0085b;
import androidx.media3.common.Format;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;
import androidx.media3.exoplayer.source.preload.PreloadException;
import com.google.common.util.concurrent.A;
import com.google.common.util.concurrent.G;
import com.google.common.util.concurrent.r;
import java.util.concurrent.ThreadPoolExecutor;
import p013d1.L;
import p047m1.j;
import p047m1.n;
import p047m1.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6341g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ c(G g4, Runnable runnable, Object obj) {
        this.f6338d = 1;
        this.f6339e = g4;
        this.f6340f = runnable;
        this.f6341g = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.media3.exoplayer.source.preload.BasePreloadManager.d(androidx.media3.exoplayer.source.preload.BasePreloadManager, androidx.media3.exoplayer.source.preload.PreloadException, androidx.media3.exoplayer.source.MediaSource):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6338d) {
            case 0:
                Util.lambda$transformFutureAsync$2((A) this.f6340f, (G) this.f6339e, (r) this.f6341g);
                return;
            case 1:
                Util.lambda$postOrRunWithCompletion$0((G) this.f6339e, (Runnable) this.f6340f, this.f6341g);
                return;
            case 2:
                ((AudioRendererEventListener.EventDispatcher) this.f6340f).lambda$inputFormatChanged$2((Format) this.f6339e, (DecoderReuseEvaluation) this.f6341g);
                return;
            case 3:
                ((DrmSessionEventListener.EventDispatcher) this.f6340f).lambda$drmSessionManagerError$2((DrmSessionEventListener) this.f6339e, (Exception) this.f6341g);
                return;
            case 4:
                ((BasePreloadManager) this.f6340f).lambda$onPreloadError$4((PreloadException) this.f6339e, (MediaSource) this.f6341g);
                return;
            default:
                C0085b c0085b = (C0085b) this.f6340f;
                L l4 = (L) this.f6339e;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f6341g;
                c0085b.getClass();
                try {
                    o oVarG = p013d1.r.g(c0085b.f1726a);
                    if (oVarG == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    n nVar = (n) oVarG.f8989a;
                    synchronized (nVar.f8983d) {
                        nVar.f8985f = threadPoolExecutor;
                        break;
                    }
                    oVarG.f8989a.a(new j(l4, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    l4.n(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i4) {
        this.f6338d = i4;
        this.f6340f = obj;
        this.f6339e = obj2;
        this.f6341g = obj3;
    }
}
