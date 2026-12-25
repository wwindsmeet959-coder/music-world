package p031i0;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.util.ArrayList;
import p009c0.C0518u;
import p009c0.S;
import p013d1.r;

/* JADX INFO: renamed from: i0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0620e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8474g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8475h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f8476i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0619d f8477j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8478k;

    public C0620e(String str, float f4, float f5, float f6, float f7, long j4, int i4, boolean z3, int i5) {
        String str2 = (i5 & 1) != 0 ? "" : str;
        long j5 = (i5 & 32) != 0 ? C0518u.f7299h : j4;
        int i6 = (i5 & 64) != 0 ? 5 : i4;
        this.f8468a = str2;
        this.f8469b = f4;
        this.f8470c = f5;
        this.f8471d = f6;
        this.f8472e = f7;
        this.f8473f = j5;
        this.f8474g = i6;
        this.f8475h = z3;
        ArrayList arrayList = new ArrayList();
        this.f8476i = arrayList;
        C0619d c0619d = new C0619d(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED);
        this.f8477j = c0619d;
        arrayList.add(c0619d);
    }

    public static void a(C0620e c0620e, ArrayList arrayList, S s3) {
        if (c0620e.f8478k) {
            r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            throw null;
        }
        ArrayList arrayList2 = c0620e.f8476i;
        ((C0619d) arrayList2.get(arrayList2.size() - 1)).f8467j.add(new J("", arrayList, 0, s3, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final C0621f b() {
        if (this.f8478k) {
            r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            throw null;
        }
        while (true) {
            ArrayList arrayList = this.f8476i;
            if (arrayList.size() <= 1) {
                C0619d c0619d = this.f8477j;
                C0621f c0621f = new C0621f(this.f8468a, this.f8469b, this.f8470c, this.f8471d, this.f8472e, new F(c0619d.f8458a, c0619d.f8459b, c0619d.f8460c, c0619d.f8461d, c0619d.f8462e, c0619d.f8463f, c0619d.f8464g, c0619d.f8465h, c0619d.f8466i, c0619d.f8467j), this.f8473f, this.f8474g, this.f8475h);
                this.f8478k = true;
                return c0621f;
            }
            if (this.f8478k) {
                r.r("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                throw null;
            }
            C0619d c0619d2 = (C0619d) arrayList.remove(arrayList.size() - 1);
            ((C0619d) arrayList.get(arrayList.size() - 1)).f8467j.add(new F(c0619d2.f8458a, c0619d2.f8459b, c0619d2.f8460c, c0619d2.f8461d, c0619d2.f8462e, c0619d2.f8463f, c0619d2.f8464g, c0619d2.f8465h, c0619d2.f8466i, c0619d2.f8467j));
        }
    }
}
