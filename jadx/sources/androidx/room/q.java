package androidx.room;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.view.MotionEvent;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.Lock;
import java.util.logging.Level;
import p081v0.C0897t;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7022e;

    public /* synthetic */ q(int i4, Object obj) {
        this.f7021d = i4;
        this.f7022e = obj;
    }

    public p071s2.g a() {
        r rVar = (r) this.f7022e;
        p071s2.g gVar = new p071s2.g();
        Cursor cursorQuery$default = v.query$default(rVar.f7024a, new A.A("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
        while (cursorQuery$default.moveToNext()) {
            try {
                gVar.add(Integer.valueOf(cursorQuery$default.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    android.support.v4.media.session.b.C(cursorQuery$default, th);
                    throw th2;
                }
            }
        }
        android.support.v4.media.session.b.C(cursorQuery$default, null);
        p071s2.g gVarE = p018f.b.e(gVar);
        if (!gVarE.f10732d.isEmpty()) {
            if (((r) this.f7022e).f7031h == null) {
                throw new IllegalStateException("Required value was null.");
            }
            p092y1.e eVar = ((r) this.f7022e).f7031h;
            if (eVar == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            eVar.o();
        }
        return gVarE;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setA;
        k3.a aVarC;
        long jNanoTime;
        switch (this.f7021d) {
            case 0:
                Lock closeLock$room_runtime_release = ((r) this.f7022e).f7024a.getCloseLock$room_runtime_release();
                closeLock$room_runtime_release.lock();
                try {
                    try {
                        try {
                            if (((r) this.f7022e).a() && ((r) this.f7022e).f7029f.compareAndSet(true, false) && !((r) this.f7022e).f7024a.inTransaction()) {
                                p092y1.a aVarB = ((p096z1.g) ((r) this.f7022e).f7024a.getOpenHelper()).b();
                                aVarB.H();
                                try {
                                    setA = a();
                                    aVarB.F();
                                    aVarB.d();
                                    closeLock$room_runtime_release.unlock();
                                    ((r) this.f7022e).getClass();
                                    if (setA.isEmpty()) {
                                        return;
                                    }
                                    r rVar = (r) this.f7022e;
                                    synchronized (rVar.f7033j) {
                                        Iterator it = rVar.f7033j.iterator();
                                        while (true) {
                                            p037k.b bVar = (p037k.b) it;
                                            if (bVar.hasNext()) {
                                                ((p) ((Map.Entry) bVar.next()).getValue()).a(setA);
                                            }
                                        }
                                    }
                                    return;
                                } catch (Throwable th) {
                                    aVarB.d();
                                    throw th;
                                }
                            }
                            closeLock$room_runtime_release.unlock();
                            ((r) this.f7022e).getClass();
                            return;
                        } catch (Throwable th2) {
                            closeLock$room_runtime_release.unlock();
                            ((r) this.f7022e).getClass();
                            throw th2;
                        }
                    } catch (SQLiteException e4) {
                        Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e4);
                        setA = p067r2.v.f10572d;
                    }
                } catch (IllegalStateException e5) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e5);
                    setA = p067r2.v.f10572d;
                }
                break;
            case 1:
                break;
            default:
                C0897t c0897t = (C0897t) this.f7022e;
                c0897t.removeCallbacks(this);
                MotionEvent motionEvent = c0897t.f12063p0;
                if (motionEvent != null) {
                    boolean z3 = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z3) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i4 = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i4 = 2;
                    }
                    C0897t c0897t2 = (C0897t) this.f7022e;
                    c0897t2.H(motionEvent, i4, c0897t2.f12065q0, false);
                    return;
                }
                return;
        }
        while (true) {
            k3.e eVar = (k3.e) this.f7022e;
            synchronized (eVar) {
                aVarC = eVar.c();
            }
            if (aVarC == null) {
                return;
            }
            k3.c cVar = aVarC.f8672c;
            E2.l.b(cVar);
            k3.e eVar2 = (k3.e) this.f7022e;
            boolean zIsLoggable = k3.e.f8685i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                k3.d dVar = cVar.f8676a.f8686a;
                jNanoTime = System.nanoTime();
                p016e1.f.e(aVarC, cVar, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                k3.e.a(eVar2, aVarC);
                if (zIsLoggable) {
                    k3.d dVar2 = cVar.f8676a.f8686a;
                    p016e1.f.e(aVarC, cVar, "finished run in ".concat(p016e1.f.i(System.nanoTime() - jNanoTime)));
                }
            } catch (Throwable th3) {
                try {
                    ((ThreadPoolExecutor) eVar2.f8686a.f8683e).execute(this);
                    throw th3;
                } catch (Throwable th4) {
                    if (zIsLoggable) {
                        k3.d dVar3 = cVar.f8676a.f8686a;
                        p016e1.f.e(aVarC, cVar, "failed a run in ".concat(p016e1.f.i(System.nanoTime() - jNanoTime)));
                    }
                    throw th4;
                }
            }
        }
    }
}
