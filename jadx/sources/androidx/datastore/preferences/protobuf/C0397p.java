package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0397p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f6117c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0382a0 f6118a = new C0382a0(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6119b;

    static {
        new C0397p(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C0397p() {
    }

    public static void b(C0392k c0392k, z0 z0Var, int i4, Object obj) throws IOException {
        if (z0Var == z0.f6154g) {
            c0392k.X(i4, 3);
            ((AbstractC0381a) obj).b(c0392k);
            c0392k.X(i4, 4);
            return;
        }
        c0392k.X(i4, z0Var.f6158e);
        switch (z0Var.ordinal()) {
            case 0:
                c0392k.S(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c0392k.Q(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c0392k.b0(((Long) obj).longValue());
                break;
            case 3:
                c0392k.b0(((Long) obj).longValue());
                break;
            case 4:
                c0392k.U(((Integer) obj).intValue());
                break;
            case 5:
                c0392k.S(((Long) obj).longValue());
                break;
            case 6:
                c0392k.Q(((Integer) obj).intValue());
                break;
            case 7:
                c0392k.K(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C0388g)) {
                    c0392k.W((String) obj);
                } else {
                    c0392k.O((C0388g) obj);
                }
                break;
            case 9:
                ((AbstractC0381a) obj).b(c0392k);
                break;
            case 10:
                AbstractC0381a abstractC0381a = (AbstractC0381a) obj;
                c0392k.getClass();
                c0392k.Z(((AbstractC0401u) abstractC0381a).a(null));
                abstractC0381a.b(c0392k);
                break;
            case 11:
                if (!(obj instanceof C0388g)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c0392k.Z(length);
                    c0392k.L(bArr, 0, length);
                } else {
                    c0392k.O((C0388g) obj);
                }
                break;
            case 12:
                c0392k.Z(((Integer) obj).intValue());
                break;
            case 13:
                c0392k.U(((Integer) obj).intValue());
                break;
            case 14:
                c0392k.Q(((Integer) obj).intValue());
                break;
            case 15:
                c0392k.S(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                c0392k.Z((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                c0392k.b0((jLongValue >> 63) ^ (jLongValue << 1));
                break;
        }
    }

    public final void a() {
        C0382a0 c0382a0;
        if (this.f6119b) {
            return;
        }
        int i4 = 0;
        while (true) {
            c0382a0 = this.f6118a;
            if (i4 >= c0382a0.f6049e.size()) {
                break;
            }
            Map.Entry entryC = c0382a0.c(i4);
            if (entryC.getValue() instanceof AbstractC0401u) {
                AbstractC0401u abstractC0401u = (AbstractC0401u) entryC.getValue();
                abstractC0401u.getClass();
                V v4 = V.f6033c;
                v4.getClass();
                v4.a(abstractC0401u.getClass()).d(abstractC0401u);
                abstractC0401u.j();
            }
            i4++;
        }
        if (!c0382a0.f6051g) {
            if (c0382a0.f6049e.size() > 0) {
                c0382a0.c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = c0382a0.d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c0382a0.f6051g) {
            c0382a0.f6050f = c0382a0.f6050f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c0382a0.f6050f);
            c0382a0.f6053i = c0382a0.f6053i.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(c0382a0.f6053i);
            c0382a0.f6051g = true;
        }
        this.f6119b = true;
    }

    public final Object clone() {
        C0397p c0397p = new C0397p();
        C0382a0 c0382a0 = this.f6118a;
        if (c0382a0.f6049e.size() > 0) {
            Map.Entry entryC = c0382a0.c(0);
            if (entryC.getKey() != null) {
                throw new ClassCastException();
            }
            entryC.getValue();
            throw null;
        }
        Iterator it = c0382a0.d().iterator();
        if (!it.hasNext()) {
            return c0397p;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0397p) {
            return this.f6118a.equals(((C0397p) obj).f6118a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6118a.hashCode();
    }

    public C0397p(int i4) {
        a();
        a();
    }
}
