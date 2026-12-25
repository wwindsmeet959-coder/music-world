package h3;

import A.G;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import p028h1.C0603m;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0603m f8275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f8276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f8277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f8278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.media3.extractor.metadata.id3.a f8279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f8281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8283i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f8284j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f8285k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f8286l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SocketFactory f8287m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f8288n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f8289o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final t3.c f8290p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final f f8291q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8292r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8293s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8294t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f8295u;

    public r() {
        C0603m c0603m = new C0603m();
        c0603m.f8134e = new ArrayDeque();
        c0603m.f8135f = new ArrayDeque();
        c0603m.f8136g = new ArrayDeque();
        this.f8275a = c0603m;
        this.f8276b = new G(28);
        this.f8277c = new ArrayList();
        this.f8278d = new ArrayList();
        this.f8279e = new androidx.media3.extractor.metadata.id3.a(8);
        this.f8280f = true;
        b bVar = b.f8180a;
        this.f8281g = bVar;
        this.f8282h = true;
        this.f8283i = true;
        this.f8284j = b.f8181b;
        this.f8285k = b.f8182c;
        this.f8286l = bVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        E2.l.d("getDefault()", socketFactory);
        this.f8287m = socketFactory;
        this.f8288n = s.E;
        this.f8289o = s.D;
        this.f8290p = t3.c.f10955a;
        this.f8291q = f.f8202c;
        this.f8293s = 10000;
        this.f8294t = 10000;
        this.f8295u = 10000;
    }
}
