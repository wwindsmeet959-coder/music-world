.class public final Lr/X0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:F

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(FLjava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lr/X0;->e:I

    iput p1, p0, Lr/X0;->f:F

    iput-object p2, p0, Lr/X0;->g:Ljava/lang/Object;

    iput-object p3, p0, Lr/X0;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lr/Y0;FLD2/c;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lr/X0;->e:I

    .line 2
    iput-object p1, p0, Lr/X0;->g:Ljava/lang/Object;

    iput p2, p0, Lr/X0;->f:F

    iput-object p3, p0, Lr/X0;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, Lr/X0;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lu0/F;

    invoke-virtual {p1}, Lu0/F;->c()V

    iget v0, p0, Lr/X0;->f:F

    iget-object v1, p0, Lr/X0;->g:Ljava/lang/Object;

    check-cast v1, Lc0/g;

    iget-object v2, p0, Lr/X0;->h:Ljava/lang/Object;

    check-cast v2, Lc0/l;

    iget-object v3, p1, Lu0/F;->d:Le0/b;

    iget-object v3, v3, Le0/b;->e:LI0/h;

    invoke-virtual {v3}, LI0/h;->o()J

    move-result-wide v4

    invoke-virtual {v3}, LI0/h;->j()Lc0/r;

    move-result-object v6

    invoke-interface {v6}, Lc0/r;->n()V

    :try_start_0
    iget-object v6, v3, LI0/h;->e:Ljava/lang/Object;

    check-cast v6, LA/G;

    const/4 v7, 0x0

    invoke-virtual {v6, v0, v7}, LA/G;->B(FF)V

    const/high16 v0, 0x42340000    # 45.0f

    const-wide/16 v7, 0x0

    invoke-virtual {v6, v0, v7, v8}, LA/G;->w(FJ)V

    invoke-static {p1, v1, v2}, Le0/d;->x(Lu0/F;Lc0/g;Lc0/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v3, v4, v5}, Lm0/a;->j(LI0/h;J)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :catchall_0
    move-exception p1

    invoke-static {v3, v4, v5}, Lm0/a;->j(LI0/h;J)V

    throw p1

    :pswitch_0
    check-cast p1, Lo/k;

    iget v0, p0, Lr/X0;->f:F

    const/4 v1, 0x0

    cmpl-float v2, v0, v1

    if-lez v2, :cond_0

    iget-object v1, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v1, v0}, LE1/b;->z(FF)F

    move-result v1

    goto :goto_0

    :cond_0
    cmpg-float v2, v0, v1

    if-gez v2, :cond_1

    iget-object v1, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-static {v1, v0}, LE1/b;->y(FF)F

    move-result v1

    :cond_1
    :goto_0
    iget-object v0, p0, Lr/X0;->g:Ljava/lang/Object;

    check-cast v0, LE2/t;

    iget v2, v0, LE2/t;->d:F

    sub-float v2, v1, v2

    iget-object v3, p0, Lr/X0;->h:Ljava/lang/Object;

    check-cast v3, Lr/X;

    invoke-interface {v3, v2}, Lr/X;->a(F)F

    move-result v3

    cmpg-float v3, v2, v3

    if-nez v3, :cond_2

    iget-object v3, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    cmpg-float v1, v1, v3

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Lo/k;->a()V

    :goto_1
    iget p1, v0, LE2/t;->d:F

    add-float/2addr p1, v2

    iput p1, v0, LE2/t;->d:F

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_1
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p1, p0, Lr/X0;->g:Ljava/lang/Object;

    check-cast p1, Lr/Y0;

    iget-wide v2, p1, Lr/Y0;->b:J

    const-wide/high16 v4, -0x8000000000000000L

    cmp-long v2, v2, v4

    if-nez v2, :cond_3

    iput-wide v0, p1, Lr/Y0;->b:J

    :cond_3
    new-instance v2, Lo/n;

    iget v3, p1, Lr/Y0;->e:F

    invoke-direct {v2, v3}, Lo/n;-><init>(F)V

    const/4 v4, 0x0

    iget v5, p0, Lr/X0;->f:F

    cmpg-float v4, v5, v4

    sget-object v9, Lr/Y0;->f:Lo/n;

    if-nez v4, :cond_4

    new-instance v4, Lo/n;

    invoke-direct {v4, v3}, Lo/n;-><init>(F)V

    iget-object v3, p1, Lr/Y0;->c:Lo/n;

    iget-object v5, p1, Lr/Y0;->a:Lo/p0;

    invoke-interface {v5, v4, v9, v3}, Lo/p0;->g(Lo/r;Lo/r;Lo/r;)J

    move-result-wide v3

    :goto_2
    move-wide v10, v3

    goto :goto_3

    :cond_4
    iget-wide v3, p1, Lr/Y0;->b:J

    sub-long v3, v0, v3

    long-to-float v3, v3

    div-float/2addr v3, v5

    float-to-double v3, v3

    invoke-static {v3, v4}, LG2/a;->I(D)J

    move-result-wide v3

    goto :goto_2

    :goto_3
    iget-object v8, p1, Lr/Y0;->c:Lo/n;

    iget-object v3, p1, Lr/Y0;->a:Lo/p0;

    move-wide v4, v10

    move-object v6, v2

    move-object v7, v9

    invoke-interface/range {v3 .. v8}, Lo/p0;->f(JLo/r;Lo/r;Lo/r;)Lo/r;

    move-result-object v3

    check-cast v3, Lo/n;

    iget v12, v3, Lo/n;->a:F

    iget-object v8, p1, Lr/Y0;->c:Lo/n;

    iget-object v3, p1, Lr/Y0;->a:Lo/p0;

    move-wide v4, v10

    move-object v6, v2

    move-object v7, v9

    invoke-interface/range {v3 .. v8}, Lo/p0;->e(JLo/r;Lo/r;Lo/r;)Lo/r;

    move-result-object v2

    check-cast v2, Lo/n;

    iput-object v2, p1, Lr/Y0;->c:Lo/n;

    iput-wide v0, p1, Lr/Y0;->b:J

    iget v0, p1, Lr/Y0;->e:F

    sub-float/2addr v0, v12

    iput v12, p1, Lr/Y0;->e:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iget-object v0, p0, Lr/X0;->h:Ljava/lang/Object;

    check-cast v0, LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
