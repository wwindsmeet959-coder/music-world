package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class k {
    public static /* synthetic */ boolean a(Unsafe unsafe, q qVar, long j4, p pVar, p pVar2) {
        while (!unsafe.compareAndSwapObject(qVar, j4, pVar, pVar2)) {
            if (unsafe.getObject(qVar, j4) != pVar) {
                return false;
            }
        }
        return true;
    }
}
