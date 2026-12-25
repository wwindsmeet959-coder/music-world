package p019f0;

import E2.l;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7888a = 0;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        l.d("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase);
        lowerCase.equals("robolectric");
    }
}
