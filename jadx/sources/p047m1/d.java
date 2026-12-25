package p047m1;

import I0.C0091h;
import android.os.Build;
import java.util.ArrayList;
import p013d1.L;
import p013d1.S;
import p028h1.C0603m;

/* JADX INFO: loaded from: classes.dex */
public final class d extends L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f8956a;

    public d(e eVar) {
        this.f8956a = eVar;
    }

    @Override // p013d1.L
    public final void n(Throwable th) {
        this.f8956a.f8957a.e(th);
    }

    @Override // p013d1.L
    public final void o(C0603m c0603m) {
        e eVar = this.f8956a;
        eVar.f8959c = c0603m;
        C0603m c0603m2 = eVar.f8959c;
        h hVar = eVar.f8957a;
        eVar.f8958b = new C0091h(c0603m2, hVar.f8970g, hVar.f8972i, Build.VERSION.SDK_INT >= 34 ? k.a() : S.k());
        h hVar2 = eVar.f8957a;
        hVar2.getClass();
        ArrayList arrayList = new ArrayList();
        hVar2.f8964a.writeLock().lock();
        try {
            hVar2.f8966c = 1;
            arrayList.addAll(hVar2.f8965b);
            hVar2.f8965b.clear();
            hVar2.f8964a.writeLock().unlock();
            hVar2.f8967d.post(new f(arrayList, hVar2.f8966c, null));
        } catch (Throwable th) {
            hVar2.f8964a.writeLock().unlock();
            throw th;
        }
    }
}
