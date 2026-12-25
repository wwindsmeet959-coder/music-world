package p035j1;

import E2.l;
import java.io.RandomAccessFile;
import p013d1.r;
import p043l1.i;
import p064q2.y;
import p083v2.a;
import u3.C;
import u3.u;
import u3.v;
import u3.z;
import w2.c;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c {
    /* JADX WARN: Code duplicated, block: B:72:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Object obj, c cVar) throws Throwable {
        j jVar;
        u uVar;
        u uVar2;
        Throwable th;
        C c4;
        u uVar3;
        y yVar;
        Throwable th2;
        u uVar4;
        y yVar2;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i4 = jVar.f8636i;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jVar.f8636i = i4 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object obj2 = jVar.f8634g;
        a aVar = a.f12117d;
        int i5 = jVar.f8636i;
        y yVar3 = y.f10150a;
        Throwable th3 = null;
        if (i5 == 0) {
            p064q2.a.e(obj2);
            if (this.f8602c.f8594a.get()) {
                throw new IllegalStateException("This scope has already been closed.");
            }
            v vVar = this.f8600a;
            vVar.getClass();
            z zVar = this.f8601b;
            l.e("file", zVar);
            vVar.getClass();
            l.e("file", zVar);
            uVar = new u(true, new RandomAccessFile(zVar.f(), "rw"));
            try {
                C c5 = r.c(u.b(uVar));
                try {
                    i iVar = i.f8834a;
                    jVar.f8631d = uVar;
                    jVar.f8632e = uVar;
                    jVar.f8633f = c5;
                    jVar.f8636i = 1;
                    iVar.b(obj, c5);
                    if (yVar3 == aVar) {
                        return aVar;
                    }
                    uVar2 = uVar;
                    uVar3 = uVar2;
                    c4 = c5;
                } catch (Throwable th4) {
                    uVar2 = uVar;
                    th = th4;
                    c4 = c5;
                    if (c4 != null) {
                        c4.close();
                    }
                    th2 = th;
                    uVar4 = uVar2;
                    yVar2 = null;
                }
            } catch (Throwable th5) {
                th = th5;
                if (uVar != null) {
                    uVar.close();
                }
                th3 = th;
                yVar = null;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4 = jVar.f8633f;
            uVar3 = jVar.f8632e;
            uVar2 = jVar.f8631d;
            try {
                p064q2.a.e(obj2);
            } catch (Throwable th6) {
                th = th6;
                if (c4 != null) {
                    try {
                        c4.close();
                    } catch (Throwable th7) {
                        try {
                            p064q2.a.a(th, th7);
                        } catch (Throwable th8) {
                            th = th8;
                            uVar = uVar2;
                            if (uVar != null) {
                                try {
                                    uVar.close();
                                } catch (Throwable th9) {
                                    p064q2.a.a(th, th9);
                                }
                            }
                            th3 = th;
                            yVar = null;
                        }
                    }
                }
                th2 = th;
                uVar4 = uVar2;
                yVar2 = null;
            }
        }
        uVar3.flush();
        if (c4 != null) {
            try {
                c4.close();
            } catch (Throwable th10) {
                th2 = th10;
            }
        }
        th2 = null;
        uVar4 = uVar2;
        yVar2 = yVar3;
        if (th2 != null) {
            throw th2;
        }
        l.b(yVar2);
        if (uVar4 != null) {
            try {
                uVar4.close();
            } catch (Throwable th11) {
                th3 = th11;
            }
        }
        yVar = yVar3;
        if (th3 != null) {
            throw th3;
        }
        l.b(yVar);
        return yVar3;
    }
}
