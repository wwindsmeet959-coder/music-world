package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final Mesh leftMesh;
    public final Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    public static final class Mesh {
        private final SubMesh[] subMeshes;

        public Mesh(SubMesh... subMeshArr) {
            this.subMeshes = subMeshArr;
        }

        public SubMesh getSubMesh(int i4) {
            return this.subMeshes[i4];
        }

        public int getSubMeshCount() {
            return this.subMeshes.length;
        }
    }

    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public SubMesh(int i4, float[] fArr, float[] fArr2, int i5) {
            this.textureId = i4;
            Assertions.checkArgument(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.vertices = fArr;
            this.textureCoords = fArr2;
            this.mode = i5;
        }

        public int getVertexCount() {
            return this.vertices.length / 3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Projection(Mesh mesh, int i4) {
        this(mesh, mesh, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Projection createEquirectangular(int i4) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Projection(Mesh mesh, Mesh mesh2, int i4) {
        this.leftMesh = mesh;
        this.rightMesh = mesh2;
        this.stereoMode = i4;
        this.singleMesh = mesh == mesh2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static Projection createEquirectangular(float f4, int i4, int i5, float f5, float f6, int i6) {
        int i7;
        int i8;
        int i9;
        float[] fArr;
        int i10;
        int i11 = i4;
        int i12 = i5;
        Assertions.checkArgument(f4 > 0.0f);
        Assertions.checkArgument(i11 >= 1);
        Assertions.checkArgument(i12 >= 1);
        Assertions.checkArgument(f5 > 0.0f && f5 <= 180.0f);
        Assertions.checkArgument(f6 > 0.0f && f6 <= 360.0f);
        float radians = (float) Math.toRadians(f5);
        float radians2 = (float) Math.toRadians(f6);
        float f7 = radians / i11;
        float f8 = radians2 / i12;
        int i13 = i12 + 1;
        int i14 = ((i13 * 2) + 2) * i11;
        float[] fArr2 = new float[i14 * 3];
        float[] fArr3 = new float[i14 * 2];
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < i11) {
            float f9 = radians / 2.0f;
            float f10 = (i15 * f7) - f9;
            int i18 = i15 + 1;
            float f11 = (i18 * f7) - f9;
            int i19 = 0;
            while (i19 < i13) {
                float f12 = f10;
                int i20 = i18;
                int i21 = 2;
                int i22 = 0;
                while (i22 < i21) {
                    float f13 = i19 * f8;
                    float f14 = f8;
                    int i23 = i19;
                    double d4 = f4;
                    float f15 = f7;
                    double d5 = (f13 + 3.1415927f) - (radians2 / 2.0f);
                    int i24 = i22;
                    double d6 = i22 == 0 ? f12 : f11;
                    float[] fArr4 = fArr3;
                    float f16 = f11;
                    fArr2[i16] = -((float) (Math.cos(d6) * Math.sin(d5) * d4));
                    float f17 = radians;
                    float f18 = radians2;
                    fArr2[i16 + 1] = (float) (Math.sin(d6) * d4);
                    int i25 = i16 + 3;
                    fArr2[i16 + 2] = (float) (Math.cos(d6) * Math.cos(d5) * d4);
                    fArr4[i17] = f13 / f18;
                    int i26 = i17 + 2;
                    fArr4[i17 + 1] = ((i15 + i24) * f15) / f17;
                    if (i23 == 0 && i24 == 0) {
                        i7 = i5;
                        i8 = i23;
                        i9 = i24;
                    } else {
                        i7 = i5;
                        i8 = i23;
                        i9 = i24;
                        if (i8 != i7 || i9 != 1) {
                            fArr = fArr4;
                            i10 = 2;
                            i17 = i26;
                            i16 = i25;
                        }
                        i22 = i9 + 1;
                        i12 = i7;
                        i19 = i8;
                        fArr3 = fArr;
                        radians = f17;
                        i13 = i13;
                        f8 = f14;
                        radians2 = f18;
                        f11 = f16;
                        i21 = i10;
                        f7 = f15;
                    }
                    System.arraycopy(fArr2, i16, fArr2, i25, 3);
                    i16 += 6;
                    fArr = fArr4;
                    i10 = 2;
                    System.arraycopy(fArr, i17, fArr, i26, 2);
                    i17 += 4;
                    i22 = i9 + 1;
                    i12 = i7;
                    i19 = i8;
                    fArr3 = fArr;
                    radians = f17;
                    i13 = i13;
                    f8 = f14;
                    radians2 = f18;
                    f11 = f16;
                    i21 = i10;
                    f7 = f15;
                }
                float f19 = radians2;
                int i27 = i19;
                int i28 = i12;
                int i29 = i27 + 1;
                i18 = i20;
                f7 = f7;
                radians2 = f19;
                f11 = f11;
                f10 = f12;
                i12 = i28;
                i19 = i29;
            }
            i11 = i4;
            i15 = i18;
        }
        return new Projection(new Mesh(new SubMesh(0, fArr2, fArr3, 1)), i6);
    }
}
