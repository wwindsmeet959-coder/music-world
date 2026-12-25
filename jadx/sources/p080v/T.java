package p080v;

import E2.l;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0846g f11587a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        l.d("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase);
        f11587a = lowerCase.equals("robolectric") ? new C0846g() : null;
    }
}
