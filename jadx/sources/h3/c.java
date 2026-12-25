package h3;

import androidx.media3.common.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f8183n = new c(true, false, -1, -1, false, false, false, -1, -1, false, false, false, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f8184o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f8194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f8195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f8196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f8197m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        E2.l.e("timeUnit", timeUnit);
        int i4 = Log.LOG_LEVEL_OFF;
        long seconds = timeUnit.toSeconds(Log.LOG_LEVEL_OFF);
        if (seconds <= 2147483647L) {
            i4 = (int) seconds;
        }
        f8184o = new c(false, false, -1, -1, false, false, false, i4, -1, true, false, false, null);
    }

    public c(boolean z3, boolean z4, int i4, int i5, boolean z5, boolean z6, boolean z7, int i6, int i7, boolean z8, boolean z9, boolean z10, String str) {
        this.f8185a = z3;
        this.f8186b = z4;
        this.f8187c = i4;
        this.f8188d = i5;
        this.f8189e = z5;
        this.f8190f = z6;
        this.f8191g = z7;
        this.f8192h = i6;
        this.f8193i = i7;
        this.f8194j = z8;
        this.f8195k = z9;
        this.f8196l = z10;
        this.f8197m = str;
    }

    public final String toString() {
        String str = this.f8197m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f8185a) {
            sb.append("no-cache, ");
        }
        if (this.f8186b) {
            sb.append("no-store, ");
        }
        int i4 = this.f8187c;
        if (i4 != -1) {
            sb.append("max-age=");
            sb.append(i4);
            sb.append(", ");
        }
        int i5 = this.f8188d;
        if (i5 != -1) {
            sb.append("s-maxage=");
            sb.append(i5);
            sb.append(", ");
        }
        if (this.f8189e) {
            sb.append("private, ");
        }
        if (this.f8190f) {
            sb.append("public, ");
        }
        if (this.f8191g) {
            sb.append("must-revalidate, ");
        }
        int i6 = this.f8192h;
        if (i6 != -1) {
            sb.append("max-stale=");
            sb.append(i6);
            sb.append(", ");
        }
        int i7 = this.f8193i;
        if (i7 != -1) {
            sb.append("min-fresh=");
            sb.append(i7);
            sb.append(", ");
        }
        if (this.f8194j) {
            sb.append("only-if-cached, ");
        }
        if (this.f8195k) {
            sb.append("no-transform, ");
        }
        if (this.f8196l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        E2.l.d("StringBuilder().apply(builderAction).toString()", string);
        this.f8197m = string;
        return string;
    }
}
