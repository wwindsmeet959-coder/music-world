package p008c;

import D2.a;
import F.t;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import d.e;
import java.util.Iterator;
import java.util.ListIterator;
import p067r2.j;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f7186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f7187b = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f7188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f7189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f7190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7192g;

    public z(t tVar) {
        this.f7186a = tVar;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            this.f7189d = i4 >= 34 ? w.f7179a.a(new s(this, 0), new s(this, 1), new t(this, 0), new t(this, 1)) : u.f7174a.a(new t(this, 2));
        }
    }

    public final void a() {
        Object objPrevious;
        if (this.f7188c == null) {
            j jVar = this.f7187b;
            ListIterator<E> listIterator = jVar.listIterator(jVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((e) objPrevious).f7400a);
        }
        this.f7188c = null;
    }

    public final void b() {
        Object objPrevious;
        e eVar = this.f7188c;
        if (eVar == null) {
            j jVar = this.f7187b;
            ListIterator listIterator = jVar.listIterator(jVar.a());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((e) objPrevious).f7400a);
            eVar = (e) objPrevious;
        }
        this.f7188c = null;
        if (eVar != null) {
            ((a) eVar.f7403d.getValue()).a();
        } else {
            this.f7186a.run();
        }
    }

    public final void c(boolean z3) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f7190e;
        OnBackInvokedCallback onBackInvokedCallback = this.f7189d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        u uVar = u.f7174a;
        if (z3 && !this.f7191f) {
            uVar.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f7191f = true;
        } else {
            if (z3 || !this.f7191f) {
                return;
            }
            uVar.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f7191f = false;
        }
    }

    public final void d() {
        boolean z3 = this.f7192g;
        boolean z4 = false;
        j jVar = this.f7187b;
        if (jVar == null || !jVar.isEmpty()) {
            Iterator it = jVar.iterator();
            while (it.hasNext()) {
                if (((e) it.next()).f7400a) {
                    z4 = true;
                    break;
                }
            }
        }
        this.f7192g = z4;
        if (z4 == z3 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        c(z4);
    }
}
