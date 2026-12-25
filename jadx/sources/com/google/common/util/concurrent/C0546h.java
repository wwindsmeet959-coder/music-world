package com.google.common.util.concurrent;

/* JADX INFO: renamed from: com.google.common.util.concurrent.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0546h extends AbstractC0539a {
    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean a(q qVar, C0543e c0543e, C0543e c0543e2) {
        synchronized (qVar) {
            try {
                if (qVar.listeners != c0543e) {
                    return false;
                }
                qVar.listeners = c0543e2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean b(q qVar, Object obj, Object obj2) {
        synchronized (qVar) {
            try {
                if (qVar.value != obj) {
                    return false;
                }
                qVar.value = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean c(q qVar, p pVar, p pVar2) {
        synchronized (qVar) {
            try {
                if (qVar.waiters != pVar) {
                    return false;
                }
                qVar.waiters = pVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final C0543e d(q qVar) {
        C0543e c0543e;
        C0543e c0543e2 = C0543e.f7355d;
        synchronized (qVar) {
            try {
                c0543e = qVar.listeners;
                if (c0543e != c0543e2) {
                    qVar.listeners = c0543e2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0543e;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final p e(q qVar) {
        p pVar;
        p pVar2 = p.f7372c;
        synchronized (qVar) {
            try {
                pVar = qVar.waiters;
                if (pVar != pVar2) {
                    qVar.waiters = pVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVar;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final void f(p pVar, p pVar2) {
        pVar.f7374b = pVar2;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final void g(p pVar, Thread thread) {
        pVar.f7373a = thread;
    }
}
