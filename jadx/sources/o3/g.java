package o3;

import android.R;
import android.view.Menu;
import p053o.AbstractC0649j;
import p057p.K;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f9624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f9625f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(K k4) {
        p005b0.d dVar = p005b0.d.f7061e;
        this.f9620a = k4;
        this.f9621b = dVar;
        this.f9622c = null;
        this.f9623d = null;
        this.f9624e = null;
        this.f9625f = null;
    }

    public static void a(int i4, Menu menu) {
        int i5;
        int iB = AbstractC0649j.b(i4);
        int iB2 = AbstractC0649j.b(i4);
        if (iB2 == 0) {
            i5 = R.string.copy;
        } else if (iB2 == 1) {
            i5 = R.string.paste;
        } else if (iB2 == 2) {
            i5 = R.string.cut;
        } else {
            if (iB2 != 3) {
                throw new B1.c();
            }
            i5 = R.string.selectAll;
        }
        menu.add(0, iB, AbstractC0649j.b(i4), i5).setShowAsAction(1);
    }

    public static void b(Menu menu, int i4, D2.a aVar) {
        if (aVar != null && menu.findItem(AbstractC0649j.b(i4)) == null) {
            a(i4, menu);
        } else {
            if (aVar != null || menu.findItem(AbstractC0649j.b(i4)) == null) {
                return;
            }
            menu.removeItem(AbstractC0649j.b(i4));
        }
    }

    public g(k3.e eVar) {
        E2.l.e("taskRunner", eVar);
        this.f9620a = eVar;
        this.f9625f = i.f9626a;
    }
}
