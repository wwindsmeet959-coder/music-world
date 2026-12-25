package A1;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f153d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lock f155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FileChannel f156c;

    public a(String str, File file) {
        Lock lock;
        this.f154a = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = f153d;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f155b = lock;
    }

    public final void a(boolean z3) {
        this.f155b.lock();
        if (z3) {
            File file = this.f154a;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f156c = channel;
            } catch (IOException e4) {
                this.f156c = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e4);
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f156c;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f155b.unlock();
    }
}
