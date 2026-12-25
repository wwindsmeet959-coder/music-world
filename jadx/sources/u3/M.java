package u3;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class M extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f11467e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f11468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f11469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f11470d;

    static {
        String str = z.f11529e;
        f11467e = p078u1.c.h("/", false);
    }

    public M(z zVar, o oVar, LinkedHashMap linkedHashMap) {
        this.f11468b = zVar;
        this.f11469c = oVar;
        this.f11470d = linkedHashMap;
    }

    @Override // u3.o
    public final void b(z zVar) throws IOException {
        throw new IOException("zip file systems are read-only");
    }

    @Override // u3.o
    public final void c(z zVar) throws IOException {
        E2.l.e("path", zVar);
        throw new IOException("zip file systems are read-only");
    }

    @Override // u3.o
    public final List f(z zVar) throws IOException {
        E2.l.e("dir", zVar);
        z zVar2 = f11467e;
        zVar2.getClass();
        v3.g gVar = (v3.g) this.f11470d.get(v3.c.b(zVar2, zVar, true));
        if (gVar != null) {
            return p067r2.l.Y(gVar.f12159q);
        }
        throw new IOException("not a directory: " + zVar);
    }

    @Override // u3.o
    public final n h(z zVar) throws Throwable {
        Long lValueOf;
        Long lValueOf2;
        Long l4;
        Long lValueOf3;
        Throwable th;
        Throwable th2;
        v3.g gVarF;
        E2.l.e("path", zVar);
        z zVar2 = f11467e;
        zVar2.getClass();
        v3.g gVar = (v3.g) this.f11470d.get(v3.c.b(zVar2, zVar, true));
        if (gVar == null) {
            return null;
        }
        long j4 = gVar.f12150h;
        if (j4 != -1) {
            u uVarI = this.f11469c.i(this.f11468b);
            try {
                D d4 = p013d1.r.d(uVarI.f(j4));
                try {
                    gVarF = v3.b.f(d4, gVar);
                    E2.l.b(gVarF);
                    try {
                        d4.close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        d4.close();
                    } catch (Throwable th5) {
                        p064q2.a.a(th4, th5);
                    }
                    th2 = th4;
                    gVarF = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    uVarI.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
                th = th;
                gVar = gVarF;
            } catch (Throwable th7) {
                th = th7;
                if (uVarI != null) {
                    try {
                        uVarI.close();
                    } catch (Throwable th8) {
                        p064q2.a.a(th, th8);
                    }
                }
                gVar = null;
            }
            if (th != null) {
                throw th;
            }
        }
        boolean z3 = gVar.f12144b;
        boolean z4 = !z3;
        Long lValueOf4 = z3 ? null : Long.valueOf(gVar.f12148f);
        Long l5 = gVar.f12155m;
        if (l5 != null) {
            lValueOf = Long.valueOf((l5.longValue() / ((long) 10000)) - 11644473600000L);
        } else {
            Integer num = gVar.f12158p;
            lValueOf = num != null ? Long.valueOf(((long) num.intValue()) * 1000) : null;
        }
        Long l6 = gVar.f12153k;
        if (l6 != null) {
            lValueOf2 = Long.valueOf((l6.longValue() / ((long) 10000)) - 11644473600000L);
        } else {
            Integer num2 = gVar.f12156n;
            if (num2 != null) {
                lValueOf2 = Long.valueOf(((long) num2.intValue()) * 1000);
            } else {
                int i4 = gVar.f12152j;
                if (i4 == -1 || i4 == -1) {
                    lValueOf2 = null;
                } else {
                    int i5 = gVar.f12151i;
                    int i6 = (i5 >> 5) & 15;
                    GregorianCalendar gregorianCalendar = new GregorianCalendar();
                    gregorianCalendar.set(14, 0);
                    gregorianCalendar.set(((i5 >> 9) & 127) + 1980, i6 - 1, i5 & 31, (i4 >> 11) & 31, (i4 >> 5) & 63, (i4 & 31) << 1);
                    lValueOf2 = Long.valueOf(gregorianCalendar.getTime().getTime());
                }
            }
        }
        Long l7 = gVar.f12154l;
        if (l7 == null) {
            Integer num3 = gVar.f12157o;
            if (num3 != null) {
                lValueOf3 = Long.valueOf(((long) num3.intValue()) * 1000);
            } else {
                l4 = null;
            }
            return new n(z4, z3, null, lValueOf4, lValueOf, lValueOf2, l4);
        }
        lValueOf3 = Long.valueOf((l7.longValue() / ((long) 10000)) - 11644473600000L);
        l4 = lValueOf3;
        return new n(z4, z3, null, lValueOf4, lValueOf, lValueOf2, l4);
    }

    @Override // u3.o
    public final u i(z zVar) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // u3.o
    public final H j(z zVar) throws IOException {
        E2.l.e("file", zVar);
        throw new IOException("zip file systems are read-only");
    }

    @Override // u3.o
    public final J k(z zVar) throws Throwable {
        Throwable th;
        D d4;
        E2.l.e("file", zVar);
        z zVar2 = f11467e;
        zVar2.getClass();
        v3.g gVar = (v3.g) this.f11470d.get(v3.c.b(zVar2, zVar, true));
        if (gVar == null) {
            throw new FileNotFoundException("no such file: " + zVar);
        }
        u uVarI = this.f11469c.i(this.f11468b);
        try {
            d4 = p013d1.r.d(uVarI.f(gVar.f12150h));
            try {
                uVarI.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (uVarI != null) {
                try {
                    uVarI.close();
                } catch (Throwable th4) {
                    p064q2.a.a(th3, th4);
                }
            }
            th = th3;
            d4 = null;
        }
        if (th != null) {
            throw th;
        }
        E2.l.e("<this>", d4);
        v3.b.f(d4, null);
        int i4 = gVar.f12149g;
        long j4 = gVar.f12148f;
        if (i4 == 0) {
            return new v3.e(d4, j4, true);
        }
        return new v3.e(new t(p013d1.r.d(new v3.e(d4, gVar.f12147e, true)), new Inflater(true)), j4, false);
    }
}
