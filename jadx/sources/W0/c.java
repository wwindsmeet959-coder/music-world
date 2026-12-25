package W0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.ar.music.app.R;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f5157a = new ThreadLocal();

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:175:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:176:0x0020 */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r34v0, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    public static ColorStateList a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth;
        int color;
        int i4;
        int[] iArr;
        boolean z3;
        int iC;
        float f4;
        float f5;
        TypedValue typedValue;
        int next;
        resources = resources;
        attributeSet = attributeSet;
        theme = theme;
        String name = xmlResourceParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlResourceParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        ?? r4 = 1;
        int depth2 = xmlResourceParser.getDepth() + 1;
        Object[] objArr = new int[20][];
        int[] iArr2 = new int[20];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int next2 = xmlResourceParser.next();
            if (next2 == r4 || ((depth = xmlResourceParser.getDepth()) < depth2 && next2 == 3)) {
                break;
            }
            if (next2 == 2 && depth <= depth2 && xmlResourceParser.getName().equals("item")) {
                int[] iArr3 = U0.a.f3537a;
                ?? ObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr3) : theme.obtainStyledAttributes(attributeSet, iArr3, i5, i5);
                int resourceId = ObtainAttributes.getResourceId(i5, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = f5157a;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    resources.getValue(resourceId, typedValue, r4);
                    int i7 = typedValue.type;
                    if (i7 < 28 || i7 > 31) {
                        try {
                            XmlResourceParser xml = resources.getXml(resourceId);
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
                            color = a(resources, xml, attributeSetAsAttributeSet, theme).getDefaultColor();
                        } catch (Exception unused) {
                            color = ObtainAttributes.getColor(i5, -65281);
                        }
                    } else {
                        color = ObtainAttributes.getColor(i5, -65281);
                    }
                } else {
                    color = ObtainAttributes.getColor(i5, -65281);
                }
                float f6 = ObtainAttributes.hasValue(r4) ? ObtainAttributes.getFloat(r4, 1.0f) : ObtainAttributes.hasValue(3) ? ObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                float f7 = (Build.VERSION.SDK_INT < 31 || !ObtainAttributes.hasValue(2)) ? ObtainAttributes.getFloat(4, -1.0f) : ObtainAttributes.getFloat(2, -1.0f);
                ObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr4 = new int[attributeCount];
                int i8 = i5;
                for (int i9 = i8; i9 < attributeCount; i9++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i9);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                        int i10 = i8 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i9, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr4[i8] = attributeNameResource;
                        i8 = i10;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr4, i8);
                float f8 = 0.0f;
                float f9 = 100.0f;
                boolean z4 = f7 >= 0.0f && f7 <= 100.0f;
                if (f6 != 1.0f || z4) {
                    int iAlpha = (int) ((Color.alpha(color) * f6) + 0.5f);
                    if (iAlpha < 0) {
                        i4 = 0;
                    } else {
                        i4 = 255;
                        if (iAlpha <= 255) {
                            i4 = iAlpha;
                        }
                    }
                    if (z4) {
                        a aVarA = a.a(color);
                        f fVar = f.f5161k;
                        float f10 = aVarA.f5148b;
                        if (f10 >= 1.0d && Math.round(f7) > 0.0d && Math.round(f7) < 100.0d) {
                            float f11 = aVarA.f5147a;
                            float fMin = f11 < 0.0f ? 0.0f : Math.min(360.0f, f11);
                            float f12 = 0.0f;
                            float f13 = f10;
                            a aVar = null;
                            boolean z5 = true;
                            while (true) {
                                if (Math.abs(f12 - f10) < 0.4f) {
                                    iArr = iArrTrimStateSet;
                                    depth2 = depth2;
                                    z3 = true;
                                    if (aVar != null) {
                                        iC = aVar.c(fVar);
                                        break;
                                    }
                                    iC = b.c(f7);
                                    break;
                                }
                                float f14 = 1000.0f;
                                float f15 = f8;
                                float f16 = f9;
                                float f17 = 1000.0f;
                                a aVar2 = null;
                                while (true) {
                                    if (Math.abs(f15 - f16) <= 0.01f) {
                                        depth2 = depth2;
                                        fMin = fMin;
                                        f9 = f9;
                                        z3 = true;
                                        float f18 = f8;
                                        iArr = iArrTrimStateSet;
                                        f4 = f18;
                                        break;
                                    }
                                    float f19 = ((f16 - f15) / 2.0f) + f15;
                                    int iC2 = a.b(f19, f13, fMin).c(f.f5161k);
                                    float fD = b.d(Color.red(iC2));
                                    float fD2 = b.d(Color.green(iC2));
                                    float fD3 = b.d(Color.blue(iC2));
                                    z3 = true;
                                    float[] fArr = b.f5156d[1];
                                    f9 = 100.0f;
                                    float f20 = ((fD3 * fArr[2]) + ((fD2 * fArr[1]) + (fD * fArr[0]))) / 100.0f;
                                    float fCbrt = f20 <= 0.008856452f ? f20 * 903.2963f : (((float) Math.cbrt(f20)) * 116.0f) - 16.0f;
                                    float fAbs = Math.abs(f7 - fCbrt);
                                    if (fAbs < 0.2f) {
                                        a aVarA2 = a.a(iC2);
                                        a aVarB = a.b(aVarA2.f5149c, aVarA2.f5148b, fMin);
                                        f5 = f19;
                                        float f21 = aVarA2.f5150d - aVarB.f5150d;
                                        fMin = fMin;
                                        float f22 = aVarA2.f5151e - aVarB.f5151e;
                                        float f23 = aVarA2.f5152f - aVarB.f5152f;
                                        double dSqrt = Math.sqrt((f23 * f23) + (f22 * f22) + (f21 * f21));
                                        iArr = iArrTrimStateSet;
                                        float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                                        if (fPow <= 1.0f) {
                                            f17 = fPow;
                                            aVar2 = aVarA2;
                                            f14 = fAbs;
                                        }
                                    } else {
                                        f5 = f19;
                                        fMin = fMin;
                                        iArr = iArrTrimStateSet;
                                    }
                                    f4 = 0.0f;
                                    if (f14 == 0.0f && f17 == 0.0f) {
                                        break;
                                    }
                                    if (fCbrt < f7) {
                                        f15 = f5;
                                    } else {
                                        f16 = f5;
                                    }
                                    f9 = 100.0f;
                                    depth2 = depth2;
                                    fMin = fMin;
                                    int[] iArr5 = iArr;
                                    f8 = 0.0f;
                                    iArrTrimStateSet = iArr5;
                                }
                                a aVar3 = aVar2;
                                if (!z5) {
                                    if (aVar3 == null) {
                                        f10 = f13;
                                    } else {
                                        aVar = aVar3;
                                        f12 = f13;
                                    }
                                    f13 = ((f10 - f12) / 2.0f) + f12;
                                } else {
                                    if (aVar3 != null) {
                                        iC = aVar3.c(fVar);
                                        break;
                                    }
                                    f13 = ((f10 - f12) / 2.0f) + f12;
                                    z5 = false;
                                }
                                int[] iArr6 = iArr;
                                f8 = f4;
                                iArrTrimStateSet = iArr6;
                            }
                        } else {
                            iArr = iArrTrimStateSet;
                            depth2 = depth2;
                            z3 = true;
                            iC = b.c(f7);
                        }
                        color = iC;
                    } else {
                        iArr = iArrTrimStateSet;
                        depth2 = depth2;
                        z3 = true;
                    }
                    color = (16777215 & color) | (i4 << 24);
                } else {
                    iArr = iArrTrimStateSet;
                    depth2 = depth2;
                    z3 = true;
                }
                int i11 = i6 + 1;
                if (i11 > iArr2.length) {
                    int[] iArr7 = new int[i6 <= 4 ? 8 : i6 * 2];
                    System.arraycopy(iArr2, 0, iArr7, 0, i6);
                    iArr2 = iArr7;
                }
                iArr2[i6] = color;
                if (i11 > objArr.length) {
                    Object[] objArr2 = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6 > 4 ? i6 * 2 : 8);
                    System.arraycopy(objArr, 0, objArr2, 0, i6);
                    objArr = objArr2;
                }
                objArr[i6] = iArr;
                objArr = (int[][]) objArr;
                i6 = i11;
                r4 = z3;
                depth2 = depth2;
                i5 = 0;
            } else {
                int i12 = depth2;
                r4 = r4 == true ? 1 : 0;
                depth2 = i12;
                i5 = 0;
            }
        }
        int[] iArr8 = new int[i6];
        int[][] iArr9 = new int[i6][];
        System.arraycopy(iArr2, 0, iArr8, 0, i6);
        System.arraycopy(objArr, 0, iArr9, 0, i6);
        return new ColorStateList(iArr9, iArr8);
    }
}
