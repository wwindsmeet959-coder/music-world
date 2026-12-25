package X0;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f extends android.support.v4.media.session.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class f5241i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Constructor f5242j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f5243k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f5244l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f5245m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Method f5246n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Method f5247o;

    public f() throws NoSuchMethodException {
        Method methodH0;
        Constructor<?> constructor;
        Method methodG0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodG0 = g0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodH0 = h0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e4) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e4.getClass().getName()), e4);
            methodH0 = null;
            constructor = null;
            methodG0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f5241i = cls;
        this.f5242j = constructor;
        this.f5243k = methodG0;
        this.f5244l = method;
        this.f5245m = method2;
        this.f5246n = method3;
        this.f5247o = methodH0;
    }

    public static Method g0(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:86:0x0083 */
    @Override // android.support.v4.media.session.b
    public final Typeface E(Context context, p002a1.d[] dVarArr) {
        Object objNewInstance;
        boolean zBooleanValue;
        Typeface typefaceF0;
        boolean zBooleanValue2;
        if (dVarArr.length < 1) {
            return null;
        }
        Method method = this.f5243k;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            p002a1.d dVarK = K(dVarArr);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(dVarK.f5609a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(dVarK.f5611c).setItalic(dVarK.f5612d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (p002a1.d dVar : dVarArr) {
            if (dVar.f5613e == 0) {
                Uri uri = dVar.f5609a;
                if (!map.containsKey(uri)) {
                    map.put(uri, p046m0.d.c0(context, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        try {
            objNewInstance = this.f5242j.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused2) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        int length = dVarArr.length;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < length) {
            p002a1.d dVar2 = dVarArr[i4];
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(dVar2.f5609a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue2 = ((Boolean) this.f5244l.invoke(objNewInstance, byteBuffer, Integer.valueOf(dVar2.f5610b), null, Integer.valueOf(dVar2.f5611c), Integer.valueOf(dVar2.f5612d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused3) {
                    zBooleanValue2 = false;
                }
                if (!zBooleanValue2) {
                    e0(objNewInstance);
                    return null;
                }
                z3 = true;
            }
            i4++;
            z3 = z3;
        }
        if (!z3) {
            e0(objNewInstance);
            return null;
        }
        try {
            zBooleanValue = ((Boolean) this.f5245m.invoke(objNewInstance, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused4) {
            zBooleanValue = false;
        }
        if (zBooleanValue && (typefaceF0 = f0(objNewInstance)) != null) {
            return Typeface.create(typefaceF0, 0);
        }
        return null;
    }

    public final void e0(Object obj) {
        try {
            this.f5246n.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public Typeface f0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f5241i, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f5247o.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method h0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
