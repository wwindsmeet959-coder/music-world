.class public final synthetic LG1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    iput p1, p0, LG1/j;->d:I

    iput-object p2, p0, LG1/j;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 18

    move-object/from16 v1, p0

    const/4 v0, 0x0

    const/4 v2, 0x1

    iget-object v3, v1, LG1/j;->e:Ljava/lang/Object;

    iget v4, v1, LG1/j;->d:I

    packed-switch v4, :pswitch_data_0

    sget-object v2, Lb3/h;->m:Lb3/h;

    new-array v0, v0, [Lkotlinx/serialization/descriptors/SerialDescriptor;

    new-instance v4, LI1/b;

    check-cast v3, Ld3/L;

    const/16 v5, 0xa

    invoke-direct {v4, v5, v3}, LI1/b;-><init>(ILjava/lang/Object;)V

    const-string v3, "kotlin.Unit"

    invoke-static {v3, v2, v0, v4}, Lm0/d;->v(Ljava/lang/String;Lp3/d;[Lkotlinx/serialization/descriptors/SerialDescriptor;LD2/c;)Lb3/f;

    move-result-object v0

    return-object v0

    :pswitch_0
    check-cast v3, Lb3/f;

    iget-object v0, v3, Lb3/f;->j:[Lkotlinx/serialization/descriptors/SerialDescriptor;

    invoke-static {v3, v0}, Ld3/M;->d(Lkotlinx/serialization/descriptors/SerialDescriptor;[Lkotlinx/serialization/descriptors/SerialDescriptor;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_1
    check-cast v3, LJ/f0;

    invoke-virtual {v3}, LJ/f0;->f()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_2
    new-instance v4, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v4}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    new-instance v5, LH1/b;

    check-cast v3, LH1/e;

    iget-object v6, v3, LH1/e;->a:LH1/n;

    invoke-virtual {v6}, LH1/n;->i()Lu3/j;

    move-result-object v7

    invoke-direct {v5, v7}, Lu3/q;-><init>(Lu3/J;)V

    invoke-static {v5}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v7

    iput-boolean v2, v4, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    new-instance v8, Lu3/A;

    invoke-direct {v8, v7}, Lu3/A;-><init>(Lu3/j;)V

    invoke-static {v8}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v8

    new-instance v9, Lu3/g;

    invoke-direct {v9, v8, v2}, Lu3/g;-><init>(Lu3/j;I)V

    const/4 v8, 0x0

    invoke-static {v9, v8, v4}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    iget-object v9, v5, LH1/b;->e:Ljava/lang/Exception;

    if-nez v9, :cond_2c

    iput-boolean v0, v4, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    sget-object v9, LH1/k;->a:Landroid/graphics/Paint;

    iget-object v9, v4, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    sget-object v10, LH1/l;->a:Ljava/util/Set;

    iget-object v10, v3, LH1/e;->d:LH1/j;

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    const/16 v11, 0x10e

    const/16 v12, 0x5a

    if-eqz v10, :cond_5

    const/4 v13, 0x2

    if-eq v10, v2, :cond_1

    if-ne v10, v13, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_1
    if-eqz v9, :cond_5

    sget-object v10, LH1/l;->a:Ljava/util/Set;

    invoke-interface {v10, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_5

    :goto_0
    new-instance v9, Lo1/g;

    new-instance v10, LH1/i;

    new-instance v14, Lu3/A;

    invoke-direct {v14, v7}, Lu3/A;-><init>(Lu3/j;)V

    invoke-static {v14}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v14

    new-instance v15, Lu3/g;

    invoke-direct {v15, v14, v2}, Lu3/g;-><init>(Lu3/j;I)V

    invoke-direct {v10, v15}, LH1/i;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v9, v10}, Lo1/g;-><init>(Ljava/io/InputStream;)V

    new-instance v10, LH1/h;

    const-string v14, "Orientation"

    invoke-virtual {v9, v14}, Lo1/g;->c(Ljava/lang/String;)Lo1/c;

    move-result-object v15

    if-nez v15, :cond_2

    :catch_0
    move v8, v2

    goto :goto_1

    :cond_2
    :try_start_0
    iget-object v8, v9, Lo1/g;->f:Ljava/nio/ByteOrder;

    invoke-virtual {v15, v8}, Lo1/c;->e(Ljava/nio/ByteOrder;)I

    move-result v8
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    if-eq v8, v13, :cond_3

    const/4 v13, 0x7

    if-eq v8, v13, :cond_3

    const/4 v13, 0x4

    if-eq v8, v13, :cond_3

    const/4 v13, 0x5

    if-eq v8, v13, :cond_3

    move v8, v0

    goto :goto_2

    :cond_3
    move v8, v2

    :goto_2
    invoke-virtual {v9, v14}, Lo1/g;->c(Ljava/lang/String;)Lo1/c;

    move-result-object v13

    if-nez v13, :cond_4

    :catch_1
    move v9, v2

    goto :goto_3

    :cond_4
    :try_start_1
    iget-object v9, v9, Lo1/g;->f:Ljava/nio/ByteOrder;

    invoke-virtual {v13, v9}, Lo1/c;->e(Ljava/nio/ByteOrder;)I

    move-result v9
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    :goto_3
    packed-switch v9, :pswitch_data_1

    move v9, v0

    goto :goto_4

    :pswitch_3
    move v9, v12

    goto :goto_4

    :pswitch_4
    move v9, v11

    goto :goto_4

    :pswitch_5
    const/16 v9, 0xb4

    :goto_4
    invoke-direct {v10, v8, v9}, LH1/h;-><init>(ZI)V

    goto :goto_5

    :cond_5
    sget-object v10, LH1/h;->c:LH1/h;

    :goto_5
    iget-object v8, v5, LH1/b;->e:Ljava/lang/Exception;

    if-nez v8, :cond_2b

    iput-boolean v0, v4, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    iget-object v3, v3, LH1/e;->b:LP1/m;

    iget-object v8, v3, LP1/m;->c:Landroid/graphics/ColorSpace;

    if-eqz v8, :cond_6

    iput-object v8, v4, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    :cond_6
    iget-boolean v8, v3, LP1/m;->h:Z

    iput-boolean v8, v4, Landroid/graphics/BitmapFactory$Options;->inPremultiplied:Z

    iget v8, v10, LH1/h;->b:I

    iget-object v9, v3, LP1/m;->b:Landroid/graphics/Bitmap$Config;

    iget-boolean v10, v10, LH1/h;->a:Z

    if-nez v10, :cond_7

    if-lez v8, :cond_9

    :cond_7
    if-eqz v9, :cond_8

    sget-object v13, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-ne v9, v13, :cond_9

    :cond_8
    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    :cond_9
    iget-boolean v13, v3, LP1/m;->g:Z

    if-eqz v13, :cond_a

    sget-object v13, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    if-ne v9, v13, :cond_a

    iget-object v13, v4, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    const-string v14, "image/jpeg"

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_a

    sget-object v9, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    :cond_a
    iget-object v13, v4, Landroid/graphics/BitmapFactory$Options;->outConfig:Landroid/graphics/Bitmap$Config;

    sget-object v14, Landroid/graphics/Bitmap$Config;->RGBA_F16:Landroid/graphics/Bitmap$Config;

    if-ne v13, v14, :cond_b

    sget-object v13, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-eq v9, v13, :cond_b

    move-object v9, v14

    :cond_b
    iput-object v9, v4, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v6}, LH1/n;->f()Lp3/l;

    move-result-object v6

    instance-of v9, v6, LH1/o;

    iget-object v13, v3, LP1/m;->a:Landroid/content/Context;

    iget-object v14, v3, LP1/m;->d:LQ1/g;

    if-eqz v9, :cond_c

    sget-object v9, LQ1/g;->c:LQ1/g;

    invoke-static {v14, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_c

    iput v2, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    iput-boolean v2, v4, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    check-cast v6, LH1/o;

    iget v3, v6, LH1/o;->p:I

    iput v3, v4, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    iget v3, v3, Landroid/util/DisplayMetrics;->densityDpi:I

    iput v3, v4, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    move v1, v2

    move v12, v8

    move v2, v0

    move-object v0, v5

    goto/16 :goto_11

    :cond_c
    iget v6, v4, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    if-lez v6, :cond_1d

    iget v9, v4, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    if-gtz v9, :cond_d

    move v1, v2

    move-object v0, v5

    move v12, v8

    goto/16 :goto_10

    :cond_d
    if-eq v8, v12, :cond_f

    if-ne v8, v11, :cond_e

    goto :goto_6

    :cond_e
    move v15, v6

    goto :goto_7

    :cond_f
    :goto_6
    move v15, v9

    :goto_7
    if-eq v8, v12, :cond_11

    if-ne v8, v11, :cond_10

    goto :goto_8

    :cond_10
    move v6, v9

    :cond_11
    :goto_8
    sget-object v9, LQ1/g;->c:LQ1/g;

    invoke-static {v14, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v16

    iget-object v11, v3, LP1/m;->e:LQ1/f;

    if-eqz v16, :cond_12

    move v12, v15

    goto :goto_9

    :cond_12
    iget-object v12, v14, LQ1/g;->a:Landroid/support/v4/media/session/b;

    invoke-static {v12, v11}, LS1/e;->d(Landroid/support/v4/media/session/b;LQ1/f;)I

    move-result v12

    :goto_9
    invoke-static {v14, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_13

    move v9, v6

    goto :goto_a

    :cond_13
    iget-object v9, v14, LQ1/g;->b:Landroid/support/v4/media/session/b;

    invoke-static {v9, v11}, LS1/e;->d(Landroid/support/v4/media/session/b;LQ1/f;)I

    move-result v9

    :goto_a
    div-int v14, v15, v12

    invoke-static {v14}, Ljava/lang/Integer;->highestOneBit(I)I

    move-result v14

    div-int v17, v6, v9

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->highestOneBit(I)I

    move-result v0

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_15

    const/4 v1, 0x1

    if-ne v2, v1, :cond_14

    invoke-static {v14, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    goto :goto_b

    :cond_14
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_15
    const/4 v1, 0x1

    invoke-static {v14, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    :goto_b
    if-ge v0, v1, :cond_16

    const/4 v0, 0x1

    :cond_16
    iput v0, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    int-to-double v1, v15

    int-to-double v14, v0

    div-double/2addr v1, v14

    move-object v0, v5

    int-to-double v5, v6

    div-double/2addr v5, v14

    int-to-double v14, v12

    move v12, v8

    int-to-double v8, v9

    div-double/2addr v14, v1

    div-double/2addr v8, v5

    invoke-virtual {v11}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_18

    const/4 v2, 0x1

    if-ne v1, v2, :cond_17

    invoke-static {v14, v15, v8, v9}, Ljava/lang/Math;->min(DD)D

    move-result-wide v1

    goto :goto_c

    :cond_17
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_18
    invoke-static {v14, v15, v8, v9}, Ljava/lang/Math;->max(DD)D

    move-result-wide v1

    :goto_c
    iget-boolean v3, v3, LP1/m;->f:Z

    const-wide/high16 v5, 0x3ff0000000000000L    # 1.0

    if-eqz v3, :cond_19

    cmpl-double v3, v1, v5

    if-lez v3, :cond_19

    move-wide v1, v5

    :cond_19
    cmpg-double v3, v1, v5

    if-nez v3, :cond_1a

    const/4 v3, 0x1

    :goto_d
    const/4 v8, 0x1

    goto :goto_e

    :cond_1a
    const/4 v3, 0x0

    goto :goto_d

    :goto_e
    xor-int/lit8 v9, v3, 0x1

    iput-boolean v9, v4, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    if-nez v3, :cond_1c

    cmpl-double v3, v1, v5

    const v5, 0x7fffffff

    if-lez v3, :cond_1b

    int-to-double v8, v5

    div-double/2addr v8, v1

    invoke-static {v8, v9}, LG2/a;->G(D)I

    move-result v1

    iput v1, v4, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    iput v5, v4, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    goto :goto_f

    :cond_1b
    iput v5, v4, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    int-to-double v5, v5

    mul-double/2addr v5, v1

    invoke-static {v5, v6}, LG2/a;->G(D)I

    move-result v1

    iput v1, v4, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    :cond_1c
    :goto_f
    const/4 v1, 0x1

    const/4 v2, 0x0

    goto :goto_11

    :cond_1d
    move-object v0, v5

    move v12, v8

    move v1, v2

    :goto_10
    iput v1, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    const/4 v2, 0x0

    iput-boolean v2, v4, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    :goto_11
    :try_start_2
    new-instance v3, Lu3/g;

    invoke-direct {v3, v7, v1}, Lu3/g;-><init>(Lu3/j;I)V

    const/4 v1, 0x0

    invoke-static {v3, v1, v4}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {v7, v1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    iget-object v0, v0, LH1/b;->e:Ljava/lang/Exception;

    if-nez v0, :cond_2a

    if-eqz v3, :cond_29

    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    invoke-virtual {v3, v0}, Landroid/graphics/Bitmap;->setDensity(I)V

    if-nez v10, :cond_1e

    if-lez v12, :cond_26

    :cond_1e
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    int-to-float v1, v1

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr v1, v5

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v6, v5

    if-eqz v10, :cond_1f

    const/high16 v5, -0x40800000    # -1.0f

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-virtual {v0, v5, v7, v1, v6}, Landroid/graphics/Matrix;->postScale(FFFF)Z

    :cond_1f
    if-lez v12, :cond_20

    int-to-float v5, v12

    invoke-virtual {v0, v5, v1, v6}, Landroid/graphics/Matrix;->postRotate(FFF)Z

    :cond_20
    new-instance v1, Landroid/graphics/RectF;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    int-to-float v6, v6

    const/4 v7, 0x0

    invoke-direct {v1, v7, v7, v5, v6}, Landroid/graphics/RectF;-><init>(FFFF)V

    invoke-virtual {v0, v1}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    iget v5, v1, Landroid/graphics/RectF;->left:F

    cmpg-float v6, v5, v7

    if-nez v6, :cond_21

    iget v6, v1, Landroid/graphics/RectF;->top:F

    cmpg-float v6, v6, v7

    if-nez v6, :cond_21

    :goto_12
    const/16 v1, 0x5a

    goto :goto_13

    :cond_21
    neg-float v5, v5

    iget v1, v1, Landroid/graphics/RectF;->top:F

    neg-float v1, v1

    invoke-virtual {v0, v5, v1}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    goto :goto_12

    :goto_13
    if-eq v12, v1, :cond_24

    const/16 v1, 0x10e

    if-ne v12, v1, :cond_22

    goto :goto_14

    :cond_22
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v6

    if-nez v6, :cond_23

    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    :cond_23
    invoke-static {v1, v5, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    goto :goto_15

    :cond_24
    :goto_14
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v6

    if-nez v6, :cond_25

    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    :cond_25
    invoke-static {v1, v5, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    :goto_15
    new-instance v5, Landroid/graphics/Canvas;

    invoke-direct {v5, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    sget-object v6, LH1/k;->a:Landroid/graphics/Paint;

    invoke-virtual {v5, v3, v0, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    move-object v3, v1

    :cond_26
    new-instance v0, LH1/g;

    invoke-virtual {v13}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    new-instance v5, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v5, v1, v3}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    iget v1, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    const/4 v3, 0x1

    if-gt v1, v3, :cond_27

    iget-boolean v1, v4, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    if-eqz v1, :cond_28

    :cond_27
    move v2, v3

    :cond_28
    invoke-direct {v0, v5, v2}, LH1/g;-><init>(Landroid/graphics/drawable/BitmapDrawable;Z)V

    return-object v0

    :cond_29
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it\'s not encoded as a valid image format."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2a
    throw v0

    :catchall_0
    move-exception v0

    move-object v1, v0

    :try_start_3
    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    move-object v2, v0

    invoke-static {v7, v1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2

    :cond_2b
    throw v8

    :cond_2c
    throw v9

    :pswitch_6
    check-cast v3, LG1/r;

    iget-object v0, v3, LG1/r;->u:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP1/i;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x3
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_4
    .end packed-switch
.end method
