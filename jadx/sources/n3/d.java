package n3;

import E2.l;
import N2.v;
import h3.o;
import h3.s;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import l3.j;
import l3.m;
import u3.C0834h;
import u3.D;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f9145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9146h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f9147i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ m f9148j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m mVar, o oVar) {
        super(mVar);
        l.e("url", oVar);
        this.f9148j = mVar;
        this.f9145g = oVar;
        this.f9146h = -1L;
        this.f9147i = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f9140e) {
            return;
        }
        if (this.f9147i && !i3.b.h(this, TimeUnit.MILLISECONDS)) {
            ((j) this.f9148j.f8921c).k();
            b();
        }
        this.f9140e = true;
    }

    @Override // n3.b, u3.J
    public final long m(C0834h c0834h, long j4) throws IOException {
        C0834h c0834h2;
        long j5;
        l.e("sink", c0834h);
        if (j4 < 0) {
            throw new IllegalArgumentException(p046m0.a.e("byteCount < 0: ", j4).toString());
        }
        if (this.f9140e) {
            throw new IllegalStateException("closed");
        }
        if (!this.f9147i) {
            return -1L;
        }
        long j6 = this.f9146h;
        m mVar = this.f9148j;
        if (j6 == 0 || j6 == -1) {
            if (j6 != -1) {
                ((D) mVar.f8922d).B(Long.MAX_VALUE);
            }
            try {
                D d4 = (D) mVar.f8922d;
                d4.C(1L);
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    boolean zL = d4.l(i5);
                    c0834h2 = d4.f11448e;
                    if (!zL) {
                        break;
                    }
                    byte bI = c0834h2.i(i4);
                    if ((bI >= 48 && bI <= 57) || ((bI >= 97 && bI <= 102) || (bI >= 65 && bI <= 70))) {
                        i4 = i5;
                    }
                    if (i4 != 0) {
                        break;
                    }
                    p3.d.q(16);
                    String string = Integer.toString(bI, 16);
                    l.d("toString(...)", string);
                    throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
                }
                this.f9146h = c0834h2.B();
                String string2 = N2.o.b1(((D) mVar.f8922d).B(Long.MAX_VALUE)).toString();
                if (this.f9146h < 0 || (string2.length() > 0 && !v.s0(string2, false, ";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f9146h + string2 + '\"');
                }
                if (this.f9146h == 0) {
                    this.f9147i = false;
                    mVar.f8925g = ((a) mVar.f8924f).b();
                    s sVar = (s) mVar.f8920b;
                    l.b(sVar);
                    h3.m mVar2 = (h3.m) mVar.f8925g;
                    l.b(mVar2);
                    m3.e.b(sVar.f8308m, this.f9145g, mVar2);
                    b();
                }
                if (!this.f9147i) {
                    return -1L;
                }
                j5 = -1;
            } catch (NumberFormatException e4) {
                throw new ProtocolException(e4.getMessage());
            }
        } else {
            j5 = -1;
        }
        long jM = super.m(c0834h, Math.min(j4, this.f9146h));
        if (jM != j5) {
            this.f9146h -= jM;
            return jM;
        }
        ((j) mVar.f8921c).k();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        b();
        throw protocolException;
    }
}
