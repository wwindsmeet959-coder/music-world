package I0;

import android.content.res.AssetManager;
import android.graphics.Typeface;

/* JADX INFO: renamed from: I0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0084a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f1719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f1720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Typeface f1723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AssetManager f1724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1725g;

    public C0084a(AssetManager assetManager, String str, y yVar, int i4, x xVar) {
        this.f1719a = xVar;
        this.f1720b = yVar;
        this.f1721c = i4;
        this.f1724f = assetManager;
        this.f1725g = str;
        this.f1723e = G.f1709a.a(assetManager, str, null, xVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0084a)) {
            return false;
        }
        C0084a c0084a = (C0084a) obj;
        if (E2.l.a(this.f1725g, c0084a.f1725g)) {
            return E2.l.a(this.f1719a, c0084a.f1719a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1719a.f1767a.hashCode() + (this.f1725g.hashCode() * 31);
    }

    public final String toString() {
        return "Font(assetManager, path=" + this.f1725g + ", weight=" + this.f1720b + ", style=" + ((Object) s.b(this.f1721c)) + ')';
    }
}
