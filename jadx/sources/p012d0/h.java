package p012d0;

import p041l.k;
import p041l.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f7446a;

    static {
        q qVar = d.f7420c;
        int i4 = qVar.f7417c;
        e eVar = new e(qVar, qVar, 1);
        l lVar = d.f7437t;
        int i5 = lVar.f7417c << 6;
        int i6 = qVar.f7417c;
        int i7 = i5 | i6;
        g gVar = new g(qVar, lVar, 0);
        int i8 = (i6 << 6) | lVar.f7417c;
        g gVar2 = new g(lVar, qVar, 0);
        s sVar = k.f8754a;
        s sVar2 = new s();
        sVar2.i(i4 | (i4 << 6), eVar);
        sVar2.i(i7, gVar);
        sVar2.i(i8, gVar2);
        f7446a = sVar2;
    }
}
