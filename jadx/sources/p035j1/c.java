package p035j1;

import E2.l;
import java.io.FileNotFoundException;
import p013d1.r;
import p028h1.InterfaceC0591a;
import p043l1.b;
import p043l1.i;
import p083v2.a;
import u3.D;
import u3.v;
import u3.z;

/* JADX INFO: loaded from: classes.dex */
public class c implements InterfaceC0591a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f8600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f8601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f8602c;

    public c(v vVar, z zVar) {
        l.e("fileSystem", vVar);
        l.e("path", zVar);
        this.f8600a = vVar;
        this.f8601b = zVar;
        this.f8602c = new a();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0085 A[Catch: FileNotFoundException -> 0x0089, TRY_ENTER, TryCatch #3 {FileNotFoundException -> 0x0089, blocks: (B:43:0x0085, B:46:0x008d, B:20:0x0043), top: B:60:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x008d A[Catch: FileNotFoundException -> 0x0089, TRY_LEAVE, TryCatch #3 {FileNotFoundException -> 0x0089, blocks: (B:43:0x0085, B:46:0x008d, B:20:0x0043), top: B:60:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(c cVar, w2.c cVar2) throws Throwable {
        b bVar;
        c cVar3;
        FileNotFoundException e4;
        D d4;
        Throwable th;
        if (cVar2 instanceof b) {
            bVar = (b) cVar2;
            int i4 = bVar.f8599h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.f8599h = i4 - Integer.MIN_VALUE;
            } else {
                bVar = new b(cVar, cVar2);
            }
        } else {
            bVar = new b(cVar, cVar2);
        }
        Object obj = bVar.f8597f;
        a aVar = a.f12117d;
        int i5 = bVar.f8599h;
        Throwable th2 = null;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d4 = bVar.f8596e;
            cVar3 = bVar.f8595d;
            try {
                p064q2.a.e(obj);
                if (d4 != null) {
                    try {
                        d4.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (d4 != null) {
                    try {
                        d4.close();
                    } catch (Throwable th5) {
                        try {
                            p064q2.a.a(th, th5);
                        } catch (FileNotFoundException e5) {
                            e4 = e5;
                            if (cVar3.f8600a.e(cVar3.f8601b)) {
                                throw e4;
                            }
                            return new b(true);
                        }
                    }
                }
                th2 = th;
                obj = null;
            }
            if (th2 == null) {
                throw th2;
            }
            l.b(obj);
            return obj;
        }
        p064q2.a.e(obj);
        if (cVar.f8602c.f8594a.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
        try {
            D d5 = r.d(cVar.f8600a.k(cVar.f8601b));
            try {
                i iVar = i.f8834a;
                bVar.f8595d = cVar;
                bVar.f8596e = d5;
                bVar.f8599h = 1;
                b bVarA = iVar.a(d5);
                if (bVarA == aVar) {
                    return aVar;
                }
                cVar3 = cVar;
                d4 = d5;
                obj = bVarA;
                if (d4 != null) {
                    d4.close();
                }
                if (th2 == null) {
                    throw th2;
                }
                l.b(obj);
                return obj;
            } catch (Throwable th6) {
                cVar3 = cVar;
                d4 = d5;
                th = th6;
                if (d4 != null) {
                    d4.close();
                }
                th2 = th;
                obj = null;
            }
        } catch (FileNotFoundException e6) {
            cVar3 = cVar;
            e4 = e6;
            if (cVar3.f8600a.e(cVar3.f8601b)) {
                return new b(true);
            }
            throw e4;
        }
    }

    @Override // p028h1.InterfaceC0591a
    public final void close() {
        this.f8602c.f8594a.set(true);
    }
}
