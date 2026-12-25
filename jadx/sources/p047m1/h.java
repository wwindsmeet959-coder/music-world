package p047m1;

import I0.E;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p041l.C0631f;
import p051n1.b;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f8962j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile h f8963k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f8964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0631f f8965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f8966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f8967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f8968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f8969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E f8970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f8972i;

    public h(o oVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f8964a = reentrantReadWriteLock;
        this.f8966c = 3;
        g gVar = oVar.f8989a;
        this.f8969f = gVar;
        int i4 = oVar.f8990b;
        this.f8971h = i4;
        this.f8972i = oVar.f8991c;
        this.f8967d = new Handler(Looper.getMainLooper());
        this.f8965b = new C0631f(0);
        this.f8970g = new E(23);
        e eVar = new e(this);
        this.f8968e = eVar;
        reentrantReadWriteLock.writeLock().lock();
        if (i4 == 0) {
            try {
                this.f8966c = 0;
            } catch (Throwable th) {
                this.f8964a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                gVar.a(new d(eVar));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static h a() {
        h hVar;
        synchronized (f8962j) {
            try {
                hVar = f8963k;
                if (!(hVar != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public static boolean c() {
        return f8963k != null;
    }

    public final int b() {
        this.f8964a.readLock().lock();
        try {
            return this.f8966c;
        } finally {
            this.f8964a.readLock().unlock();
        }
    }

    public final void d() {
        if (!(this.f8971h == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f8964a.writeLock().lock();
        try {
            if (this.f8966c == 0) {
                this.f8964a.writeLock().unlock();
                return;
            }
            this.f8966c = 0;
            this.f8964a.writeLock().unlock();
            e eVar = this.f8968e;
            h hVar = eVar.f8957a;
            try {
                hVar.f8969f.a(new d(eVar));
            } catch (Throwable th) {
                hVar.e(th);
            }
        } catch (Throwable th2) {
            this.f8964a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f8964a.writeLock().lock();
        try {
            this.f8966c = 2;
            arrayList.addAll(this.f8965b);
            this.f8965b.clear();
            this.f8964a.writeLock().unlock();
            this.f8967d.post(new f(arrayList, this.f8966c, th));
        } catch (Throwable th2) {
            this.f8964a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f(EditorInfo editorInfo) {
        if (b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        e eVar = this.f8968e;
        eVar.getClass();
        Bundle bundle = editorInfo.extras;
        b bVar = (b) eVar.f8959c.f8133d;
        int iA = bVar.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.f9136g).getInt(iA + bVar.f9133d) : 0);
        Bundle bundle2 = editorInfo.extras;
        eVar.f8957a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
