package Z0;

import android.os.Build;
import androidx.media3.common.PlaybackException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5368a = 0;

    static {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            Y0.a.b(30);
        }
        if (i4 >= 30) {
            Y0.a.b(31);
        }
        if (i4 >= 30) {
            Y0.a.b(33);
        }
        if (i4 >= 30) {
            Y0.a.b(PlaybackException.CUSTOM_ERROR_CODE_BASE);
        }
    }
}
