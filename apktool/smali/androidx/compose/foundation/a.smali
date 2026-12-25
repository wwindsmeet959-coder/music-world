.class public abstract Landroidx/compose/foundation/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(LV/q;Lc0/N;)LV/q;
    .locals 8

    sget-object v5, Lc0/p;->a:LI0/E;

    new-instance v7, Landroidx/compose/foundation/BackgroundElement;

    const-wide/16 v1, 0x0

    const/4 v6, 0x1

    const/high16 v4, 0x3f800000    # 1.0f

    move-object v0, v7

    move-object v3, p1

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/BackgroundElement;-><init>(JLc0/N;FLc0/P;I)V

    invoke-interface {p0, v7}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static final b(LV/q;JLc0/P;)LV/q;
    .locals 8

    new-instance v7, Landroidx/compose/foundation/BackgroundElement;

    const/4 v3, 0x0

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v6, 0x2

    move-object v0, v7

    move-wide v1, p1

    move-object v5, p3

    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/BackgroundElement;-><init>(JLc0/N;FLc0/P;I)V

    invoke-interface {p0, v7}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(JLV/q;)LV/q;
    .locals 1

    sget-object v0, Lc0/p;->a:LI0/E;

    invoke-static {p2, p0, p1, v0}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static final d(LV/q;Ls/i;Lp/Z;ZLjava/lang/String;LB0/f;LD2/a;)LV/q;
    .locals 14

    move-object/from16 v1, p2

    instance-of v0, v1, Lp/e0;

    if-eqz v0, :cond_0

    move-object v3, v1

    check-cast v3, Lp/e0;

    new-instance v0, Landroidx/compose/foundation/ClickableElement;

    move-object v1, v0

    move-object v2, p1

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    invoke-direct/range {v1 .. v7}, Landroidx/compose/foundation/ClickableElement;-><init>(Ls/i;Lp/e0;ZLjava/lang/String;LB0/f;LD2/a;)V

    :goto_0
    move-object v1, p0

    goto :goto_1

    :cond_0
    if-nez v1, :cond_1

    new-instance v0, Landroidx/compose/foundation/ClickableElement;

    const/4 v6, 0x0

    move-object v4, v0

    move-object v5, p1

    move/from16 v7, p3

    move-object/from16 v8, p4

    move-object/from16 v9, p5

    move-object/from16 v10, p6

    invoke-direct/range {v4 .. v10}, Landroidx/compose/foundation/ClickableElement;-><init>(Ls/i;Lp/e0;ZLjava/lang/String;LB0/f;LD2/a;)V

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_2

    invoke-static/range {p1 .. p2}, Landroidx/compose/foundation/d;->a(Ls/i;Lp/Z;)LV/q;

    move-result-object v0

    new-instance v1, Landroidx/compose/foundation/ClickableElement;

    const/4 v9, 0x0

    move-object v7, v1

    move-object v8, p1

    move/from16 v10, p3

    move-object/from16 v11, p4

    move-object/from16 v12, p5

    move-object/from16 v13, p6

    invoke-direct/range {v7 .. v13}, Landroidx/compose/foundation/ClickableElement;-><init>(Ls/i;Lp/e0;ZLjava/lang/String;LB0/f;LD2/a;)V

    invoke-interface {v0, v1}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    goto :goto_0

    :cond_2
    sget-object v6, LV/n;->a:LV/n;

    new-instance v7, Landroidx/compose/foundation/b;

    move-object v0, v7

    move-object/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/b;-><init>(Lp/Z;ZLjava/lang/String;LB0/f;LD2/a;)V

    invoke-static {v6, v7}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object v0

    goto :goto_0

    :goto_1
    invoke-interface {p0, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;
    .locals 7

    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_0

    const/4 p3, 0x1

    :cond_0
    move v3, p3

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v6, p4

    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/a;->d(LV/q;Ls/i;Lp/Z;ZLjava/lang/String;LB0/f;LD2/a;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static f(LV/q;ZLjava/lang/String;LB0/f;LD2/a;I)LV/q;
    .locals 2

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    :cond_0
    and-int/lit8 v0, p5, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    move-object p2, v1

    :cond_1
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_2

    move-object p3, v1

    :cond_2
    new-instance p5, Lp/u;

    invoke-direct {p5, p1, p2, p3, p4}, Lp/u;-><init>(ZLjava/lang/String;LB0/f;LD2/a;)V

    invoke-static {p0, p5}, LV/a;->b(LV/q;LD2/f;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static g(LV/q;Ls/i;LD2/a;)LV/q;
    .locals 10

    new-instance v9, Landroidx/compose/foundation/CombinedClickableElement;

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v0, v9

    move-object v1, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/CombinedClickableElement;-><init>(Ls/i;ZLjava/lang/String;LB0/f;LD2/a;Ljava/lang/String;LD2/a;LD2/a;)V

    invoke-interface {p0, v9}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0
.end method

.method public static h(LV/q;Ls/i;)LV/q;
    .locals 1

    new-instance v0, Landroidx/compose/foundation/HoverableElement;

    invoke-direct {v0, p1}, Landroidx/compose/foundation/HoverableElement;-><init>(Ls/i;)V

    invoke-interface {p0, v0}, LV/q;->c(LV/q;)LV/q;

    move-result-object p0

    return-object p0
.end method
