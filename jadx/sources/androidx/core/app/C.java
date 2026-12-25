package androidx.core.app;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f5891d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static B f5894g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NotificationManager f5896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f5890c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static HashSet f5892e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f5893f = new Object();

    public C(Context context) {
        this.f5895a = context;
        this.f5896b = (NotificationManager) context.getSystemService("notification");
    }
}
