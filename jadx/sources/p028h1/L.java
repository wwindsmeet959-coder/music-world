package p028h1;

import D2.e;
import E2.l;
import E2.m;
import Q2.C0172p;
import java.util.concurrent.CancellationException;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class L extends m implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final L f8032e = new L(2);

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        S s3 = (S) obj;
        Throwable cancellationException = (Throwable) obj2;
        l.e("msg", s3);
        if (cancellationException == null) {
            cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        s3.f8060b.Q(new C0172p(cancellationException, false));
        return y.f10150a;
    }
}
