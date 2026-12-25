package O1;

import E2.l;
import E2.z;
import N2.o;
import android.graphics.Bitmap;
import h3.m;
import h3.q;
import h3.w;
import java.io.EOFException;
import java.util.regex.Pattern;
import p013d1.AbstractC0551d;
import p064q2.g;
import p067r2.x;
import u3.C;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f2721f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(D d4) throws EOFException {
        g gVar = g.f10126e;
        final int i4 = 0;
        this.f2716a = p064q2.a.c(gVar, new D2.a(this) { // from class: O1.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f2715e;

            {
                this.f2715e = this;
            }

            @Override // D2.a
            public final Object a() {
                b bVar = this.f2715e;
                switch (i4) {
                    case 0:
                        h3.c cVar = h3.c.f8183n;
                        return AbstractC0551d.m(bVar.f2721f);
                    default:
                        String strA = bVar.f2721f.a("Content-Type");
                        if (strA == null) {
                            return null;
                        }
                        Pattern pattern = q.f8271c;
                        try {
                            return x.i(strA);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        final int i5 = 1;
        this.f2717b = p064q2.a.c(gVar, new D2.a(this) { // from class: O1.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f2715e;

            {
                this.f2715e = this;
            }

            @Override // D2.a
            public final Object a() {
                b bVar = this.f2715e;
                switch (i5) {
                    case 0:
                        h3.c cVar = h3.c.f8183n;
                        return AbstractC0551d.m(bVar.f2721f);
                    default:
                        String strA = bVar.f2721f.a("Content-Type");
                        if (strA == null) {
                            return null;
                        }
                        Pattern pattern = q.f8271c;
                        try {
                            return x.i(strA);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        this.f2718c = Long.parseLong(d4.B(Long.MAX_VALUE));
        this.f2719d = Long.parseLong(d4.B(Long.MAX_VALUE));
        this.f2720e = Integer.parseInt(d4.B(Long.MAX_VALUE)) > 0;
        int i6 = Integer.parseInt(d4.B(Long.MAX_VALUE));
        z zVar = new z(2, false);
        for (int i7 = 0; i7 < i6; i7++) {
            String strB = d4.B(Long.MAX_VALUE);
            Bitmap.Config config = S1.e.f3160a;
            int iD0 = o.D0(strB, ':', 0, false, 6);
            if (iD0 == -1) {
                throw new IllegalArgumentException("Unexpected header: ".concat(strB).toString());
            }
            String strSubstring = strB.substring(0, iD0);
            l.d("substring(...)", strSubstring);
            String string = o.b1(strSubstring).toString();
            String strSubstring2 = strB.substring(iD0 + 1);
            l.d("substring(...)", strSubstring2);
            zVar.c(string, strSubstring2);
        }
        this.f2721f = zVar.e();
    }

    public final void a(C c4) {
        c4.c(this.f2718c);
        c4.w(10);
        c4.c(this.f2719d);
        c4.w(10);
        c4.c(this.f2720e ? 1L : 0L);
        c4.w(10);
        m mVar = this.f2721f;
        c4.c(mVar.size());
        c4.w(10);
        int size = mVar.size();
        for (int i4 = 0; i4 < size; i4++) {
            c4.K(mVar.g(i4));
            c4.K(": ");
            c4.K(mVar.i(i4));
            c4.w(10);
        }
    }

    public b(w wVar) {
        g gVar = g.f10126e;
        final int i4 = 0;
        this.f2716a = p064q2.a.c(gVar, new D2.a(this) { // from class: O1.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f2715e;

            {
                this.f2715e = this;
            }

            @Override // D2.a
            public final Object a() {
                b bVar = this.f2715e;
                switch (i4) {
                    case 0:
                        h3.c cVar = h3.c.f8183n;
                        return AbstractC0551d.m(bVar.f2721f);
                    default:
                        String strA = bVar.f2721f.a("Content-Type");
                        if (strA == null) {
                            return null;
                        }
                        Pattern pattern = q.f8271c;
                        try {
                            return x.i(strA);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        final int i5 = 1;
        this.f2717b = p064q2.a.c(gVar, new D2.a(this) { // from class: O1.a

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ b f2715e;

            {
                this.f2715e = this;
            }

            @Override // D2.a
            public final Object a() {
                b bVar = this.f2715e;
                switch (i5) {
                    case 0:
                        h3.c cVar = h3.c.f8183n;
                        return AbstractC0551d.m(bVar.f2721f);
                    default:
                        String strA = bVar.f2721f.a("Content-Type");
                        if (strA == null) {
                            return null;
                        }
                        Pattern pattern = q.f8271c;
                        try {
                            return x.i(strA);
                        } catch (IllegalArgumentException unused) {
                            return null;
                        }
                }
            }
        });
        this.f2718c = wVar.f8359n;
        this.f2719d = wVar.f8360o;
        this.f2720e = wVar.f8353h != null;
        this.f2721f = wVar.f8354i;
    }
}
