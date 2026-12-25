package p028h1;

import java.io.Serializable;
import java.util.Iterator;
import p018f.b;
import w2.c;

/* JADX INFO: renamed from: h1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0595e extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f8095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Iterator f8096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f8097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8098g;

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        this.f8097f = obj;
        this.f8098g |= Integer.MIN_VALUE;
        return b.b(null, null, this);
    }
}
