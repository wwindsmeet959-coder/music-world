package com.ar.music.app;

import A.G;
import D0.p;
import E2.x;
import T1.o;
import T1.q;
import T2.Q;
import V1.S2;
import V1.j4;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.N;
import androidx.lifecycle.Y;
import androidx.lifecycle.Z;
import p006b1.c;
import p008c.B;
import p008c.C;
import p008c.l;
import p008c.m;
import p008c.n;
import p044l2.a;
import p044l2.f;
import p052n2.b;
import p081v0.C0869e0;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends l implements b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final /* synthetic */ int f7324B = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p f7325A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public f f7326w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile a f7327x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Object f7328y = new Object();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7329z = false;

    public MainActivity() {
        o oVar = new o(this);
        e.a aVar = this.f7147e;
        aVar.getClass();
        l lVar = aVar.f7674b;
        if (lVar != null) {
            oVar.a(lVar);
        }
        aVar.f7673a.add(oVar);
        q qVar = new q(this, 0);
        E2.f fVarA = x.a(S2.class);
        q qVar2 = new q(this, 1);
        q qVar3 = new q(this, 2);
        p pVar = new p();
        pVar.f688e = fVarA;
        pVar.f689f = qVar2;
        pVar.f690g = qVar;
        pVar.f691h = qVar3;
        this.f7325A = pVar;
    }

    @Override // p052n2.b
    public final Object generatedComponent() {
        return h().generatedComponent();
    }

    public final a h() {
        if (this.f7327x == null) {
            synchronized (this.f7328y) {
                try {
                    if (this.f7327x == null) {
                        this.f7327x = new a(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f7327x;
    }

    public final void i(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof b) {
            f fVarB = h().b();
            this.f7326w = fVarB;
            if (fVarB.b()) {
                this.f7326w.c(c());
            }
        }
    }

    @Override // p008c.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        n oVar;
        Q q4;
        Object value;
        int i4 = 0;
        int i5 = Build.VERSION.SDK_INT;
        (i5 >= 31 ? new c(this) : new G(21, this)).o();
        i(bundle);
        int i6 = m.f7164a;
        B b4 = B.f7115f;
        C c4 = new C(0, 0, b4);
        C c5 = new C(m.f7164a, m.f7165b, b4);
        View decorView = getWindow().getDecorView();
        E2.l.d("window.decorView", decorView);
        Resources resources = decorView.getResources();
        E2.l.d("view.resources", resources);
        boolean zBooleanValue = ((Boolean) b4.invoke(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        E2.l.d("view.resources", resources2);
        boolean zBooleanValue2 = ((Boolean) b4.invoke(resources2)).booleanValue();
        if (i5 >= 30) {
            oVar = new p008c.q();
        } else if (i5 >= 29) {
            oVar = new p008c.p();
        } else {
            oVar = i5 >= 28 ? new p008c.o() : new n();
        }
        Window window = getWindow();
        E2.l.d("window", window);
        oVar.b(c4, c5, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = getWindow();
        E2.l.d("window", window2);
        oVar.a(window2);
        if (bundle != null) {
            S2 s3 = (S2) this.f7325A.getValue();
            s3.f4202A = true;
            do {
                q4 = s3.f4227m;
                value = q4.getValue();
            } while (!q4.h(value, j4.a((j4) value, null, false, null, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, null, false, null, false, false, 0, null, false, null, null, false, 0.0d, null, 0, false, null, false, null, false, null, null, null, null, null, null, false, null, -50331649, 65535)));
        }
        R.a aVar = new R.a(1170192186, true, new T1.p(i4, this));
        ViewGroup.LayoutParams layoutParams = d.f.f7404a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        C0869e0 c0869e0 = childAt instanceof C0869e0 ? (C0869e0) childAt : null;
        if (c0869e0 != null) {
            c0869e0.setParentCompositionContext(null);
            c0869e0.setContent(aVar);
            return;
        }
        C0869e0 c0869e1 = new C0869e0(this);
        c0869e1.setParentCompositionContext(null);
        c0869e1.setContent(aVar);
        View decorView2 = getWindow().getDecorView();
        if (N.e(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_lifecycle_owner, this);
        }
        if (((Y) M2.l.e0(M2.l.g0(M2.l.f0(decorView2, Z.f6232h), Z.f6233i))) == null) {
            decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        }
        if (p016e1.f.j(decorView2) == null) {
            decorView2.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(c0869e1, d.f.f7404a);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f fVar = this.f7326w;
        if (fVar != null) {
            fVar.a();
        }
    }
}
