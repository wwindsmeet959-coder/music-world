package N1;

import E2.l;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import p053o.C0652m;

/* JADX INFO: loaded from: classes.dex */
public final class h implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2612f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [e3.c.b(kotlinx.serialization.KSerializer, java.lang.Object):java.lang.String] */
    public /* synthetic */ h(int i4, boolean z3) {
        this.f2610d = i4;
    }

    public static h g(Resources resources, int i4, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f4;
        float f5;
        int i5;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i4);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListA = W0.c.a(resources, xml, attributeSetAsAttributeSet, theme);
                return new h((Shader) null, colorStateListA, colorStateListA.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayE = W0.b.e(resources, theme, attributeSetAsAttributeSet, U0.a.f3538b);
        float f6 = !W0.b.b(xml, "startX") ? 0.0f : typedArrayE.getFloat(8, 0.0f);
        float f7 = !W0.b.b(xml, "startY") ? 0.0f : typedArrayE.getFloat(9, 0.0f);
        float f8 = !W0.b.b(xml, "endX") ? 0.0f : typedArrayE.getFloat(10, 0.0f);
        float f9 = !W0.b.b(xml, "endY") ? 0.0f : typedArrayE.getFloat(11, 0.0f);
        float f10 = !W0.b.b(xml, "centerX") ? 0.0f : typedArrayE.getFloat(3, 0.0f);
        float f11 = !W0.b.b(xml, "centerY") ? 0.0f : typedArrayE.getFloat(4, 0.0f);
        int i6 = !W0.b.b(xml, "type") ? 0 : typedArrayE.getInt(2, 0);
        int color = !W0.b.b(xml, "startColor") ? 0 : typedArrayE.getColor(0, 0);
        boolean zB = W0.b.b(xml, "centerColor");
        int color2 = !W0.b.b(xml, "centerColor") ? 0 : typedArrayE.getColor(7, 0);
        int color3 = !W0.b.b(xml, "endColor") ? 0 : typedArrayE.getColor(1, 0);
        int i7 = !W0.b.b(xml, "tileMode") ? 0 : typedArrayE.getInt(6, 0);
        float f12 = !W0.b.b(xml, "gradientRadius") ? 0.0f : typedArrayE.getFloat(5, 0.0f);
        typedArrayE.recycle();
        int depth = xml.getDepth() + 1;
        float f13 = f12;
        ArrayList arrayList = new ArrayList(20);
        float f14 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f4 = f8;
            if (next2 == 1) {
                f5 = f7;
                break;
            }
            int depth2 = xml.getDepth();
            f5 = f7;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayE2 = W0.b.e(resources, theme, attributeSetAsAttributeSet, U0.a.f3539c);
                boolean zHasValue = typedArrayE2.hasValue(0);
                boolean zHasValue2 = typedArrayE2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayE2.getColor(0, 0);
                float f15 = typedArrayE2.getFloat(1, 0.0f);
                typedArrayE2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f15));
            }
            f8 = f4;
            f7 = f5;
        }
        W0.d dVar = arrayList2.size() > 0 ? new W0.d(arrayList2, arrayList) : null;
        if (dVar == null) {
            dVar = zB ? new W0.d(color, color2, color3) : new W0.d(color, color3);
        }
        if (i6 == 1) {
            float f16 = f10;
            float f17 = f11;
            i5 = 0;
            if (f13 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            if (i7 != 1) {
                tileMode = i7 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f16, f17, f13, dVar.f5159b, dVar.f5158a, tileMode);
        } else if (i6 != 2) {
            if (i7 != 1) {
                tileMode2 = i7 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            Shader.TileMode tileMode3 = tileMode2;
            i5 = 0;
            radialGradient = new LinearGradient(f6, f5, f4, f14, dVar.f5159b, dVar.f5158a, tileMode3);
        } else {
            i5 = 0;
            radialGradient = new SweepGradient(f10, f11, dVar.f5159b, dVar.f5158a);
        }
        return new h(radialGradient, (ColorStateList) null, i5);
    }

    @Override // N1.j
    public synchronized c a(b bVar) {
        try {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.f2612f).get(bVar);
            c cVar = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                g gVar = (g) arrayList.get(i4);
                Bitmap bitmap = (Bitmap) gVar.f2607b.get();
                c cVar2 = bitmap != null ? new c(bitmap, gVar.f2608c) : null;
                if (cVar2 != null) {
                    cVar = cVar2;
                    break;
                }
            }
            int i5 = this.f2611e;
            this.f2611e = i5 + 1;
            if (i5 >= 10) {
                e();
            }
            return cVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // N1.j
    public synchronized void b(int i4) {
        if (i4 >= 10 && i4 != 20) {
            e();
        }
    }

    public void c(long j4) {
        if (f(j4)) {
            return;
        }
        int i4 = this.f2611e;
        long[] jArr = (long[]) this.f2612f;
        if (i4 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i4 + 1, jArr.length * 2));
            l.d("copyOf(this, newSize)", jArrCopyOf);
            this.f2612f = jArrCopyOf;
        }
        ((long[]) this.f2612f)[i4] = j4;
        if (i4 >= this.f2611e) {
            this.f2611e = i4 + 1;
        }
    }

    @Override // N1.j
    public synchronized void d(b bVar, Bitmap bitmap, Map map, int i4) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2612f;
            Object arrayList = linkedHashMap.get(bVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(bVar, arrayList);
            }
            ArrayList arrayList2 = (ArrayList) arrayList;
            int iIdentityHashCode = System.identityHashCode(bitmap);
            g gVar = new g(iIdentityHashCode, new WeakReference(bitmap), map, i4);
            int size = arrayList2.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    arrayList2.add(gVar);
                    break;
                }
                g gVar2 = (g) arrayList2.get(i5);
                if (i4 >= gVar2.f2609d) {
                    if (gVar2.f2606a != iIdentityHashCode || gVar2.f2607b.get() != bitmap) {
                        arrayList2.add(i5, gVar);
                        break;
                    } else {
                        arrayList2.set(i5, gVar);
                        break;
                    }
                }
                i5++;
            }
            int i6 = this.f2611e;
            this.f2611e = i6 + 1;
            if (i6 >= 10) {
                e();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void e() {
        WeakReference weakReference;
        this.f2611e = 0;
        Iterator it = ((LinkedHashMap) this.f2612f).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                g gVar = (g) p067r2.l.I(arrayList);
                if (((gVar == null || (weakReference = gVar.f2607b) == null) ? null : (Bitmap) weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i4 = 0;
                for (int i5 = 0; i5 < size; i5++) {
                    int i6 = i5 - i4;
                    if (((g) arrayList.get(i6)).f2607b.get() == null) {
                        arrayList.remove(i6);
                        i4++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    public boolean f(long j4) {
        int i4 = this.f2611e;
        for (int i5 = 0; i5 < i4; i5++) {
            if (((long[]) this.f2612f)[i5] == j4) {
                return true;
            }
        }
        return false;
    }

    public void h(int i4, int i5) {
        int i6 = i5 + i4;
        char[] cArr = (char[]) this.f2612f;
        if (cArr.length <= i6) {
            int i7 = i4 * 2;
            if (i6 < i7) {
                i6 = i7;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i6);
            l.d("copyOf(...)", cArrCopyOf);
            this.f2612f = cArrCopyOf;
        }
    }

    public boolean i() {
        return this.f2611e < ((ArrayList) this.f2612f).size();
    }

    public void j() {
        f3.b bVar = f3.b.f7905c;
        char[] cArr = (char[]) this.f2612f;
        bVar.getClass();
        l.e("array", cArr);
        synchronized (bVar) {
            int i4 = bVar.f6099a;
            if (cArr.length + i4 < f3.a.f7904a) {
                bVar.f6099a = i4 + cArr.length;
                ((p067r2.j) bVar.f6100b).addLast(cArr);
            }
        }
    }

    public void k(int i4) {
        int i5 = this.f2611e;
        if (i4 < i5) {
            int i6 = i5 - 1;
            while (i4 < i6) {
                long[] jArr = (long[]) this.f2612f;
                int i7 = i4 + 1;
                jArr[i4] = jArr[i7];
                i4 = i7;
            }
            this.f2611e--;
        }
    }

    public void l(String str) {
        l.e("text", str);
        int length = str.length();
        if (length == 0) {
            return;
        }
        h(this.f2611e, length);
        str.getChars(0, str.length(), (char[]) this.f2612f, this.f2611e);
        this.f2611e += length;
    }

    public String toString() {
        String str;
        switch (this.f2610d) {
            case 4:
                return new String((char[]) this.f2612f, 0, this.f2611e);
            case 5:
            default:
                return super.toString();
            case 6:
                StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
                int i4 = this.f2611e;
                if (i4 != 1) {
                    str = i4 != 2 ? "null" : "Finished";
                } else {
                    str = "BoundReached";
                }
                sb.append(str);
                sb.append(", endState=");
                sb.append((C0652m) this.f2612f);
                sb.append(')');
                return sb.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ h(Object obj, int i4, int i5) {
        this.f2610d = i5;
        this.f2612f = obj;
        this.f2611e = i4;
    }

    public h(int i4) {
        this.f2610d = i4;
        switch (i4) {
            case 3:
                this.f2611e = 1;
                this.f2612f = Collections.singletonList(null);
                break;
            default:
                this.f2612f = new LinkedHashMap();
                break;
        }
    }

    public h(Shader shader, ColorStateList colorStateList, int i4) {
        this.f2610d = 2;
        this.f2612f = shader;
        this.f2611e = i4;
    }

    public h(int i4, ArrayList arrayList) {
        this.f2610d = i4;
        switch (i4) {
            case 5:
                this.f2612f = arrayList;
                break;
            default:
                this.f2611e = 0;
                this.f2612f = arrayList;
                break;
        }
    }
}
