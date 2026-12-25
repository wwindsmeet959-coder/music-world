.class public abstract Landroidx/compose/ui/graphics/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(LV/q;LD2/c;)LV/q;
    .locals 1

    new-instance v0, Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;

    invoke-direct {v0, p1}, Landroidx/compose/ui/graphics/BlockGraphicsLayerElement;-><init>(LD2/c;)V

    invoke-interface {p0, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static b(LV/q;FFLc0/P;ZI)LV/q;
    .locals 23

    move/from16 v0, p5

    and-int/lit8 v1, v0, 0x4

    if-eqz v1, :cond_0

    const/high16 v1, 0x3f800000    # 1.0f

    move v5, v1

    goto :goto_0

    :cond_0
    move/from16 v5, p1

    :goto_0
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    move v8, v1

    goto :goto_1

    :cond_1
    move/from16 v8, p2

    :goto_1
    sget-wide v13, Lc0/U;->b:J

    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_2

    sget-object v1, Lc0/p;->a:LI0/E;

    move-object v15, v1

    goto :goto_2

    :cond_2
    move-object/from16 v15, p3

    :goto_2
    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    move/from16 v16, v0

    goto :goto_3

    :cond_3
    move/from16 v16, p4

    :goto_3
    sget-wide v20, Lc0/A;->a:J

    new-instance v0, Landroidx/compose/ui/graphics/GraphicsLayerElement;

    move-object v2, v0

    const/high16 v3, 0x3f800000    # 1.0f

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/high16 v12, 0x41000000    # 8.0f

    const/16 v17, 0x0

    const/16 v22, 0x0

    move-wide/from16 v18, v20

    invoke-direct/range {v2 .. v22}, Landroidx/compose/ui/graphics/GraphicsLayerElement;-><init>(FFFFFFFFFFJLc0/P;ZLc0/K;JJI)V

    move-object/from16 v1, p0

    invoke-interface {v1, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    return-object v0
.end method
