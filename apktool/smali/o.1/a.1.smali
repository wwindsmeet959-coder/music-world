.class public final Lo/a;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, Lo/a;->e:I

    iput-object p1, p0, Lo/a;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo/a;->g:Ljava/lang/Object;

    iput-object p3, p0, Lo/a;->h:Ljava/lang/Object;

    iput-object p4, p0, Lo/a;->i:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, Lo/a;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LJ/J;

    iget-object p1, p0, Lo/a;->f:Ljava/lang/Object;

    check-cast p1, Ly/b0;

    invoke-virtual {p1}, Ly/b0;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, LE2/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LS/h;

    iget-object v2, p1, Ly/b0;->d:LA/A;

    iget-object v3, p1, Ly/b0;->t:Ly/A;

    const/16 v4, 0xc

    invoke-direct {v1, v2, v3, v0, v4}, LS/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v2, p0, Lo/a;->g:Ljava/lang/Object;

    check-cast v2, LJ0/x;

    iget-object v3, v2, LJ0/x;->a:LJ0/r;

    iget-object v4, p0, Lo/a;->h:Ljava/lang/Object;

    check-cast v4, LJ0/w;

    iget-object v5, p0, Lo/a;->i:Ljava/lang/Object;

    check-cast v5, LJ0/m;

    iget-object v6, p1, Ly/b0;->u:Ly/A;

    invoke-interface {v3, v4, v5, v1, v6}, LJ0/r;->g(LJ0/w;LJ0/m;LS/h;Ly/A;)V

    new-instance v1, LJ0/C;

    invoke-direct {v1, v2, v3}, LJ0/C;-><init>(LJ0/x;LJ0/r;)V

    iget-object v2, v2, LJ0/x;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iput-object v1, v0, LE2/w;->d:Ljava/lang/Object;

    iput-object v1, p1, Ly/b0;->e:LJ0/C;

    :cond_0
    new-instance p1, Ly/u;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    return-object p1

    :pswitch_0
    check-cast p1, LJ/J;

    new-instance p1, LI0/h;

    iget-object v0, p0, Lo/a;->g:Ljava/lang/Object;

    check-cast v0, Lv/v;

    iget-object v1, p0, Lo/a;->h:Ljava/lang/Object;

    check-cast v1, Ls0/Z;

    iget-object v2, p0, Lo/a;->i:Ljava/lang/Object;

    check-cast v2, Lv/S;

    const/16 v3, 0x12

    invoke-direct {p1, v0, v1, v2, v3}, LI0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object v0, p0, Lo/a;->f:Ljava/lang/Object;

    check-cast v0, Lv/E;

    iput-object p1, v0, Lv/E;->c:LI0/h;

    new-instance p1, LS0/b;

    const/4 v1, 0x5

    invoke-direct {p1, v1, v0}, LS0/b;-><init>(ILjava/lang/Object;)V

    return-object p1

    :pswitch_1
    check-cast p1, Lo/k;

    iget-object v0, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    iget-object v1, p0, Lo/a;->f:Ljava/lang/Object;

    check-cast v1, LE2/t;

    iget v2, v1, LE2/t;->d:F

    sub-float/2addr v0, v2

    iget-object v2, p0, Lo/a;->g:Ljava/lang/Object;

    check-cast v2, Lr/r0;

    invoke-virtual {v2, v0}, Lr/r0;->a(F)F

    move-result v2

    iget-object v3, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    iput v3, v1, LE2/t;->d:F

    iget-object v1, p1, Lo/k;->a:Lo/n0;

    iget-object v1, v1, Lo/n0;->b:LD2/c;

    iget-object v3, p1, Lo/k;->f:Lo/r;

    invoke-interface {v1, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget-object v3, p0, Lo/a;->h:Ljava/lang/Object;

    check-cast v3, LE2/t;

    iput v1, v3, LE2/t;->d:F

    sub-float/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    const/high16 v1, 0x3f000000    # 0.5f

    cmpl-float v0, v0, v1

    if-lez v0, :cond_1

    invoke-virtual {p1}, Lo/k;->a()V

    :cond_1
    iget-object p1, p0, Lo/a;->i:Ljava/lang/Object;

    check-cast p1, Lr/m;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_2
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p1, p0, Lo/a;->f:Ljava/lang/Object;

    check-cast p1, LJ/c0;

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJ/X0;

    if-eqz p1, :cond_2

    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    goto :goto_0

    :cond_2
    move-wide v2, v0

    :goto_0
    iget-object p1, p0, Lo/a;->g:Ljava/lang/Object;

    check-cast p1, Lo/H;

    iget-wide v4, p1, Lo/H;->c:J

    const-wide/high16 v6, -0x8000000000000000L

    cmp-long v4, v4, v6

    iget-object v5, p1, Lo/H;->a:LL/d;

    const/4 v6, 0x1

    iget-object v7, p0, Lo/a;->i:Ljava/lang/Object;

    check-cast v7, LQ2/w;

    const/4 v8, 0x0

    iget-object v9, p0, Lo/a;->h:Ljava/lang/Object;

    check-cast v9, LE2/t;

    if-eqz v4, :cond_3

    iget v4, v9, LE2/t;->d:F

    invoke-interface {v7}, LQ2/w;->n()Lu2/i;

    move-result-object v10

    invoke-static {v10}, Lo/e;->i(Lu2/i;)F

    move-result v10

    cmpg-float v4, v4, v10

    if-nez v4, :cond_3

    goto :goto_1

    :cond_3
    iput-wide v0, p1, Lo/H;->c:J

    iget v0, v5, LL/d;->f:I

    if-lez v0, :cond_5

    iget-object v1, v5, LL/d;->d:[Ljava/lang/Object;

    move v4, v8

    :cond_4
    aget-object v10, v1, v4

    check-cast v10, Lo/E;

    iput-boolean v6, v10, Lo/E;->i:Z

    add-int/lit8 v4, v4, 0x1

    if-lt v4, v0, :cond_4

    :cond_5
    invoke-interface {v7}, LQ2/w;->n()Lu2/i;

    move-result-object v0

    invoke-static {v0}, Lo/e;->i(Lu2/i;)F

    move-result v0

    iput v0, v9, LE2/t;->d:F

    :goto_1
    iget v0, v9, LE2/t;->d:F

    const/4 v1, 0x0

    cmpg-float v1, v0, v1

    if-nez v1, :cond_7

    iget p1, v5, LL/d;->f:I

    if-lez p1, :cond_d

    iget-object v0, v5, LL/d;->d:[Ljava/lang/Object;

    :cond_6
    aget-object v1, v0, v8

    check-cast v1, Lo/E;

    iget-object v2, v1, Lo/E;->g:Lo/Z;

    iget-object v2, v2, Lo/Z;->c:Ljava/lang/Object;

    iget-object v3, v1, Lo/E;->f:LJ/j0;

    invoke-virtual {v3, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iput-boolean v6, v1, Lo/E;->i:Z

    add-int/lit8 v8, v8, 0x1

    if-lt v8, p1, :cond_6

    goto :goto_3

    :cond_7
    iget-wide v9, p1, Lo/H;->c:J

    sub-long/2addr v2, v9

    long-to-float v1, v2

    div-float/2addr v1, v0

    float-to-long v0, v1

    iget v2, v5, LL/d;->f:I

    if-lez v2, :cond_c

    iget-object v3, v5, LL/d;->d:[Ljava/lang/Object;

    move v5, v6

    move v4, v8

    :cond_8
    aget-object v7, v3, v4

    check-cast v7, Lo/E;

    iget-boolean v9, v7, Lo/E;->h:Z

    if-nez v9, :cond_a

    iget-object v9, v7, Lo/E;->k:Lo/H;

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iget-object v9, v9, Lo/H;->b:LJ/j0;

    invoke-virtual {v9, v10}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-boolean v9, v7, Lo/E;->i:Z

    if-eqz v9, :cond_9

    iput-boolean v8, v7, Lo/E;->i:Z

    iput-wide v0, v7, Lo/E;->j:J

    :cond_9
    iget-wide v9, v7, Lo/E;->j:J

    sub-long v9, v0, v9

    iget-object v11, v7, Lo/E;->g:Lo/Z;

    invoke-virtual {v11, v9, v10}, Lo/Z;->b(J)Ljava/lang/Object;

    move-result-object v11

    iget-object v12, v7, Lo/E;->f:LJ/j0;

    invoke-virtual {v12, v11}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v11, v7, Lo/E;->g:Lo/Z;

    invoke-interface {v11, v9, v10}, Lo/i;->g(J)Z

    move-result v9

    iput-boolean v9, v7, Lo/E;->h:Z

    :cond_a
    iget-boolean v7, v7, Lo/E;->h:Z

    if-nez v7, :cond_b

    move v5, v8

    :cond_b
    add-int/lit8 v4, v4, 0x1

    if-lt v4, v2, :cond_8

    goto :goto_2

    :cond_c
    move v5, v6

    :goto_2
    xor-int/lit8 v0, v5, 0x1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object p1, p1, Lo/H;->d:LJ/j0;

    invoke-virtual {p1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    :cond_d
    :goto_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_3
    check-cast p1, Lo/k;

    iget-object v0, p0, Lo/a;->f:Ljava/lang/Object;

    check-cast v0, Lo/d;

    iget-object v1, v0, Lo/d;->c:Lo/m;

    invoke-static {p1, v1}, Lo/e;->n(Lo/k;Lo/m;)V

    iget-object v1, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v0, v2}, Lo/d;->a(Lo/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object v3, p0, Lo/a;->h:Ljava/lang/Object;

    check-cast v3, LD2/c;

    if-nez v1, :cond_f

    iget-object v1, v0, Lo/d;->c:Lo/m;

    iget-object v1, v1, Lo/m;->e:LJ/j0;

    invoke-virtual {v1, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v1, p0, Lo/a;->g:Ljava/lang/Object;

    check-cast v1, Lo/m;

    iget-object v1, v1, Lo/m;->e:LJ/j0;

    invoke-virtual {v1, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    if-eqz v3, :cond_e

    invoke-interface {v3, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_e
    invoke-virtual {p1}, Lo/k;->a()V

    iget-object p1, p0, Lo/a;->i:Ljava/lang/Object;

    check-cast p1, LE2/s;

    const/4 v0, 0x1

    iput-boolean v0, p1, LE2/s;->d:Z

    goto :goto_4

    :cond_f
    if-eqz v3, :cond_10

    invoke-interface {v3, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_10
    :goto_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
