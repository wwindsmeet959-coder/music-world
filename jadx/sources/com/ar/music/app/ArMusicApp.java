package com.ar.music.app;

import A.G;
import D0.p;
import F1.f;
import F1.l;
import P1.c;
import S1.i;
import android.app.Application;
import com.ar.music.app.ArMusicApp;
import java.io.File;
import p044l2.d;
import p052n2.b;
import p064q2.a;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public final class ArMusicApp extends Application implements f, b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f7321f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7322d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f7323e = new d(new G(15, this));

    public final l a() {
        p pVar = new p(this);
        final int i4 = 0;
        pVar.f690g = a.d(new D2.a(this) { // from class: T1.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ ArMusicApp f3368e;

            {
                this.f3368e = this;
            }

            @Override // D2.a
            public final Object a() {
                ArMusicApp arMusicApp = this.f3368e;
                switch (i4) {
                    case 0:
                        int i5 = ArMusicApp.f7321f;
                        N1.a aVar = new N1.a(arMusicApp);
                        aVar.f2593b = 0.2d;
                        return aVar.a();
                    default:
                        int i6 = ArMusicApp.f7321f;
                        I1.a aVar2 = new I1.a();
                        File cacheDir = arMusicApp.getCacheDir();
                        E2.l.d("getCacheDir(...)", cacheDir);
                        File fileG0 = B2.c.g0(cacheDir);
                        String str = z.f11529e;
                        aVar2.f1778a = p078u1.c.i(fileG0);
                        aVar2.f1780c = 0.0d;
                        aVar2.f1783f = 100663296L;
                        return aVar2.a();
                }
            }
        });
        final int i5 = 1;
        pVar.f691h = a.d(new D2.a(this) { // from class: T1.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ ArMusicApp f3368e;

            {
                this.f3368e = this;
            }

            @Override // D2.a
            public final Object a() {
                ArMusicApp arMusicApp = this.f3368e;
                switch (i5) {
                    case 0:
                        int i6 = ArMusicApp.f7321f;
                        N1.a aVar = new N1.a(arMusicApp);
                        aVar.f2593b = 0.2d;
                        return aVar.a();
                    default:
                        int i7 = ArMusicApp.f7321f;
                        I1.a aVar2 = new I1.a();
                        File cacheDir = arMusicApp.getCacheDir();
                        E2.l.d("getCacheDir(...)", cacheDir);
                        File fileG0 = B2.c.g0(cacheDir);
                        String str = z.f11529e;
                        aVar2.f1778a = p078u1.c.i(fileG0);
                        aVar2.f1780c = 0.0d;
                        aVar2.f1783f = 100663296L;
                        return aVar2.a();
                }
            }
        });
        i iVar = (i) pVar.f687d;
        pVar.f687d = new i(iVar.f3169a, iVar.f3170b, false, iVar.f3172d, iVar.f3173e);
        R1.b bVar = R1.b.f3030a;
        c cVar = (c) pVar.f689f;
        pVar.f689f = new c(cVar.f2787a, cVar.f2788b, cVar.f2789c, cVar.f2790d, bVar, cVar.f2792f, cVar.f2793g, cVar.f2794h, cVar.f2795i, cVar.f2796j, cVar.f2797k, cVar.f2798l, cVar.f2799m, cVar.f2800n, cVar.f2801o);
        return pVar.g();
    }

    public final void b() {
        if (!this.f7322d) {
            this.f7322d = true;
            T1.b bVar = (T1.b) this.f7323e.generatedComponent();
            bVar.getClass();
        }
        super.onCreate();
    }

    @Override // p052n2.b
    public final Object generatedComponent() {
        return this.f7323e.generatedComponent();
    }

    @Override // android.app.Application
    public final void onCreate() {
        b();
        try {
            F1.a.a(this);
        } catch (Throwable th) {
            a.b(th);
        }
    }
}
