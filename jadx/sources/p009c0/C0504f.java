package p009c0;

import android.os.Build;
import com.ar.music.app.R;
import p019f0.d;
import p019f0.e;
import p019f0.g;
import p019f0.i;
import p023g0.a;
import p023g0.b;
import p081v0.C0897t;

/* JADX INFO: renamed from: c0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0504f implements z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f7266d = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0897t f7267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f7268b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f7269c;

    public C0504f(C0897t c0897t) {
        this.f7267a = c0897t;
    }

    @Override // p009c0.z
    public final void a(p019f0.b bVar) {
        synchronized (this.f7268b) {
            if (!bVar.f7802r) {
                bVar.f7802r = true;
                bVar.b();
            }
        }
    }

    @Override // p009c0.z
    public final p019f0.b b() {
        d iVar;
        p019f0.b bVar;
        synchronized (this.f7268b) {
            try {
                C0897t c0897t = this.f7267a;
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 29) {
                    AbstractC0503e.a(c0897t);
                }
                if (i4 >= 29) {
                    iVar = new g();
                } else if (f7266d) {
                    try {
                        iVar = new e(this.f7267a, new C0516s(), new p015e0.b());
                    } catch (Throwable unused) {
                        f7266d = false;
                        iVar = new i(c(this.f7267a));
                    }
                } else {
                    iVar = new i(c(this.f7267a));
                }
                bVar = new p019f0.b(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public final a c(C0897t c0897t) {
        b bVar = this.f7269c;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(c0897t.getContext());
        bVar2.setClipChildren(false);
        bVar2.setClipToPadding(false);
        bVar2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        c0897t.addView(bVar2, -1);
        this.f7269c = bVar2;
        return bVar2;
    }
}
