package p031i0;

import B.j;
import E2.l;
import F2.a;
import O.g;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F extends H implements Iterable, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f8405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f8406i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f8407j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f8408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f8409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f8410m;

    public F(String str, float f4, float f5, float f6, float f7, float f8, float f9, float f10, List list, List list2) {
        this.f8401d = str;
        this.f8402e = f4;
        this.f8403f = f5;
        this.f8404g = f6;
        this.f8405h = f7;
        this.f8406i = f8;
        this.f8407j = f9;
        this.f8408k = f10;
        this.f8409l = list;
        this.f8410m = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof F)) {
            F f4 = (F) obj;
            return l.a(this.f8401d, f4.f8401d) && this.f8402e == f4.f8402e && this.f8403f == f4.f8403f && this.f8404g == f4.f8404g && this.f8405h == f4.f8405h && this.f8406i == f4.f8406i && this.f8407j == f4.f8407j && this.f8408k == f4.f8408k && l.a(this.f8409l, f4.f8409l) && l.a(this.f8410m, f4.f8410m);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8410m.hashCode() + j.c(this.f8409l, p046m0.a.a(this.f8408k, p046m0.a.a(this.f8407j, p046m0.a.a(this.f8406i, p046m0.a.a(this.f8405h, p046m0.a.a(this.f8404g, p046m0.a.a(this.f8403f, p046m0.a.a(this.f8402e, this.f8401d.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g(this);
    }
}
