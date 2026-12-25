.class public final Li0/E;
.super Li0/C;
.source "SourceFile"


# instance fields
.field public final b:Li0/c;

.field public c:Ljava/lang/String;

.field public d:Z

.field public final e:Li0/a;

.field public f:LE2/m;

.field public final g:LJ/j0;

.field public h:Lc0/l;

.field public final i:LJ/j0;

.field public j:J

.field public k:F

.field public l:F

.field public final m:Li0/D;


# direct methods
.method public constructor <init>(Li0/c;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li0/E;->b:Li0/c;

    new-instance v0, Li0/D;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Li0/D;-><init>(Li0/E;I)V

    iput-object v0, p1, Li0/c;->i:LE2/m;

    const-string p1, ""

    iput-object p1, p0, Li0/E;->c:Ljava/lang/String;

    const/4 p1, 0x1

    iput-boolean p1, p0, Li0/E;->d:Z

    new-instance p1, Li0/a;

    invoke-direct {p1}, Li0/a;-><init>()V

    iput-object p1, p0, Li0/E;->e:Li0/a;

    sget-object p1, Li0/g;->g:Li0/g;

    iput-object p1, p0, Li0/E;->f:LE2/m;

    sget-object p1, LJ/W;->i:LJ/W;

    const/4 v0, 0x0

    invoke-static {v0, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v0

    iput-object v0, p0, Li0/E;->g:LJ/j0;

    new-instance v0, Lb0/f;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Lb0/f;-><init>(J)V

    invoke-static {v0, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Li0/E;->i:LJ/j0;

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, Li0/E;->j:J

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, Li0/E;->k:F

    iput p1, p0, Li0/E;->l:F

    new-instance p1, Li0/D;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Li0/D;-><init>(Li0/E;I)V

    iput-object p1, p0, Li0/E;->m:Li0/D;

    return-void
.end method


# virtual methods
.method public final a(Le0/d;)V
    .locals 2

    const/high16 v0, 0x3f800000    # 1.0f

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v0, v1}, Li0/E;->e(Le0/d;FLc0/l;)V

    return-void
.end method

.method public final e(Le0/d;FLc0/l;)V
    .locals 28

    move-object/from16 v0, p0

    iget-object v1, v0, Li0/E;->b:Li0/c;

    iget-boolean v2, v1, Li0/c;->d:Z

    iget-object v3, v0, Li0/E;->g:LJ/j0;

    const/4 v4, 0x1

    if-eqz v2, :cond_0

    iget-wide v6, v1, Li0/c;->e:J

    const-wide/16 v8, 0x10

    cmp-long v2, v6, v8

    if-eqz v2, :cond_0

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/l;

    invoke-static {v2}, Li0/G;->a(Lc0/l;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static/range {p3 .. p3}, Li0/G;->a(Lc0/l;)Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iget-boolean v6, v0, Li0/E;->d:Z

    iget-object v8, v0, Li0/E;->e:Li0/a;

    if-nez v6, :cond_3

    iget-wide v9, v0, Li0/E;->j:J

    invoke-interface/range {p1 .. p1}, Le0/d;->b()J

    move-result-wide v11

    invoke-static {v9, v10, v11, v12}, Lb0/f;->a(JJ)Z

    move-result v6

    if-eqz v6, :cond_3

    iget-object v6, v8, Li0/a;->a:Lc0/g;

    if-eqz v6, :cond_1

    invoke-virtual {v6}, Lc0/g;->a()I

    move-result v6

    goto :goto_1

    :cond_1
    const/4 v6, 0x0

    :goto_1
    invoke-static {v2, v6}, Lc0/B;->a(II)Z

    move-result v6

    if-nez v6, :cond_2

    goto :goto_2

    :cond_2
    move-object/from16 v7, p1

    goto/16 :goto_7

    :cond_3
    :goto_2
    invoke-static {v2, v4}, Lc0/B;->a(II)Z

    move-result v4

    if-eqz v4, :cond_5

    iget-wide v9, v1, Li0/c;->e:J

    new-instance v1, Lc0/l;

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1d

    const/4 v11, 0x5

    if-lt v4, v6, :cond_4

    sget-object v4, Lc0/m;->a:Lc0/m;

    invoke-virtual {v4, v9, v10, v11}, Lc0/m;->a(JI)Landroid/graphics/BlendModeColorFilter;

    move-result-object v4

    goto :goto_3

    :cond_4
    new-instance v4, Landroid/graphics/PorterDuffColorFilter;

    invoke-static {v9, v10}, Lc0/p;->F(J)I

    move-result v6

    invoke-static {v11}, Lc0/p;->I(I)Landroid/graphics/PorterDuff$Mode;

    move-result-object v12

    invoke-direct {v4, v6, v12}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    :goto_3
    invoke-direct {v1, v9, v10, v11, v4}, Lc0/l;-><init>(JILandroid/graphics/ColorFilter;)V

    goto :goto_4

    :cond_5
    const/4 v1, 0x0

    :goto_4
    iput-object v1, v0, Li0/E;->h:Lc0/l;

    invoke-interface/range {p1 .. p1}, Le0/d;->b()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/f;->e(J)F

    move-result v1

    iget-object v4, v0, Li0/E;->i:LJ/j0;

    invoke-virtual {v4}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb0/f;

    iget-wide v9, v6, Lb0/f;->a:J

    invoke-static {v9, v10}, Lb0/f;->e(J)F

    move-result v6

    div-float/2addr v1, v6

    iput v1, v0, Li0/E;->k:F

    invoke-interface/range {p1 .. p1}, Le0/d;->b()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/f;->b(J)F

    move-result v1

    invoke-virtual {v4}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb0/f;

    iget-wide v9, v4, Lb0/f;->a:J

    invoke-static {v9, v10}, Lb0/f;->b(J)F

    move-result v4

    div-float/2addr v1, v4

    iput v1, v0, Li0/E;->l:F

    invoke-interface/range {p1 .. p1}, Le0/d;->b()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/f;->e(J)F

    move-result v1

    float-to-double v9, v1

    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v9

    double-to-float v1, v9

    float-to-int v1, v1

    invoke-interface/range {p1 .. p1}, Le0/d;->b()J

    move-result-wide v9

    invoke-static {v9, v10}, Lb0/f;->b(J)F

    move-result v4

    float-to-double v9, v4

    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v9

    double-to-float v4, v9

    float-to-int v4, v4

    invoke-static {v1, v4}, Lp3/d;->f(II)J

    move-result-wide v9

    invoke-interface/range {p1 .. p1}, Le0/d;->getLayoutDirection()LP0/k;

    move-result-object v1

    iget-object v4, v8, Li0/a;->a:Lc0/g;

    iget-object v6, v8, Li0/a;->b:Lc0/c;

    const-wide v11, 0xffffffffL

    const/16 v13, 0x20

    if-eqz v4, :cond_7

    if-eqz v6, :cond_7

    shr-long v14, v9, v13

    long-to-int v14, v14

    iget-object v15, v4, Lc0/g;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v15}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    if-gt v14, v7, :cond_7

    move-object v14, v6

    and-long v5, v9, v11

    long-to-int v5, v5

    invoke-virtual {v15}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    if-gt v5, v6, :cond_7

    iget v5, v8, Li0/a;->d:I

    invoke-static {v5, v2}, Lc0/B;->a(II)Z

    move-result v5

    if-nez v5, :cond_6

    goto :goto_5

    :cond_6
    move-object v6, v14

    goto :goto_6

    :cond_7
    :goto_5
    shr-long v4, v9, v13

    long-to-int v4, v4

    and-long v5, v9, v11

    long-to-int v5, v5

    invoke-static {v4, v5, v2}, Lc0/p;->f(III)Lc0/g;

    move-result-object v4

    invoke-static {v4}, Lc0/p;->a(Lc0/g;)Lc0/c;

    move-result-object v6

    iput-object v4, v8, Li0/a;->a:Lc0/g;

    iput-object v6, v8, Li0/a;->b:Lc0/c;

    iput v2, v8, Li0/a;->d:I

    :goto_6
    iput-wide v9, v8, Li0/a;->c:J

    invoke-static {v9, v10}, Lp3/d;->R(J)J

    move-result-wide v9

    iget-object v2, v8, Li0/a;->e:Le0/b;

    iget-object v5, v2, Le0/b;->d:Le0/a;

    iget-object v11, v5, Le0/a;->a:LP0/b;

    iget-object v12, v5, Le0/a;->b:LP0/k;

    iget-object v13, v5, Le0/a;->c:Lc0/r;

    iget-wide v14, v5, Le0/a;->d:J

    move-object/from16 v7, p1

    iput-object v7, v5, Le0/a;->a:LP0/b;

    iput-object v1, v5, Le0/a;->b:LP0/k;

    iput-object v6, v5, Le0/a;->c:Lc0/r;

    iput-wide v9, v5, Le0/a;->d:J

    invoke-virtual {v6}, Lc0/c;->n()V

    sget-wide v17, Lc0/u;->b:J

    const-wide/16 v19, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x3e

    move-object/from16 v16, v2

    invoke-static/range {v16 .. v23}, Le0/d;->N(Le0/d;JJJI)V

    iget-object v1, v0, Li0/E;->m:Li0/D;

    invoke-virtual {v1, v2}, Li0/D;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v6}, Lc0/c;->l()V

    iget-object v1, v2, Le0/b;->d:Le0/a;

    iput-object v11, v1, Le0/a;->a:LP0/b;

    iput-object v12, v1, Le0/a;->b:LP0/k;

    iput-object v13, v1, Le0/a;->c:Lc0/r;

    iput-wide v14, v1, Le0/a;->d:J

    iget-object v1, v4, Lc0/g;->a:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->prepareToDraw()V

    const/4 v1, 0x0

    iput-boolean v1, v0, Li0/E;->d:Z

    invoke-interface/range {p1 .. p1}, Le0/d;->b()J

    move-result-wide v1

    iput-wide v1, v0, Li0/E;->j:J

    :goto_7
    if-eqz p3, :cond_8

    move-object/from16 v25, p3

    goto :goto_9

    :cond_8
    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc0/l;

    if-eqz v1, :cond_9

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc0/l;

    :goto_8
    move-object/from16 v25, v1

    goto :goto_9

    :cond_9
    iget-object v1, v0, Li0/E;->h:Lc0/l;

    goto :goto_8

    :goto_9
    iget-object v1, v8, Li0/a;->a:Lc0/g;

    if-eqz v1, :cond_a

    iget-wide v2, v8, Li0/a;->c:J

    const-wide/16 v22, 0x0

    const/16 v27, 0x35a

    const-wide/16 v18, 0x0

    const/16 v26, 0x0

    move-object/from16 v16, p1

    move-object/from16 v17, v1

    move-wide/from16 v20, v2

    move/from16 v24, p2

    invoke-static/range {v16 .. v27}, Le0/d;->q(Le0/d;Lc0/g;JJJFLc0/l;II)V

    return-void

    :cond_a
    const-string v1, "drawCachedImage must be invoked first before attempting to draw the result into another destination"

    invoke-static {v1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 v1, 0x0

    throw v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Params: \tname: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Li0/E;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n\tviewportWidth: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Li0/E;->i:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lb0/f;

    iget-wide v2, v2, Lb0/f;->a:J

    invoke-static {v2, v3}, Lb0/f;->e(J)F

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, "\n\tviewportHeight: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb0/f;

    iget-wide v1, v1, Lb0/f;->a:J

    invoke-static {v1, v2}, Lb0/f;->b(J)F

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v0
.end method
