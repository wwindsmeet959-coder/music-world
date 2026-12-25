package p039k1;

import androidx.datastore.preferences.protobuf.AbstractC0383b;
import androidx.datastore.preferences.protobuf.AbstractC0399s;
import androidx.datastore.preferences.protobuf.AbstractC0401u;
import androidx.datastore.preferences.protobuf.AbstractC0403w;
import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C0388g;
import androidx.datastore.preferences.protobuf.C0400t;
import androidx.datastore.preferences.protobuf.InterfaceC0402v;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.W;
import androidx.datastore.preferences.protobuf.X;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC0401u {
    private static final g DEFAULT_INSTANCE;
    private static volatile T PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private InterfaceC0402v strings_ = W.f6036g;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        AbstractC0401u.l(g.class, gVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void n(g gVar, Iterable iterable) {
        InterfaceC0402v interfaceC0402v = gVar.strings_;
        if (!((AbstractC0383b) interfaceC0402v).f6054d) {
            int size = interfaceC0402v.size();
            gVar.strings_ = interfaceC0402v.b(size == 0 ? 10 : size * 2);
        }
        List list = gVar.strings_;
        Charset charset = AbstractC0403w.f6139a;
        iterable.getClass();
        if (iterable instanceof B) {
            List listF = ((B) iterable).f();
            B b4 = (B) list;
            int size2 = list.size();
            for (Object obj : listF) {
                if (obj == null) {
                    String str = "Element at index " + (b4.size() - size2) + " is null.";
                    for (int size3 = b4.size() - 1; size3 >= size2; size3--) {
                        b4.remove(size3);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof C0388g) {
                    b4.c((C0388g) obj);
                } else {
                    b4.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof U) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
        }
        int size4 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size4) + " is null.";
                for (int size5 = list.size() - 1; size5 >= size4; size5--) {
                    list.remove(size5);
                }
                throw new NullPointerException(str2);
            }
            list.add(obj2);
        }
    }

    public static g o() {
        return DEFAULT_INSTANCE;
    }

    public static f q() {
        return (f) ((AbstractC0399s) DEFAULT_INSTANCE.e(5));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0401u
    public final Object e(int i4) {
        switch (AbstractC0649j.b(i4)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new X(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new g();
            case 4:
                return new f(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                T c0400t = PARSER;
                if (c0400t == null) {
                    synchronized (g.class) {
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

    public final InterfaceC0402v p() {
        return this.strings_;
    }
}
