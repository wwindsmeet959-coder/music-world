.class public abstract LW0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/ThreadLocal;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, LW0/c;->a:Ljava/lang/ThreadLocal;

    return-void
.end method

.method public static a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList;
    .locals 34

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "selector"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_27

    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v3

    const/4 v4, 0x1

    add-int/2addr v3, v4

    const/16 v5, 0x14

    new-array v6, v5, [[I

    new-array v5, v5, [I

    const/4 v7, 0x0

    move v8, v7

    :goto_0
    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v9

    if-eq v9, v4, :cond_26

    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getDepth()I

    move-result v10

    const/4 v11, 0x3

    if-ge v10, v3, :cond_0

    if-eq v9, v11, :cond_26

    :cond_0
    const/4 v12, 0x2

    if-ne v9, v12, :cond_1

    if-gt v10, v3, :cond_1

    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    move-result-object v9

    const-string v10, "item"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_2

    :cond_1
    move/from16 v29, v3

    move/from16 v18, v4

    goto/16 :goto_1e

    :cond_2
    sget-object v9, LU0/a;->a:[I

    if-nez v2, :cond_3

    invoke-virtual {v0, v1, v9}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v9

    goto :goto_1

    :cond_3
    invoke-virtual {v2, v1, v9, v7, v7}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v9

    :goto_1
    const/4 v10, -0x1

    invoke-virtual {v9, v7, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v13

    const v14, -0xff01

    const/16 v15, 0x1f

    if-eq v13, v10, :cond_8

    sget-object v10, LW0/c;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {v10}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Landroid/util/TypedValue;

    if-nez v16, :cond_4

    new-instance v12, Landroid/util/TypedValue;

    invoke-direct {v12}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {v10, v12}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    move-object/from16 v12, v16

    :goto_2
    invoke-virtual {v0, v13, v12, v4}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    iget v10, v12, Landroid/util/TypedValue;->type:I

    const/16 v12, 0x1c

    if-lt v10, v12, :cond_5

    if-gt v10, v15, :cond_5

    goto :goto_4

    :cond_5
    :try_start_0
    invoke-virtual {v0, v13}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    move-result-object v10

    invoke-static {v10}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    move-result-object v12

    :goto_3
    invoke-interface {v10}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-result v13

    const/4 v15, 0x2

    if-eq v13, v15, :cond_6

    const/4 v11, 0x1

    if-eq v13, v11, :cond_6

    const/4 v11, 0x3

    const/16 v15, 0x1f

    goto :goto_3

    :cond_6
    if-ne v13, v15, :cond_7

    invoke-static {v0, v10, v12, v2}, LW0/c;->a(Landroid/content/res/Resources;Landroid/content/res/XmlResourceParser;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;)Landroid/content/res/ColorStateList;

    move-result-object v10

    invoke-virtual {v10}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v10

    goto :goto_5

    :cond_7
    new-instance v10, Lorg/xmlpull/v1/XmlPullParserException;

    const-string v11, "No start tag found"

    invoke-direct {v10, v11}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v10
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    invoke-virtual {v9, v7, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v10

    goto :goto_5

    :cond_8
    :goto_4
    invoke-virtual {v9, v7, v14}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v10

    :goto_5
    invoke-virtual {v9, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v11

    const/high16 v12, 0x3f800000    # 1.0f

    if-eqz v11, :cond_9

    invoke-virtual {v9, v4, v12}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v11

    goto :goto_6

    :cond_9
    const/4 v11, 0x3

    invoke-virtual {v9, v11}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_a

    invoke-virtual {v9, v11, v12}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v11

    goto :goto_6

    :cond_a
    move v11, v12

    :goto_6
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v14, 0x4

    const/high16 v15, -0x40800000    # -1.0f

    const/16 v4, 0x1f

    if-lt v13, v4, :cond_b

    const/4 v4, 0x2

    invoke-virtual {v9, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v13

    if-eqz v13, :cond_b

    invoke-virtual {v9, v4, v15}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v13

    goto :goto_7

    :cond_b
    invoke-virtual {v9, v14, v15}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v13

    :goto_7
    invoke-virtual {v9}, Landroid/content/res/TypedArray;->recycle()V

    invoke-interface/range {p2 .. p2}, Landroid/util/AttributeSet;->getAttributeCount()I

    move-result v4

    new-array v9, v4, [I

    move v14, v7

    move v15, v14

    :goto_8
    if-ge v15, v4, :cond_e

    invoke-interface {v1, v15}, Landroid/util/AttributeSet;->getAttributeNameResource(I)I

    move-result v12

    const v7, 0x10101a5

    if-eq v12, v7, :cond_d

    const v7, 0x101031f

    if-eq v12, v7, :cond_d

    const/high16 v7, 0x7f030000

    if-eq v12, v7, :cond_d

    const v7, 0x7f03000d

    if-eq v12, v7, :cond_d

    add-int/lit8 v7, v14, 0x1

    const/4 v0, 0x0

    invoke-interface {v1, v15, v0}, Landroid/util/AttributeSet;->getAttributeBooleanValue(IZ)Z

    move-result v20

    if-eqz v20, :cond_c

    goto :goto_9

    :cond_c
    neg-int v12, v12

    :goto_9
    aput v12, v9, v14

    move v14, v7

    :cond_d
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v0, p0

    const/4 v7, 0x0

    const/high16 v12, 0x3f800000    # 1.0f

    goto :goto_8

    :cond_e
    invoke-static {v9, v14}, Landroid/util/StateSet;->trimStateSet([II)[I

    move-result-object v0

    const/4 v4, 0x0

    cmpl-float v7, v13, v4

    const/high16 v9, 0x42c80000    # 100.0f

    if-ltz v7, :cond_f

    cmpg-float v7, v13, v9

    if-gtz v7, :cond_f

    const/4 v7, 0x1

    :goto_a
    const/high16 v12, 0x3f800000    # 1.0f

    goto :goto_b

    :cond_f
    const/4 v7, 0x0

    goto :goto_a

    :goto_b
    cmpl-float v14, v11, v12

    if-nez v14, :cond_10

    if-nez v7, :cond_10

    move-object v4, v0

    move/from16 v29, v3

    const/16 v18, 0x1

    goto/16 :goto_1b

    :cond_10
    invoke-static {v10}, Landroid/graphics/Color;->alpha(I)I

    move-result v12

    int-to-float v12, v12

    mul-float/2addr v12, v11

    const/high16 v11, 0x3f000000    # 0.5f

    add-float/2addr v12, v11

    float-to-int v11, v12

    if-gez v11, :cond_11

    const/4 v12, 0x0

    goto :goto_c

    :cond_11
    const/16 v12, 0xff

    if-le v11, v12, :cond_12

    goto :goto_c

    :cond_12
    move v12, v11

    :goto_c
    if-eqz v7, :cond_21

    invoke-static {v10}, LW0/a;->a(I)LW0/a;

    move-result-object v7

    sget-object v10, LW0/f;->k:LW0/f;

    iget v11, v7, LW0/a;->b:F

    float-to-double v14, v11

    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    cmpg-double v14, v14, v20

    if-ltz v14, :cond_13

    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    move-result v14

    int-to-double v14, v14

    const-wide/16 v20, 0x0

    cmpg-double v14, v14, v20

    if-lez v14, :cond_13

    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    move-result v14

    int-to-double v14, v14

    const-wide/high16 v20, 0x4059000000000000L    # 100.0

    cmpl-double v14, v14, v20

    if-ltz v14, :cond_14

    :cond_13
    move-object v4, v0

    move/from16 v29, v3

    const/16 v18, 0x1

    goto/16 :goto_19

    :cond_14
    iget v7, v7, LW0/a;->a:F

    cmpg-float v14, v7, v4

    if-gez v14, :cond_15

    move v7, v4

    goto :goto_d

    :cond_15
    const/high16 v14, 0x43b40000    # 360.0f

    invoke-static {v14, v7}, Ljava/lang/Math;->min(FF)F

    move-result v7

    :goto_d
    move/from16 v21, v4

    move v15, v11

    const/4 v14, 0x0

    const/16 v20, 0x1

    :goto_e
    sub-float v22, v21, v11

    invoke-static/range {v22 .. v22}, Ljava/lang/Math;->abs(F)F

    move-result v22

    const v23, 0x3ecccccd    # 0.4f

    cmpl-float v22, v22, v23

    if-ltz v22, :cond_1f

    const/high16 v22, 0x447a0000    # 1000.0f

    move/from16 v24, v4

    move/from16 v25, v9

    move/from16 v23, v22

    const/16 v26, 0x0

    :goto_f
    sub-float v27, v24, v25

    invoke-static/range {v27 .. v27}, Ljava/lang/Math;->abs(F)F

    move-result v27

    const v28, 0x3c23d70a    # 0.01f

    cmpl-float v27, v27, v28

    const/high16 v28, 0x40000000    # 2.0f

    if-lez v27, :cond_1b

    sub-float v27, v25, v24

    div-float v27, v27, v28

    add-float v4, v27, v24

    invoke-static {v4, v15, v7}, LW0/a;->b(FFF)LW0/a;

    move-result-object v9

    sget-object v1, LW0/f;->k:LW0/f;

    invoke-virtual {v9, v1}, LW0/a;->c(LW0/f;)I

    move-result v1

    invoke-static {v1}, Landroid/graphics/Color;->red(I)I

    move-result v9

    invoke-static {v9}, LW0/b;->d(I)F

    move-result v9

    invoke-static {v1}, Landroid/graphics/Color;->green(I)I

    move-result v29

    invoke-static/range {v29 .. v29}, LW0/b;->d(I)F

    move-result v29

    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    move-result v30

    invoke-static/range {v30 .. v30}, LW0/b;->d(I)F

    move-result v30

    sget-object v31, LW0/b;->d:[[F

    const/16 v18, 0x1

    aget-object v31, v31, v18

    const/16 v19, 0x0

    aget v32, v31, v19

    mul-float v9, v9, v32

    aget v32, v31, v18

    mul-float v29, v29, v32

    add-float v29, v29, v9

    const/4 v9, 0x2

    aget v17, v31, v9

    mul-float v30, v30, v17

    add-float v30, v30, v29

    const/high16 v17, 0x42c80000    # 100.0f

    div-float v9, v30, v17

    const v29, 0x3c111aa7

    cmpg-float v29, v9, v29

    if-gtz v29, :cond_16

    const v29, 0x4461d2f7

    mul-float v9, v9, v29

    move/from16 v29, v3

    goto :goto_10

    :cond_16
    move/from16 v29, v3

    float-to-double v2, v9

    invoke-static {v2, v3}, Ljava/lang/Math;->cbrt(D)D

    move-result-wide v2

    double-to-float v2, v2

    const/high16 v3, 0x42e80000    # 116.0f

    mul-float/2addr v2, v3

    const/high16 v3, 0x41800000    # 16.0f

    sub-float v9, v2, v3

    :goto_10
    sub-float v2, v13, v9

    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    move-result v2

    const v3, 0x3e4ccccd    # 0.2f

    cmpg-float v3, v2, v3

    if-gez v3, :cond_18

    invoke-static {v1}, LW0/a;->a(I)LW0/a;

    move-result-object v1

    iget v3, v1, LW0/a;->c:F

    move/from16 v30, v2

    iget v2, v1, LW0/a;->b:F

    invoke-static {v3, v2, v7}, LW0/a;->b(FFF)LW0/a;

    move-result-object v2

    iget v3, v1, LW0/a;->d:F

    move/from16 v31, v4

    iget v4, v2, LW0/a;->d:F

    sub-float/2addr v3, v4

    iget v4, v1, LW0/a;->e:F

    move/from16 v32, v7

    iget v7, v2, LW0/a;->e:F

    sub-float/2addr v4, v7

    iget v7, v1, LW0/a;->f:F

    iget v2, v2, LW0/a;->f:F

    sub-float/2addr v7, v2

    mul-float/2addr v3, v3

    mul-float/2addr v4, v4

    add-float/2addr v4, v3

    mul-float/2addr v7, v7

    add-float/2addr v7, v4

    float-to-double v2, v7

    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    move-object v4, v0

    move-object v7, v1

    const-wide v0, 0x3fe428f5c28f5c29L    # 0.63

    invoke-static {v2, v3, v0, v1}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    const-wide v2, 0x3ff68f5c28f5c28fL    # 1.41

    mul-double/2addr v0, v2

    double-to-float v0, v0

    const/high16 v1, 0x3f800000    # 1.0f

    cmpg-float v2, v0, v1

    if-gtz v2, :cond_17

    move/from16 v23, v0

    move-object/from16 v26, v7

    move/from16 v22, v30

    :cond_17
    :goto_11
    const/4 v0, 0x0

    goto :goto_12

    :cond_18
    move/from16 v31, v4

    move/from16 v32, v7

    const/high16 v1, 0x3f800000    # 1.0f

    move-object v4, v0

    goto :goto_11

    :goto_12
    cmpl-float v2, v22, v0

    if-nez v2, :cond_19

    cmpl-float v2, v23, v0

    if-nez v2, :cond_19

    :goto_13
    move-object/from16 v2, v26

    goto :goto_15

    :cond_19
    cmpg-float v2, v9, v13

    if-gez v2, :cond_1a

    move/from16 v24, v31

    goto :goto_14

    :cond_1a
    move/from16 v25, v31

    :goto_14
    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move/from16 v9, v17

    move/from16 v3, v29

    move/from16 v7, v32

    move-object/from16 v33, v4

    move v4, v0

    move-object/from16 v0, v33

    goto/16 :goto_f

    :cond_1b
    move/from16 v29, v3

    move/from16 v32, v7

    move/from16 v17, v9

    const/high16 v1, 0x3f800000    # 1.0f

    const/16 v18, 0x1

    move/from16 v33, v4

    move-object v4, v0

    move/from16 v0, v33

    goto :goto_13

    :goto_15
    if-eqz v20, :cond_1d

    if-eqz v2, :cond_1c

    invoke-virtual {v2, v10}, LW0/a;->c(LW0/f;)I

    move-result v0

    :goto_16
    move v10, v0

    goto :goto_1a

    :cond_1c
    sub-float v2, v11, v21

    div-float v2, v2, v28

    add-float v15, v2, v21

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move/from16 v9, v17

    move/from16 v3, v29

    move/from16 v7, v32

    const/16 v20, 0x0

    :goto_17
    move-object/from16 v33, v4

    move v4, v0

    move-object/from16 v0, v33

    goto/16 :goto_e

    :cond_1d
    if-nez v2, :cond_1e

    move v11, v15

    goto :goto_18

    :cond_1e
    move-object v14, v2

    move/from16 v21, v15

    :goto_18
    sub-float v2, v11, v21

    div-float v2, v2, v28

    add-float v15, v2, v21

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move/from16 v9, v17

    move/from16 v3, v29

    move/from16 v7, v32

    goto :goto_17

    :cond_1f
    move-object v4, v0

    move/from16 v29, v3

    const/16 v18, 0x1

    if-nez v14, :cond_20

    invoke-static {v13}, LW0/b;->c(F)I

    move-result v0

    goto :goto_16

    :cond_20
    invoke-virtual {v14, v10}, LW0/a;->c(LW0/f;)I

    move-result v0

    goto :goto_16

    :goto_19
    invoke-static {v13}, LW0/b;->c(F)I

    move-result v0

    goto :goto_16

    :cond_21
    move-object v4, v0

    move/from16 v29, v3

    const/16 v18, 0x1

    :goto_1a
    const v0, 0xffffff

    and-int/2addr v0, v10

    shl-int/lit8 v1, v12, 0x18

    or-int v10, v0, v1

    :goto_1b
    add-int/lit8 v0, v8, 0x1

    array-length v1, v5

    const/16 v2, 0x8

    if-le v0, v1, :cond_23

    const/4 v1, 0x4

    if-gt v8, v1, :cond_22

    move v1, v2

    goto :goto_1c

    :cond_22
    mul-int/lit8 v1, v8, 0x2

    :goto_1c
    new-array v1, v1, [I

    const/4 v3, 0x0

    invoke-static {v5, v3, v1, v3, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object v5, v1

    :cond_23
    aput v10, v5, v8

    array-length v1, v6

    if-le v0, v1, :cond_25

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object v1

    const/4 v3, 0x4

    if-gt v8, v3, :cond_24

    goto :goto_1d

    :cond_24
    mul-int/lit8 v2, v8, 0x2

    :goto_1d
    invoke-static {v1, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-static {v6, v2, v1, v2, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move-object v6, v1

    :cond_25
    aput-object v4, v6, v8

    check-cast v6, [[I

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move v8, v0

    move/from16 v4, v18

    move/from16 v3, v29

    const/4 v7, 0x0

    move-object/from16 v0, p0

    goto/16 :goto_0

    :goto_1e
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move/from16 v4, v18

    move/from16 v3, v29

    const/4 v7, 0x0

    goto/16 :goto_0

    :cond_26
    new-array v0, v8, [I

    new-array v1, v8, [[I

    const/4 v2, 0x0

    invoke-static {v5, v2, v0, v2, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v6, v2, v1, v2, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    new-instance v2, Landroid/content/res/ColorStateList;

    invoke-direct {v2, v1, v0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    return-object v2

    :cond_27
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface/range {p1 .. p1}, Lorg/xmlpull/v1/XmlPullParser;->getPositionDescription()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": invalid color state list tag "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
