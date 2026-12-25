package p039k1;

import C.C0031o;
import androidx.datastore.preferences.protobuf.AbstractC0399s;
import androidx.datastore.preferences.protobuf.AbstractC0401u;
import androidx.datastore.preferences.protobuf.C0390i;
import androidx.datastore.preferences.protobuf.C0394m;
import androidx.datastore.preferences.protobuf.C0400t;
import androidx.datastore.preferences.protobuf.C0405y;
import androidx.datastore.preferences.protobuf.J;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.X;
import androidx.datastore.preferences.protobuf.Y;
import androidx.datastore.preferences.protobuf.h0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC0401u {
    private static final e DEFAULT_INSTANCE;
    private static volatile T PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private J preferences_ = J.f6007e;

    static {
        e eVar = new e();
        DEFAULT_INSTANCE = eVar;
        AbstractC0401u.l(e.class, eVar);
    }

    public static J n(e eVar) {
        J j4 = eVar.preferences_;
        if (!j4.f6008d) {
            eVar.preferences_ = j4.b();
        }
        return eVar.preferences_;
    }

    public static c p() {
        return (c) ((AbstractC0399s) DEFAULT_INSTANCE.e(5));
    }

    public static e q(InputStream inputStream) {
        e eVar = DEFAULT_INSTANCE;
        C0390i c0390i = new C0390i(inputStream);
        C0394m c0394mA = C0394m.a();
        AbstractC0401u abstractC0401uK = eVar.k();
        try {
            V v4 = V.f6033c;
            v4.getClass();
            Y yA = v4.a(abstractC0401uK.getClass());
            C0031o c0031o = (C0031o) c0390i.f6100b;
            if (c0031o == null) {
                c0031o = new C0031o(c0390i);
            }
            yA.g(abstractC0401uK, c0031o, c0394mA);
            yA.d(abstractC0401uK);
            if (AbstractC0401u.h(abstractC0401uK, true)) {
                return (e) abstractC0401uK;
            }
            throw new C0405y(new h0().getMessage());
        } catch (h0 e4) {
            throw new C0405y(e4.getMessage());
        } catch (C0405y e5) {
            if (e5.f6141d) {
                throw new C0405y(e5.getMessage(), e5);
            }
            throw e5;
        } catch (IOException e6) {
            if (e6.getCause() instanceof C0405y) {
                throw ((C0405y) e6.getCause());
            }
            throw new C0405y(e6.getMessage(), e6);
        } catch (RuntimeException e7) {
            if (e7.getCause() instanceof C0405y) {
                throw ((C0405y) e7.getCause());
            }
            throw e7;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0401u
    public final Object e(int i4) {
        switch (AbstractC0649j.b(i4)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new X(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", d.f8658a});
            case 3:
                return new e();
            case 4:
                return new c(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                T c0400t = PARSER;
                if (c0400t == null) {
                    synchronized (e.class) {
                        try {
                            c0400t = PARSER;
                            if (c0400t == null) {
                                c0400t = new C0400t();
                                PARSER = c0400t;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return c0400t;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final Map o() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
