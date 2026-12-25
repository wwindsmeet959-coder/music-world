package p080v;

import B.j;
import I0.C0091h;

/* JADX INFO: renamed from: v.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0847h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0091h f11608c;

    public C0847h(int i4, int i5, C0091h c0091h) {
        this.f11606a = i4;
        this.f11607b = i5;
        this.f11608c = c0091h;
        if (i4 < 0) {
            throw new IllegalArgumentException(j.g(i4, "startIndex should be >= 0, but was ").toString());
        }
        if (i5 <= 0) {
            throw new IllegalArgumentException(j.g(i5, "size should be >0, but was ").toString());
        }
    }
}
