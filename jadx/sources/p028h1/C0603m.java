package p028h1;

import E1.b;
import E2.l;
import Q2.C0170n;
import Q2.S;
import Q2.f0;
import S1.f;
import android.graphics.Typeface;
import androidx.media3.common.util.Log;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k3.d;
import l3.e;
import l3.h;
import p047m1.p;
import p047m1.q;
import p049n.AbstractC0636b;
import p049n.z;
import p053o.A;
import p053o.InterfaceC0657s;
import p053o.q0;
import p053o.r;
import p064q2.y;
import p083v2.a;
import w2.c;

/* JADX INFO: renamed from: h1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0603m implements q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f8135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f8136g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [h1.m.<init>(o.A):void, k3.d.<init>(float, float, o.r):void] */
    public /* synthetic */ C0603m(Object obj) {
        this.f8133d = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(c cVar) {
        C0599i c0599i;
        C0603m c0603m;
        C0593c c0593c;
        if (cVar instanceof C0599i) {
            c0599i = (C0599i) cVar;
            int i4 = c0599i.f8111g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c0599i.f8111g = i4 - Integer.MIN_VALUE;
            } else {
                c0599i = new C0599i(this, cVar);
            }
        } else {
            c0599i = new C0599i(this, cVar);
        }
        Object objE = c0599i.f8109e;
        a aVar = a.f12117d;
        int i5 = c0599i.f8111g;
        if (i5 == 0) {
            p064q2.a.e(objE);
            List list = (List) this.f8135f;
            P p4 = (P) this.f8136g;
            if (list == null || list.isEmpty()) {
                c0599i.f8108d = this;
                c0599i.f8111g = 1;
                objE = P.e(p4, false, c0599i);
                if (objE == aVar) {
                    return aVar;
                }
                c0603m = this;
                c0593c = (C0593c) objE;
            } else {
                Z zF = p4.f();
                C0602l c0602l = new C0602l(p4, this, null);
                c0599i.f8108d = this;
                c0599i.f8111g = 2;
                objE = zF.b(c0602l, c0599i);
                if (objE == aVar) {
                    return aVar;
                }
                c0603m = this;
                c0593c = (C0593c) objE;
            }
        } else if (i5 == 1) {
            c0603m = c0599i.f8108d;
            p064q2.a.e(objE);
            c0593c = (C0593c) objE;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0603m = c0599i.f8108d;
            p064q2.a.e(objE);
            c0593c = (C0593c) objE;
        }
        ((P) c0603m.f8136g).f8053g.b(c0593c);
        return y.f10150a;
    }

    public void c(ArrayDeque arrayDeque, Object obj) {
        synchronized (this) {
            if (!arrayDeque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        j();
    }

    public void d(e eVar) {
        l.e("call", eVar);
        eVar.f8877e.decrementAndGet();
        c((ArrayDeque) this.f8135f, eVar);
    }

    @Override // p053o.p0
    public r e(long j4, r rVar, r rVar2, r rVar3) {
        if (((r) this.f8135f) == null) {
            this.f8135f = rVar3.c();
        }
        r rVar4 = (r) this.f8135f;
        if (rVar4 == null) {
            l.i("velocityVector");
            throw null;
        }
        int iB = rVar4.b();
        for (int i4 = 0; i4 < iB; i4++) {
            r rVar5 = (r) this.f8135f;
            if (rVar5 == null) {
                l.i("velocityVector");
                throw null;
            }
            rVar5.e(((InterfaceC0657s) this.f8133d).get(i4).c(j4, rVar.a(i4), rVar2.a(i4), rVar3.a(i4)), i4);
        }
        r rVar6 = (r) this.f8135f;
        if (rVar6 != null) {
            return rVar6;
        }
        l.i("velocityVector");
        throw null;
    }

    @Override // p053o.p0
    public r f(long j4, r rVar, r rVar2, r rVar3) {
        if (((r) this.f8134e) == null) {
            this.f8134e = rVar.c();
        }
        r rVar4 = (r) this.f8134e;
        if (rVar4 == null) {
            l.i("valueVector");
            throw null;
        }
        int iB = rVar4.b();
        for (int i4 = 0; i4 < iB; i4++) {
            r rVar5 = (r) this.f8134e;
            if (rVar5 == null) {
                l.i("valueVector");
                throw null;
            }
            rVar5.e(((InterfaceC0657s) this.f8133d).get(i4).b(j4, rVar.a(i4), rVar2.a(i4), rVar3.a(i4)), i4);
        }
        r rVar6 = (r) this.f8134e;
        if (rVar6 != null) {
            return rVar6;
        }
        l.i("valueVector");
        throw null;
    }

    @Override // p053o.p0
    public long g(r rVar, r rVar2, r rVar3) {
        Iterator it = b.h0(0, rVar.b()).iterator();
        long jMax = 0;
        while (((K2.c) it).f2467f) {
            int iA = ((K2.c) it).a();
            jMax = Math.max(jMax, ((InterfaceC0657s) this.f8133d).get(iA).d(rVar.a(iA), rVar2.a(iA), rVar3.a(iA)));
        }
        return jMax;
    }

    @Override // p053o.p0
    public r h(r rVar, r rVar2, r rVar3) {
        if (((r) this.f8136g) == null) {
            this.f8136g = rVar3.c();
        }
        r rVar4 = (r) this.f8136g;
        if (rVar4 == null) {
            l.i("endVelocityVector");
            throw null;
        }
        int iB = rVar4.b();
        for (int i4 = 0; i4 < iB; i4++) {
            r rVar5 = (r) this.f8136g;
            if (rVar5 == null) {
                l.i("endVelocityVector");
                throw null;
            }
            rVar5.e(((InterfaceC0657s) this.f8133d).get(i4).e(rVar.a(i4), rVar2.a(i4), rVar3.a(i4)), i4);
        }
        r rVar6 = (r) this.f8136g;
        if (rVar6 != null) {
            return rVar6;
        }
        l.i("endVelocityVector");
        throw null;
    }

    public r i(long j4, r rVar, r rVar2) {
        if (((r) this.f8135f) == null) {
            this.f8135f = rVar.c();
        }
        r rVar3 = (r) this.f8135f;
        if (rVar3 == null) {
            l.i("velocityVector");
            throw null;
        }
        int iB = rVar3.b();
        for (int i4 = 0; i4 < iB; i4++) {
            r rVar4 = (r) this.f8135f;
            if (rVar4 == null) {
                l.i("velocityVector");
                throw null;
            }
            rVar.getClass();
            long j5 = j4 / 1000000;
            p049n.y yVarA = ((z) ((d) this.f8133d).f8683e).a(rVar2.a(i4));
            long j6 = yVarA.f9110c;
            rVar4.e((((Math.signum(yVarA.f9108a) * AbstractC0636b.a(j6 > 0 ? j5 / j6 : 1.0f).f9030b) * yVarA.f9109b) / j6) * 1000.0f, i4);
        }
        r rVar5 = (r) this.f8135f;
        if (rVar5 != null) {
            return rVar5;
        }
        l.i("velocityVector");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x0072 A[Catch: all -> 0x00a5, TryCatch #2 {all -> 0x00a5, blocks: (B:22:0x006c, B:24:0x0072, B:27:0x00a7), top: B:53:0x006c }] */
    /* JADX WARN: Code duplicated, block: B:53:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0072, please report this as an issue */
    public void j() {
        int size;
        int i4;
        e eVar;
        byte[] bArr = i3.b.f8574a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.f8134e).iterator();
                l.d("readyAsyncCalls.iterator()", it);
                while (it.hasNext()) {
                    e eVar2 = (e) it.next();
                    if (((ArrayDeque) this.f8135f).size() >= 64) {
                        break;
                    }
                    if (eVar2.f8877e.get() < 5) {
                        it.remove();
                        eVar2.f8877e.incrementAndGet();
                        arrayList.add(eVar2);
                        ((ArrayDeque) this.f8135f).add(eVar2);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.f8135f).size();
                    ((ArrayDeque) this.f8136g).size();
                }
                size = arrayList.size();
                for (i4 = 0; i4 < size; i4++) {
                    eVar = (e) arrayList.get(i4);
                    synchronized (this) {
                        try {
                            if (((ThreadPoolExecutor) this.f8133d) == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                String str = i3.b.f8580g + " Dispatcher";
                                l.e("name", str);
                                this.f8133d = new ThreadPoolExecutor(0, Log.LOG_LEVEL_OFF, 60L, timeUnit, synchronousQueue, new i3.a(str, false));
                            }
                            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f8133d;
                            l.b(threadPoolExecutor);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    eVar.getClass();
                    h hVar = eVar.f8878f;
                    C0603m c0603m = hVar.f8881d.f8299d;
                    byte[] bArr2 = i3.b.f8574a;
                    try {
                        try {
                            threadPoolExecutor.execute(eVar);
                        } catch (RejectedExecutionException e4) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e4);
                            hVar.i(interruptedIOException);
                            f fVar = eVar.f8876d;
                            if (!hVar.f8893p) {
                                fVar.f3163e.resumeWith(p064q2.a.b(interruptedIOException));
                            }
                            hVar.f8881d.f8299d.d(eVar);
                        }
                    } catch (Throwable th2) {
                        hVar.f8881d.f8299d.d(eVar);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        size = arrayList.size();
        while (i4 < size) {
            eVar = (e) arrayList.get(i4);
            synchronized (this) {
                if (((ThreadPoolExecutor) this.f8133d) == null) {
                    TimeUnit timeUnit2 = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue2 = new SynchronousQueue();
                    String str2 = i3.b.f8580g + " Dispatcher";
                    l.e("name", str2);
                    this.f8133d = new ThreadPoolExecutor(0, Log.LOG_LEVEL_OFF, 60L, timeUnit2, synchronousQueue2, new i3.a(str2, false));
                }
                ThreadPoolExecutor threadPoolExecutor2 = (ThreadPoolExecutor) this.f8133d;
                l.b(threadPoolExecutor2);
                eVar.getClass();
                h hVar2 = eVar.f8878f;
                C0603m c0603m2 = hVar2.f8881d.f8299d;
                byte[] bArr3 = i3.b.f8574a;
                threadPoolExecutor2.execute(eVar);
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0031 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:? */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object k(c cVar) throws Throwable {
        U u4;
        C0603m c0603m;
        Y2.a aVar;
        Y2.a aVar2;
        Throwable th;
        C0603m c0603m2;
        if (cVar instanceof U) {
            u4 = (U) cVar;
            int i4 = u4.f8068h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                u4.f8068h = i4 - Integer.MIN_VALUE;
            } else {
                u4 = new U(this, cVar);
            }
        } else {
            u4 = new U(this, cVar);
        }
        Object obj = u4.f8066f;
        a aVar3 = a.f12117d;
        int i5 = u4.f8068h;
        y yVar = y.f10150a;
        try {
            if (i5 == 0) {
                p064q2.a.e(obj);
                C0170n c0170n = (C0170n) this.f8134e;
                c0170n.getClass();
                if (!(f0.f2958d.get(c0170n) instanceof S)) {
                    return yVar;
                }
                u4.f8064d = this;
                Y2.c cVar2 = (Y2.c) this.f8133d;
                u4.f8065e = cVar2;
                u4.f8068h = 1;
                if (cVar2.c(null, u4) == aVar3) {
                    return aVar3;
                }
                c0603m = this;
                aVar = cVar2;
            } else {
                if (i5 != 1) {
                    if (i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = u4.f8065e;
                    c0603m2 = u4.f8064d;
                    try {
                        p064q2.a.e(obj);
                        aVar2 = aVar2;
                        ((C0170n) c0603m2.f8134e).Q(yVar);
                        ((Y2.c) aVar2).e(null);
                        return yVar;
                    } catch (Throwable th2) {
                        th = th2;
                        ((Y2.c) aVar2).e(null);
                        throw th;
                    }
                }
                Y2.a aVar4 = u4.f8065e;
                c0603m = u4.f8064d;
                p064q2.a.e(obj);
                aVar = aVar4;
            }
            C0170n c0170n2 = (C0170n) c0603m.f8134e;
            c0170n2.getClass();
            if (!(f0.f2958d.get(c0170n2) instanceof S)) {
                ((Y2.c) aVar).e(null);
                return yVar;
            }
            u4.f8064d = c0603m;
            u4.f8065e = aVar;
            u4.f8068h = 2;
            if (c0603m.b(u4) == aVar3) {
                return aVar3;
            }
            aVar2 = aVar;
            c0603m2 = c0603m;
            ((C0170n) c0603m2.f8134e).Q(yVar);
            ((Y2.c) aVar2).e(null);
            return yVar;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            ((Y2.c) aVar2).e(null);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C0603m(Typeface typeface, p051n1.b bVar) {
        int i4;
        int i5;
        this.f8136g = typeface;
        this.f8133d = bVar;
        this.f8135f = new p(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i6 = iA + bVar.f9133d;
            i4 = ((ByteBuffer) bVar.f9136g).getInt(((ByteBuffer) bVar.f9136g).getInt(i6) + i6);
        } else {
            i4 = 0;
        }
        this.f8134e = new char[i4 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i7 = iA2 + bVar.f9133d;
            i5 = ((ByteBuffer) bVar.f9136g).getInt(((ByteBuffer) bVar.f9136g).getInt(i7) + i7);
        } else {
            i5 = 0;
        }
        for (int i8 = 0; i8 < i5; i8++) {
            q qVar = new q(this, i8);
            p051n1.a aVarC = qVar.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarC.f9136g).getInt(iA3 + aVarC.f9133d) : 0, (char[]) this.f8134e, i8 * 2);
            if (!(qVar.b() > 0)) {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
            ((p) this.f8135f).a(qVar, 0, qVar.b() - 1);
        }
    }

    public C0603m(A a3) {
        this(new d(4, a3));
    }
}
