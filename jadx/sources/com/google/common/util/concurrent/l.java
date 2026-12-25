package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l {
    public static /* synthetic */ boolean a(Unsafe unsafe, q qVar, long j4, C0543e c0543e, C0543e c0543e2) {
        while (!unsafe.compareAndSwapObject(qVar, j4, c0543e, c0543e2)) {
            if (unsafe.getObject(qVar, j4) != c0543e) {
                return false;
            }
        }
        return true;
    }
}
