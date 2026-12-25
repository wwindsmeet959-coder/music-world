package p069s0;

import D2.c;
import P0.h;
import P0.k;
import android.support.v4.media.session.b;
import p077u0.T;

/* JADX INFO: loaded from: classes.dex */
public abstract class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10623a;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: s0.Q */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(P p4, Q q4) {
        p4.getClass();
        if (q4 instanceof T) {
            ((T) q4).X(p4.f10623a);
        }
    }

    public static void d(P p4, Q q4, int i4, int i5) {
        p4.getClass();
        long jD = b.d(i4, i5);
        a(p4, q4);
        q4.q0(h.c(jD, q4.f10628h), 0.0f, null);
    }

    public static void e(P p4, Q q4, long j4) {
        p4.getClass();
        a(p4, q4);
        q4.q0(h.c(j4, q4.f10628h), 0.0f, null);
    }

    public static void f(P p4, Q q4, int i4, int i5) {
        long jD = b.d(i4, i5);
        if (p4.b() == k.f2771d || p4.c() == 0) {
            a(p4, q4);
            q4.q0(h.c(jD, q4.f10628h), 0.0f, null);
        } else {
            long jD2 = b.d((p4.c() - q4.f10624d) - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            a(p4, q4);
            q4.q0(h.c(jD2, q4.f10628h), 0.0f, null);
        }
    }

    public static void g(P p4, Q q4, int i4, int i5) {
        int i6 = T.f10633b;
        S s3 = S.f10629f;
        long jD = b.d(i4, i5);
        if (p4.b() == k.f2771d || p4.c() == 0) {
            a(p4, q4);
            q4.q0(h.c(jD, q4.f10628h), 0.0f, s3);
        } else {
            long jD2 = b.d((p4.c() - q4.f10624d) - ((int) (jD >> 32)), (int) (jD & 4294967295L));
            a(p4, q4);
            q4.q0(h.c(jD2, q4.f10628h), 0.0f, s3);
        }
    }

    public static void h(P p4, Q q4, c cVar) {
        p4.getClass();
        long jD = b.d(0, 0);
        a(p4, q4);
        q4.q0(h.c(jD, q4.f10628h), 0.0f, cVar);
    }

    public abstract k b();

    public abstract int c();
}
