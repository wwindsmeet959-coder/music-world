package p031i0;

import java.util.ArrayList;
import java.util.List;
import p067r2.t;

/* JADX INFO: renamed from: i0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0619d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8462e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8463f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8464g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8465h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f8466i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f8467j;

    public C0619d(String str, float f4, float f5, float f6, float f7, float f8, float f9, float f10, List list, int i4) {
        str = (i4 & 1) != 0 ? "" : str;
        f4 = (i4 & 2) != 0 ? 0.0f : f4;
        f5 = (i4 & 4) != 0 ? 0.0f : f5;
        f6 = (i4 & 8) != 0 ? 0.0f : f6;
        f7 = (i4 & 16) != 0 ? 1.0f : f7;
        f8 = (i4 & 32) != 0 ? 1.0f : f8;
        f9 = (i4 & 64) != 0 ? 0.0f : f9;
        f10 = (i4 & 128) != 0 ? 0.0f : f10;
        if ((i4 & 256) != 0) {
            int i5 = G.f8411a;
            list = t.f10570d;
        }
        ArrayList arrayList = new ArrayList();
        this.f8458a = str;
        this.f8459b = f4;
        this.f8460c = f5;
        this.f8461d = f6;
        this.f8462e = f7;
        this.f8463f = f8;
        this.f8464g = f9;
        this.f8465h = f10;
        this.f8466i = list;
        this.f8467j = arrayList;
    }
}
