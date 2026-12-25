.class public interface abstract Le0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP0/b;


# direct methods
.method public static synthetic C(Le0/d;Lc0/N;FJFI)V
    .locals 9

    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_0

    const/high16 p5, 0x3f800000    # 1.0f

    :cond_0
    move v5, p5

    sget-object v6, Le0/f;->b:Le0/f;

    const/4 v8, 0x3

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-wide v3, p3

    invoke-interface/range {v0 .. v8}, Le0/d;->v0(Lc0/N;FJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public static synthetic J(Le0/d;JFJFLe0/g;I)V
    .locals 12

    and-int/lit8 v0, p8, 0x4

    if-eqz v0, :cond_0

    invoke-interface {p0}, Le0/d;->W()J

    move-result-wide v0

    move-wide v6, v0

    goto :goto_0

    :cond_0
    move-wide/from16 v6, p4

    :goto_0
    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_1

    const/high16 v0, 0x3f800000    # 1.0f

    move v8, v0

    goto :goto_1

    :cond_1
    move/from16 v8, p6

    :goto_1
    and-int/lit8 v0, p8, 0x10

    if-eqz v0, :cond_2

    sget-object v0, Le0/f;->b:Le0/f;

    move-object v9, v0

    goto :goto_2

    :cond_2
    move-object/from16 v9, p7

    :goto_2
    const/4 v11, 0x3

    const/4 v10, 0x0

    move-object v2, p0

    move-wide v3, p1

    move v5, p3

    invoke-interface/range {v2 .. v11}, Le0/d;->h0(JFJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public static synthetic N(Le0/d;JJJI)V
    .locals 13

    and-int/lit8 v0, p7, 0x2

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    move-wide v5, v0

    goto :goto_0

    :cond_0
    move-wide/from16 v5, p3

    :goto_0
    and-int/lit8 v0, p7, 0x4

    if-eqz v0, :cond_1

    invoke-interface {p0}, Le0/d;->b()J

    move-result-wide v0

    invoke-static {v0, v1, v5, v6}, Le0/d;->u0(JJ)J

    move-result-wide v0

    move-wide v7, v0

    goto :goto_1

    :cond_1
    move-wide/from16 v7, p5

    :goto_1
    sget-object v10, Le0/f;->b:Le0/f;

    and-int/lit8 v0, p7, 0x40

    if-eqz v0, :cond_2

    const/4 v0, 0x3

    :goto_2
    move v12, v0

    goto :goto_3

    :cond_2
    const/4 v0, 0x0

    goto :goto_2

    :goto_3
    const/high16 v9, 0x3f800000    # 1.0f

    const/4 v11, 0x0

    move-object v2, p0

    move-wide v3, p1

    invoke-interface/range {v2 .. v12}, Le0/d;->o0(JJJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public static Q(Le0/d;JJJJLe0/g;I)V
    .locals 14

    and-int/lit8 v0, p10, 0x10

    if-eqz v0, :cond_0

    sget-object v0, Le0/f;->b:Le0/f;

    move-object v10, v0

    goto :goto_0

    :cond_0
    move-object/from16 v10, p9

    :goto_0
    const/4 v13, 0x3

    const/high16 v11, 0x3f800000    # 1.0f

    const/4 v12, 0x0

    move-object v1, p0

    move-wide v2, p1

    move-wide/from16 v4, p3

    move-wide/from16 v6, p5

    move-wide/from16 v8, p7

    invoke-interface/range {v1 .. v13}, Le0/d;->O(JJJJLe0/c;FLc0/l;I)V

    return-void
.end method

.method public static T(Le0/d;Lc0/p;JJJFLe0/c;I)V
    .locals 14

    and-int/lit8 v0, p10, 0x2

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    move-wide v4, v0

    goto :goto_0

    :cond_0
    move-wide/from16 v4, p2

    :goto_0
    and-int/lit8 v0, p10, 0x4

    if-eqz v0, :cond_1

    invoke-interface {p0}, Le0/d;->b()J

    move-result-wide v0

    invoke-static {v0, v1, v4, v5}, Le0/d;->u0(JJ)J

    move-result-wide v0

    move-wide v6, v0

    goto :goto_1

    :cond_1
    move-wide/from16 v6, p4

    :goto_1
    and-int/lit8 v0, p10, 0x10

    if-eqz v0, :cond_2

    const/high16 v0, 0x3f800000    # 1.0f

    move v10, v0

    goto :goto_2

    :cond_2
    move/from16 v10, p8

    :goto_2
    and-int/lit8 v0, p10, 0x20

    if-eqz v0, :cond_3

    sget-object v0, Le0/f;->b:Le0/f;

    move-object v11, v0

    goto :goto_3

    :cond_3
    move-object/from16 v11, p9

    :goto_3
    const/4 v13, 0x3

    const/4 v12, 0x0

    move-object v2, p0

    move-object v3, p1

    move-wide/from16 v8, p6

    invoke-interface/range {v2 .. v13}, Le0/d;->t(Lc0/p;JJJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public static synthetic b0(Le0/d;Lc0/p;JJFLe0/c;I)V
    .locals 12

    and-int/lit8 v0, p8, 0x2

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    move-wide v4, v0

    goto :goto_0

    :cond_0
    move-wide v4, p2

    :goto_0
    and-int/lit8 v0, p8, 0x4

    if-eqz v0, :cond_1

    invoke-interface {p0}, Le0/d;->b()J

    move-result-wide v0

    invoke-static {v0, v1, v4, v5}, Le0/d;->u0(JJ)J

    move-result-wide v0

    move-wide v6, v0

    goto :goto_1

    :cond_1
    move-wide/from16 v6, p4

    :goto_1
    and-int/lit8 v0, p8, 0x8

    if-eqz v0, :cond_2

    const/high16 v0, 0x3f800000    # 1.0f

    move v8, v0

    goto :goto_2

    :cond_2
    move/from16 v8, p6

    :goto_2
    and-int/lit8 v0, p8, 0x10

    if-eqz v0, :cond_3

    sget-object v0, Le0/f;->b:Le0/f;

    move-object v9, v0

    goto :goto_3

    :cond_3
    move-object/from16 v9, p7

    :goto_3
    const/4 v11, 0x3

    const/4 v10, 0x0

    move-object v2, p0

    move-object v3, p1

    invoke-interface/range {v2 .. v11}, Le0/d;->e0(Lc0/p;JJFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public static synthetic d0(Le0/d;Lc0/I;Lc0/p;FLe0/g;I)V
    .locals 7

    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_0

    const/high16 p3, 0x3f800000    # 1.0f

    :cond_0
    move v3, p3

    and-int/lit8 p3, p5, 0x8

    if-eqz p3, :cond_1

    sget-object p4, Le0/f;->b:Le0/f;

    :cond_1
    move-object v4, p4

    and-int/lit8 p3, p5, 0x20

    if-eqz p3, :cond_2

    const/4 p3, 0x3

    :goto_0
    move v6, p3

    goto :goto_1

    :cond_2
    const/4 p3, 0x0

    goto :goto_0

    :goto_1
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-interface/range {v0 .. v6}, Le0/d;->y(Lc0/I;Lc0/p;FLe0/c;Lc0/l;I)V

    return-void
.end method

.method public static synthetic n(Le0/d;Lc0/i;JLe0/g;I)V
    .locals 8

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    sget-object p4, Le0/f;->b:Le0/f;

    :cond_0
    move-object v5, p4

    const/4 v7, 0x3

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    invoke-interface/range {v0 .. v7}, Le0/d;->G(Lc0/i;JFLe0/c;Lc0/l;I)V

    return-void
.end method

.method public static q(Le0/d;Lc0/g;JJJFLc0/l;II)V
    .locals 18

    move/from16 v0, p11

    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_0

    const-wide/16 v1, 0x0

    move-wide v5, v1

    goto :goto_0

    :cond_0
    move-wide/from16 v5, p2

    :goto_0
    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_1

    move-wide/from16 v11, p4

    goto :goto_1

    :cond_1
    move-wide/from16 v11, p6

    :goto_1
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_2

    const/high16 v1, 0x3f800000    # 1.0f

    move v13, v1

    goto :goto_2

    :cond_2
    move/from16 v13, p8

    :goto_2
    sget-object v14, Le0/f;->b:Le0/f;

    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_3

    const/4 v0, 0x1

    move/from16 v17, v0

    goto :goto_3

    :cond_3
    move/from16 v17, p10

    :goto_3
    const-wide/16 v9, 0x0

    const/16 v16, 0x3

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-wide/from16 v7, p4

    move-object/from16 v15, p9

    invoke-interface/range {v3 .. v17}, Le0/d;->f(Lc0/g;JJJJFLe0/c;Lc0/l;II)V

    return-void
.end method

.method public static synthetic s(Le0/d;JJJFII)V
    .locals 13

    and-int/lit8 v0, p9, 0x10

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move v9, v0

    goto :goto_0

    :cond_0
    move/from16 v9, p8

    :goto_0
    const/4 v12, 0x3

    const/high16 v10, 0x3f800000    # 1.0f

    const/4 v11, 0x0

    move-object v1, p0

    move-wide v2, p1

    move-wide/from16 v4, p3

    move-wide/from16 v6, p5

    move/from16 v8, p7

    invoke-interface/range {v1 .. v12}, Le0/d;->r(JJJFIFLc0/l;I)V

    return-void
.end method

.method public static u0(JJ)J
    .locals 2

    invoke-static {p0, p1}, Lb0/f;->e(J)F

    move-result v0

    invoke-static {p2, p3}, Lb0/c;->d(J)F

    move-result v1

    sub-float/2addr v0, v1

    invoke-static {p0, p1}, Lb0/f;->b(J)F

    move-result p0

    invoke-static {p2, p3}, Lb0/c;->e(J)F

    move-result p1

    sub-float/2addr p0, p1

    invoke-static {v0, p0}, Lp3/d;->m(FF)J

    move-result-wide p0

    return-wide p0
.end method

.method public static x(Lu0/F;Lc0/g;Lc0/l;)V
    .locals 9

    sget-object v2, Le0/f;->b:Le0/f;

    const/4 v5, 0x3

    iget-object v0, p0, Lu0/F;->d:Le0/b;

    const-wide/16 v7, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    iget-object p0, v0, Le0/b;->d:Le0/a;

    iget-object p0, p0, Le0/a;->c:Lc0/r;

    const/4 v6, 0x1

    const/4 v1, 0x0

    move-object v4, p2

    invoke-virtual/range {v0 .. v6}, Le0/b;->d(Lc0/p;Le0/c;FLc0/l;II)LT2/I;

    move-result-object p2

    invoke-interface {p0, p1, v7, v8, p2}, Lc0/r;->e(Lc0/g;JLT2/I;)V

    return-void
.end method


# virtual methods
.method public abstract G(Lc0/i;JFLe0/c;Lc0/l;I)V
.end method

.method public abstract I()LI0/h;
.end method

.method public abstract O(JJJJLe0/c;FLc0/l;I)V
.end method

.method public abstract P(JJJFLe0/c;Lc0/l;I)V
.end method

.method public W()J
    .locals 2

    invoke-interface {p0}, Le0/d;->I()LI0/h;

    move-result-object v0

    invoke-virtual {v0}, LI0/h;->o()J

    move-result-wide v0

    invoke-static {v0, v1}, Lp3/d;->z(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public b()J
    .locals 2

    invoke-interface {p0}, Le0/d;->I()LI0/h;

    move-result-object v0

    invoke-virtual {v0}, LI0/h;->o()J

    move-result-wide v0

    return-wide v0
.end method

.method public abstract e0(Lc0/p;JJFLe0/c;Lc0/l;I)V
.end method

.method public abstract f(Lc0/g;JJJJFLe0/c;Lc0/l;II)V
.end method

.method public abstract g(JJJFLe0/c;Lc0/l;I)V
.end method

.method public abstract getLayoutDirection()LP0/k;
.end method

.method public abstract h0(JFJFLe0/c;Lc0/l;I)V
.end method

.method public abstract o0(JJJFLe0/c;Lc0/l;I)V
.end method

.method public abstract r(JJJFIFLc0/l;I)V
.end method

.method public abstract t(Lc0/p;JJJFLe0/c;Lc0/l;I)V
.end method

.method public abstract v0(Lc0/N;FJFLe0/c;Lc0/l;I)V
.end method

.method public abstract y(Lc0/I;Lc0/p;FLe0/c;Lc0/l;I)V
.end method
