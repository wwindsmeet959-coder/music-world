package E1;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p041l.C0630e;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0630e f839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0630e f840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0630e f841c;

    public c(C0630e c0630e, C0630e c0630e2, C0630e c0630e3) {
        this.f839a = c0630e;
        this.f840b = c0630e2;
        this.f841c = c0630e3;
    }

    public abstract d a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C0630e c0630e = this.f841c;
        Class cls2 = (Class) c0630e.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c0630e.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        C0630e c0630e = this.f839a;
        Method method = (Method) c0630e.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, c.class.getClassLoader()).getDeclaredMethod("read", c.class);
        c0630e.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C0630e c0630e = this.f840b;
        Method method = (Method) c0630e.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, c.class);
        c0630e.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i4);

    public final int f(int i4, int i5) {
        return !e(i5) ? i4 : ((d) this).f843e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i4) {
        if (!e(i4)) {
            return parcelable;
        }
        return ((d) this).f843e.readParcelable(d.class.getClassLoader());
    }

    public final e h() {
        String string = ((d) this).f843e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (e) c(string).invoke(null, a());
        } catch (ClassNotFoundException e4) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e4);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e5);
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e6);
        } catch (InvocationTargetException e7) {
            if (e7.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e7.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e7);
        }
    }

    public abstract void i(int i4);

    public final void j(int i4, int i5) {
        i(i5);
        ((d) this).f843e.writeInt(i4);
    }

    public final void k(Parcelable parcelable, int i4) {
        i(i4);
        ((d) this).f843e.writeParcelable(parcelable, 0);
    }

    public final void l(e eVar) {
        if (eVar == null) {
            ((d) this).f843e.writeString(null);
            return;
        }
        try {
            ((d) this).f843e.writeString(b(eVar.getClass()).getName());
            d dVarA = a();
            try {
                d(eVar.getClass()).invoke(null, eVar, dVarA);
                int i4 = dVarA.f847i;
                if (i4 >= 0) {
                    int i5 = dVarA.f842d.get(i4);
                    Parcel parcel = dVarA.f843e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i5);
                    parcel.writeInt(iDataPosition - i5);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e4) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e4);
            } catch (IllegalAccessException e5) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e5);
            } catch (NoSuchMethodException e6) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e6);
            } catch (InvocationTargetException e7) {
                if (!(e7.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e7);
                }
                throw ((RuntimeException) e7.getCause());
            }
        } catch (ClassNotFoundException e8) {
            throw new RuntimeException(eVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e8);
        }
    }
}
