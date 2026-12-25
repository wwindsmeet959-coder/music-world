package p053o;

import D2.c;
import J.I;
import J.InterfaceC0102c0;
import android.content.Context;
import android.view.View;
import p013d1.AbstractC0558k;
import p013d1.AbstractC0563p;
import p068s.i;
import p068s.j;
import p068s.k;
import p072t.m0;
import p080v.N;
import p081v0.M;
import p090y.G0;

/* JADX INFO: loaded from: classes.dex */
public final class J implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9190c;

    public /* synthetic */ J(Object obj, Object obj2, int i4) {
        this.f9188a = i4;
        this.f9189b = obj;
        this.f9190c = obj2;
    }

    @Override // J.I
    public final void a() {
        Object obj = this.f9190c;
        Object obj2 = this.f9189b;
        switch (this.f9188a) {
            case 0:
                ((H) obj2).f9179a.n((E) obj);
                break;
            case 1:
                ((h0) obj2).f9355j.remove((h0) obj);
                break;
            case 2:
                h0 h0Var = (h0) obj2;
                a0 a0Var = (a0) ((b0) obj).f9290b.getValue();
                if (a0Var != null) {
                    h0Var.f9354i.remove(a0Var.f9277d);
                }
                break;
            case 3:
                ((h0) obj2).f9354i.remove((d0) obj);
                break;
            case 4:
                m0 m0Var = (m0) obj2;
                int i4 = m0Var.f10902s - 1;
                m0Var.f10902s = i4;
                if (i4 == 0) {
                    int i5 = AbstractC0563p.f7539a;
                    View view = (View) obj;
                    AbstractC0558k.b(view, null);
                    AbstractC0563p.a(view, null);
                    view.removeOnAttachStateChangeListener(m0Var.f10903t);
                }
                break;
            case 5:
                ((N) obj2).f11568c.add(obj);
                break;
            case 6:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((M) obj);
                break;
            case 7:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((p081v0.N) obj);
                break;
            case 8:
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) obj2;
                k kVar = (k) interfaceC0102c0.getValue();
                if (kVar != null) {
                    j jVar = new j(kVar);
                    i iVar = (i) obj;
                    if (iVar != null) {
                        iVar.b(jVar);
                    }
                    interfaceC0102c0.setValue(null);
                }
                break;
            default:
                ((G0) obj2).f12317d.remove((c) obj);
                break;
        }
    }
}
