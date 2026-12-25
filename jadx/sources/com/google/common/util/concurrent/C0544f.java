package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: com.google.common.util.concurrent.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0544f extends AbstractC0539a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7363e;

    public C0544f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f7359a = atomicReferenceFieldUpdater;
        this.f7360b = atomicReferenceFieldUpdater2;
        this.f7361c = atomicReferenceFieldUpdater3;
        this.f7362d = atomicReferenceFieldUpdater4;
        this.f7363e = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean a(q qVar, C0543e c0543e, C0543e c0543e2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7362d;
            if (atomicReferenceFieldUpdater.compareAndSet(qVar, c0543e, c0543e2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(qVar) == c0543e);
        return false;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean b(q qVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7363e;
            if (atomicReferenceFieldUpdater.compareAndSet(qVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(qVar) == obj);
        return false;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final boolean c(q qVar, p pVar, p pVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7361c;
            if (atomicReferenceFieldUpdater.compareAndSet(qVar, pVar, pVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(qVar) == pVar);
        return false;
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final C0543e d(q qVar) {
        return (C0543e) this.f7362d.getAndSet(qVar, C0543e.f7355d);
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final p e(q qVar) {
        return (p) this.f7361c.getAndSet(qVar, p.f7372c);
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final void f(p pVar, p pVar2) {
        this.f7360b.lazySet(pVar, pVar2);
    }

    @Override // com.google.common.util.concurrent.AbstractC0539a
    public final void g(p pVar, Thread thread) {
        this.f7359a.lazySet(pVar, thread);
    }
}
