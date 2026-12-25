package p033j;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p013d1.S;

/* JADX INFO: loaded from: classes.dex */
public final class d extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f8586b = Executors.newFixedThreadPool(4, new c());
}
