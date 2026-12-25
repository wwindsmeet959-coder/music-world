package com.google.common.util.concurrent;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class m {
    public static /* synthetic */ boolean a(Unsafe unsafe, q qVar, long j4, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(qVar, j4, obj, obj2)) {
            if (unsafe.getObject(qVar, j4) != obj) {
                return false;
            }
        }
        return true;
    }
}
