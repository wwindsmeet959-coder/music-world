package p078u1;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.media3.common.util.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f11387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f11388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f11389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f11390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11392f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b[] f11393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f11394h;

    public a(AssetManager assetManager, Executor executor, d dVar, String str, File file) {
        this.f11387a = executor;
        this.f11388b = dVar;
        this.f11391e = str;
        this.f11390d = file;
        int i4 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i4 <= 34) {
            switch (i4) {
                case 26:
                    bArr = e.f11411g;
                    break;
                case 27:
                    bArr = e.f11410f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = e.f11409e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = e.f11408d;
                    break;
            }
        }
        this.f11389c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e4) {
            String message = e4.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f11388b.d();
            }
            return null;
        }
    }

    public final void b(int i4, Serializable serializable) {
        this.f11387a.execute(new b(i4, 4, this, serializable));
    }
}
