package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f6199f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f6200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f6201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f6202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f6203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p088x1.d f6204e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public K(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f6200a = linkedHashMap;
        this.f6201b = new LinkedHashMap();
        this.f6202c = new LinkedHashMap();
        this.f6203d = new LinkedHashMap();
        this.f6204e = new J(0, this);
        linkedHashMap.putAll(map);
    }

    public static Bundle a(K k4) {
        E2.l.e("this$0", k4);
        Iterator it = p067r2.x.s(k4.f6201b).entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            LinkedHashMap linkedHashMap = k4.f6200a;
            int i4 = 0;
            if (!zHasNext) {
                Set<String> setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str : setKeySet) {
                    arrayList.add(str);
                    arrayList2.add(linkedHashMap.get(str));
                }
                p064q2.i[] iVarArr = {new p064q2.i("keys", arrayList), new p064q2.i("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                while (i4 < 2) {
                    p064q2.i iVar = iVarArr[i4];
                    String str2 = (String) iVar.f10128d;
                    Object obj = iVar.f10129e;
                    if (obj == null) {
                        bundle.putString(str2, null);
                    } else if (obj instanceof Boolean) {
                        bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Byte) {
                        bundle.putByte(str2, ((Number) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle.putChar(str2, ((Character) obj).charValue());
                    } else if (obj instanceof Double) {
                        bundle.putDouble(str2, ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        bundle.putFloat(str2, ((Number) obj).floatValue());
                    } else if (obj instanceof Integer) {
                        bundle.putInt(str2, ((Number) obj).intValue());
                    } else if (obj instanceof Long) {
                        bundle.putLong(str2, ((Number) obj).longValue());
                    } else if (obj instanceof Short) {
                        bundle.putShort(str2, ((Number) obj).shortValue());
                    } else if (obj instanceof Bundle) {
                        bundle.putBundle(str2, (Bundle) obj);
                    } else if (obj instanceof CharSequence) {
                        bundle.putCharSequence(str2, (CharSequence) obj);
                    } else if (obj instanceof Parcelable) {
                        bundle.putParcelable(str2, (Parcelable) obj);
                    } else if (obj instanceof boolean[]) {
                        bundle.putBooleanArray(str2, (boolean[]) obj);
                    } else if (obj instanceof byte[]) {
                        bundle.putByteArray(str2, (byte[]) obj);
                    } else if (obj instanceof char[]) {
                        bundle.putCharArray(str2, (char[]) obj);
                    } else if (obj instanceof double[]) {
                        bundle.putDoubleArray(str2, (double[]) obj);
                    } else if (obj instanceof float[]) {
                        bundle.putFloatArray(str2, (float[]) obj);
                    } else if (obj instanceof int[]) {
                        bundle.putIntArray(str2, (int[]) obj);
                    } else if (obj instanceof long[]) {
                        bundle.putLongArray(str2, (long[]) obj);
                    } else if (obj instanceof short[]) {
                        bundle.putShortArray(str2, (short[]) obj);
                    } else if (obj instanceof Object[]) {
                        Class<?> componentType = obj.getClass().getComponentType();
                        E2.l.b(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str2, (Parcelable[]) obj);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str2, (String[]) obj);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str2 + '\"');
                            }
                            bundle.putSerializable(str2, (Serializable) obj);
                        }
                    } else if (obj instanceof Serializable) {
                        bundle.putSerializable(str2, (Serializable) obj);
                    } else if (obj instanceof IBinder) {
                        bundle.putBinder(str2, (IBinder) obj);
                    } else if (obj instanceof Size) {
                        bundle.putSize(str2, (Size) obj);
                    } else {
                        if (!(obj instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str2 + '\"');
                        }
                        bundle.putSizeF(str2, (SizeF) obj);
                    }
                    i4++;
                }
                return bundle;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            Object objA = ((p088x1.d) entry.getValue()).a();
            E2.l.e("key", str3);
            if (objA != null) {
                Class[] clsArr = f6199f;
                while (true) {
                    if (i4 >= 29) {
                        throw new IllegalArgumentException("Can't put value with type " + objA.getClass() + " into saved state");
                    }
                    Class cls = clsArr[i4];
                    E2.l.b(cls);
                    if (cls.isInstance(objA)) {
                        break;
                    }
                    i4++;
                }
            }
            k4.f6202c.get(str3);
            linkedHashMap.put(str3, objA);
            T2.y yVar = (T2.y) k4.f6203d.get(str3);
            if (yVar != null) {
                T2.Q q4 = (T2.Q) yVar;
                if (objA == null) {
                    objA = U2.c.f3607b;
                }
                q4.i(null, objA);
            }
        }
    }

    public K() {
        this.f6200a = new LinkedHashMap();
        this.f6201b = new LinkedHashMap();
        this.f6202c = new LinkedHashMap();
        this.f6203d = new LinkedHashMap();
        this.f6204e = new J(0, this);
    }
}
