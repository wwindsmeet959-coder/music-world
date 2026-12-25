.class public final Lo/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo/i;


# instance fields
.field public final a:Lh1/m;

.field public final b:Lo/n0;

.field public final c:Ljava/lang/Object;

.field public final d:Lo/r;

.field public final e:Lo/r;

.field public final f:Lo/r;

.field public final g:Ljava/lang/Object;

.field public final h:J


# direct methods
.method public constructor <init>(Lo/w;Lo/n0;Ljava/lang/Object;Lo/r;)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    new-instance v4, Lh1/m;

    move-object/from16 v5, p1

    iget-object v5, v5, Lo/w;->a:Lk3/d;

    invoke-direct {v4, v5}, Lh1/m;-><init>(Ljava/lang/Object;)V

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    iput-object v4, v0, Lo/v;->a:Lh1/m;

    iput-object v1, v0, Lo/v;->b:Lo/n0;

    iput-object v2, v0, Lo/v;->c:Ljava/lang/Object;

    iget-object v5, v1, Lo/n0;->a:LD2/c;

    invoke-interface {v5, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo/r;

    iput-object v2, v0, Lo/v;->d:Lo/r;

    invoke-static/range {p4 .. p4}, Lo/e;->f(Lo/r;)Lo/r;

    move-result-object v5

    iput-object v5, v0, Lo/v;->e:Lo/r;

    iget-object v5, v4, Lh1/m;->g:Ljava/lang/Object;

    check-cast v5, Lo/r;

    if-nez v5, :cond_0

    invoke-virtual {v2}, Lo/r;->c()Lo/r;

    move-result-object v5

    iput-object v5, v4, Lh1/m;->g:Ljava/lang/Object;

    :cond_0
    iget-object v5, v4, Lh1/m;->g:Ljava/lang/Object;

    check-cast v5, Lo/r;

    const-string v7, "targetVector"

    if-eqz v5, :cond_8

    invoke-virtual {v5}, Lo/r;->b()I

    move-result v5

    const/4 v9, 0x0

    :goto_0
    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    if-ge v9, v5, :cond_2

    iget-object v12, v4, Lh1/m;->g:Ljava/lang/Object;

    check-cast v12, Lo/r;

    if-eqz v12, :cond_1

    invoke-virtual {v2, v9}, Lo/r;->a(I)F

    move-result v13

    invoke-virtual {v3, v9}, Lo/r;->a(I)F

    move-result v14

    iget-object v15, v4, Lh1/m;->d:Ljava/lang/Object;

    check-cast v15, Lk3/d;

    iget-object v15, v15, Lk3/d;->e:Ljava/lang/Object;

    check-cast v15, Ln/z;

    invoke-virtual {v15, v14}, Ln/z;->b(F)D

    move-result-wide v16

    sget v8, Ln/A;->a:F

    move-object/from16 v18, v7

    float-to-double v6, v8

    sub-double v10, v6, v10

    iget v8, v15, Ln/z;->a:F

    iget v15, v15, Ln/z;->b:F

    mul-float/2addr v8, v15

    move-object v15, v2

    float-to-double v2, v8

    div-double/2addr v6, v10

    mul-double v6, v6, v16

    invoke-static {v6, v7}, Ljava/lang/Math;->exp(D)D

    move-result-wide v6

    mul-double/2addr v6, v2

    double-to-float v2, v6

    invoke-static {v14}, Ljava/lang/Math;->signum(F)F

    move-result v3

    mul-float/2addr v3, v2

    add-float/2addr v3, v13

    invoke-virtual {v12, v3, v9}, Lo/r;->e(FI)V

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v3, p4

    move-object v2, v15

    move-object/from16 v7, v18

    goto :goto_0

    :cond_1
    move-object/from16 v18, v7

    invoke-static/range {v18 .. v18}, LE2/l;->i(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1

    :cond_2
    move-object/from16 v18, v7

    iget-object v2, v4, Lh1/m;->g:Ljava/lang/Object;

    check-cast v2, Lo/r;

    if-eqz v2, :cond_7

    iget-object v1, v1, Lo/n0;->b:LD2/c;

    invoke-interface {v1, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v0, Lo/v;->g:Ljava/lang/Object;

    iget-object v1, v0, Lo/v;->a:Lh1/m;

    iget-object v2, v0, Lo/v;->d:Lo/r;

    iget-object v3, v1, Lh1/m;->f:Ljava/lang/Object;

    check-cast v3, Lo/r;

    if-nez v3, :cond_3

    invoke-virtual {v2}, Lo/r;->c()Lo/r;

    move-result-object v3

    iput-object v3, v1, Lh1/m;->f:Ljava/lang/Object;

    :cond_3
    iget-object v3, v1, Lh1/m;->f:Ljava/lang/Object;

    check-cast v3, Lo/r;

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Lo/r;->b()I

    move-result v3

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v3, :cond_4

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v7, p4

    invoke-virtual {v7, v6}, Lo/r;->a(I)F

    move-result v8

    iget-object v9, v1, Lh1/m;->d:Ljava/lang/Object;

    check-cast v9, Lk3/d;

    iget-object v9, v9, Lk3/d;->e:Ljava/lang/Object;

    check-cast v9, Ln/z;

    invoke-virtual {v9, v8}, Ln/z;->b(F)D

    move-result-wide v8

    sget v12, Ln/A;->a:F

    float-to-double v12, v12

    sub-double/2addr v12, v10

    div-double/2addr v8, v12

    invoke-static {v8, v9}, Ljava/lang/Math;->exp(D)D

    move-result-wide v8

    const-wide v12, 0x408f400000000000L    # 1000.0

    mul-double/2addr v8, v12

    double-to-long v8, v8

    const-wide/32 v12, 0xf4240

    mul-long/2addr v8, v12

    invoke-static {v4, v5, v8, v9}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_4
    move-object/from16 v7, p4

    iput-wide v4, v0, Lo/v;->h:J

    iget-object v1, v0, Lo/v;->a:Lh1/m;

    iget-object v2, v0, Lo/v;->d:Lo/r;

    invoke-virtual {v1, v4, v5, v2, v7}, Lh1/m;->i(JLo/r;Lo/r;)Lo/r;

    move-result-object v1

    invoke-static {v1}, Lo/e;->f(Lo/r;)Lo/r;

    move-result-object v1

    iput-object v1, v0, Lo/v;->f:Lo/r;

    invoke-virtual {v1}, Lo/r;->b()I

    move-result v1

    const/4 v8, 0x0

    :goto_2
    if-ge v8, v1, :cond_5

    iget-object v2, v0, Lo/v;->f:Lo/r;

    invoke-virtual {v2, v8}, Lo/r;->a(I)F

    move-result v3

    iget-object v4, v0, Lo/v;->a:Lh1/m;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v0, Lo/v;->a:Lh1/m;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x0

    const/high16 v5, -0x80000000

    invoke-static {v3, v5, v4}, LE1/b;->B(FFF)F

    move-result v3

    invoke-virtual {v2, v3, v8}, Lo/r;->e(FI)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_5
    return-void

    :cond_6
    const-string v1, "velocityVector"

    invoke-static {v1}, LE2/l;->i(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1

    :cond_7
    const/4 v1, 0x0

    invoke-static/range {v18 .. v18}, LE2/l;->i(Ljava/lang/String;)V

    throw v1

    :cond_8
    move-object/from16 v18, v7

    const/4 v1, 0x0

    invoke-static/range {v18 .. v18}, LE2/l;->i(Ljava/lang/String;)V

    throw v1
.end method


# virtual methods
.method public final a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final b(J)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    invoke-interface/range {p0 .. p2}, Lo/i;->g(J)Z

    move-result v1

    if-nez v1, :cond_6

    iget-object v1, v0, Lo/v;->b:Lo/n0;

    iget-object v1, v1, Lo/n0;->b:LD2/c;

    iget-object v2, v0, Lo/v;->a:Lh1/m;

    iget-object v3, v2, Lh1/m;->e:Ljava/lang/Object;

    check-cast v3, Lo/r;

    iget-object v4, v0, Lo/v;->d:Lo/r;

    if-nez v3, :cond_0

    invoke-virtual {v4}, Lo/r;->c()Lo/r;

    move-result-object v3

    iput-object v3, v2, Lh1/m;->e:Ljava/lang/Object;

    :cond_0
    iget-object v3, v2, Lh1/m;->e:Ljava/lang/Object;

    check-cast v3, Lo/r;

    const-string v6, "valueVector"

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Lo/r;->b()I

    move-result v3

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v3, :cond_3

    iget-object v8, v2, Lh1/m;->e:Ljava/lang/Object;

    check-cast v8, Lo/r;

    if-eqz v8, :cond_2

    invoke-virtual {v4, v7}, Lo/r;->a(I)F

    move-result v9

    iget-object v10, v0, Lo/v;->e:Lo/r;

    invoke-virtual {v10, v7}, Lo/r;->a(I)F

    move-result v10

    iget-object v11, v2, Lh1/m;->d:Ljava/lang/Object;

    check-cast v11, Lk3/d;

    const-wide/32 v12, 0xf4240

    div-long v12, p1, v12

    iget-object v11, v11, Lk3/d;->e:Ljava/lang/Object;

    check-cast v11, Ln/z;

    invoke-virtual {v11, v10}, Ln/z;->a(F)Ln/y;

    move-result-object v10

    const-wide/16 v14, 0x0

    move-object/from16 v16, v6

    iget-wide v5, v10, Ln/y;->c:J

    cmp-long v14, v5, v14

    if-lez v14, :cond_1

    long-to-float v12, v12

    long-to-float v5, v5

    div-float/2addr v12, v5

    goto :goto_1

    :cond_1
    const/high16 v12, 0x3f800000    # 1.0f

    :goto_1
    iget v5, v10, Ln/y;->a:F

    invoke-static {v5}, Ljava/lang/Math;->signum(F)F

    move-result v5

    iget v6, v10, Ln/y;->b:F

    mul-float/2addr v5, v6

    invoke-static {v12}, Ln/b;->a(F)Ln/a;

    move-result-object v6

    iget v6, v6, Ln/a;->a:F

    mul-float/2addr v5, v6

    add-float/2addr v5, v9

    invoke-virtual {v8, v5, v7}, Lo/r;->e(FI)V

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v6, v16

    goto :goto_0

    :cond_2
    move-object/from16 v16, v6

    invoke-static/range {v16 .. v16}, LE2/l;->i(Ljava/lang/String;)V

    const/4 v3, 0x0

    throw v3

    :cond_3
    move-object/from16 v16, v6

    const/4 v3, 0x0

    iget-object v2, v2, Lh1/m;->e:Ljava/lang/Object;

    check-cast v2, Lo/r;

    if-eqz v2, :cond_4

    invoke-interface {v1, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    return-object v1

    :cond_4
    invoke-static/range {v16 .. v16}, LE2/l;->i(Ljava/lang/String;)V

    throw v3

    :cond_5
    move-object/from16 v16, v6

    const/4 v3, 0x0

    invoke-static/range {v16 .. v16}, LE2/l;->i(Ljava/lang/String;)V

    throw v3

    :cond_6
    iget-object v1, v0, Lo/v;->g:Ljava/lang/Object;

    return-object v1
.end method

.method public final c()J
    .locals 2

    iget-wide v0, p0, Lo/v;->h:J

    return-wide v0
.end method

.method public final d()Lo/n0;
    .locals 1

    iget-object v0, p0, Lo/v;->b:Lo/n0;

    return-object v0
.end method

.method public final e()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lo/v;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final f(J)Lo/r;
    .locals 3

    invoke-interface {p0, p1, p2}, Lo/i;->g(J)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lo/v;->d:Lo/r;

    iget-object v1, p0, Lo/v;->e:Lo/r;

    iget-object v2, p0, Lo/v;->a:Lh1/m;

    invoke-virtual {v2, p1, p2, v0, v1}, Lh1/m;->i(JLo/r;Lo/r;)Lo/r;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object p1, p0, Lo/v;->f:Lo/r;

    return-object p1
.end method
