.class public final LA/w;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, LA/w;->e:I

    iput-object p1, p0, LA/w;->f:Ljava/lang/Object;

    iput-object p2, p0, LA/w;->g:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method private final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Throwable;

    iget-object p1, p0, LA/w;->f:Ljava/lang/Object;

    check-cast p1, LI1/c;

    iget-object v0, p1, LI1/c;->b:Ljava/lang/Object;

    iget-object v1, p0, LA/w;->g:Ljava/lang/Object;

    check-cast v1, LQ2/h;

    monitor-enter v0

    :try_start_0
    iget-object p1, p1, LI1/c;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method private final e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Ljava/lang/Throwable;

    iget-object v0, p0, LA/w;->f:Ljava/lang/Object;

    check-cast v0, LJ/z0;

    iget-object v1, v0, LJ/z0;->b:Ljava/lang/Object;

    iget-object v2, p0, LA/w;->g:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Throwable;

    monitor-enter v1

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    if-eqz p1, :cond_2

    :try_start_0
    instance-of v4, p1, Ljava/util/concurrent/CancellationException;

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v3

    :goto_0
    if-eqz p1, :cond_2

    invoke-static {v2, p1}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    move-object v2, v3

    :cond_2
    :goto_1
    iput-object v2, v0, LJ/z0;->d:Ljava/lang/Throwable;

    iget-object p1, v0, LJ/z0;->r:LT2/Q;

    sget-object v0, LJ/t0;->d:LJ/t0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v3, v0}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :goto_2
    monitor-exit v1

    throw p1
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const/4 v2, 0x3

    const/4 v3, 0x0

    const/4 v4, 0x4

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x1

    iget v9, v1, LA/w;->e:I

    packed-switch v9, :pswitch_data_0

    check-cast v0, LJ/J;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Lt/m0;

    iget v2, v0, Lt/m0;->s:I

    iget-object v3, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v3, Landroid/view/View;

    if-nez v2, :cond_1

    sget v2, Ld1/p;->a:I

    iget-object v2, v0, Lt/m0;->t:Lt/S;

    invoke-static {v3, v2}, Ld1/k;->b(Landroid/view/View;Ld1/e;)V

    invoke-virtual {v3}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v3}, Landroid/view/View;->requestApplyInsets()V

    :cond_0
    invoke-virtual {v3, v2}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    invoke-static {v3, v2}, Ld1/p;->a(Landroid/view/View;Lt/S;)V

    :cond_1
    iget v2, v0, Lt/m0;->s:I

    add-int/2addr v2, v8

    iput v2, v0, Lt/m0;->s:I

    new-instance v2, Lo/J;

    invoke-direct {v2, v0, v3, v4}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v2

    :pswitch_0
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Lr/Y0;

    iget v2, v0, Lr/Y0;->e:F

    iput v3, v0, Lr/Y0;->e:F

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, LD2/c;

    invoke-interface {v2, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1
    check-cast v0, Lr/s;

    iget-wide v6, v0, Lr/s;->a:J

    iget-object v0, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v0, Lr/w0;

    iget-object v0, v0, Lr/w0;->d:Lr/T;

    sget-object v2, Lr/T;->e:Lr/T;

    if-ne v0, v2, :cond_2

    invoke-static {v8, v6, v7, v3}, Lb0/c;->a(IJF)J

    move-result-wide v2

    goto :goto_0

    :cond_2
    invoke-static {v5, v6, v7, v3}, Lb0/c;->a(IJF)J

    move-result-wide v2

    :goto_0
    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Lr/t0;

    iget-object v0, v0, Lr/t0;->a:Lr/w0;

    iput v8, v0, Lr/w0;->g:I

    iget-object v4, v0, Lr/w0;->b:Lp/q0;

    if-eqz v4, :cond_4

    iget-object v5, v0, Lr/w0;->a:Lr/o0;

    invoke-interface {v5}, Lr/o0;->d()Z

    move-result v5

    if-nez v5, :cond_3

    iget-object v5, v0, Lr/w0;->a:Lr/o0;

    invoke-interface {v5}, Lr/o0;->a()Z

    move-result v5

    if-eqz v5, :cond_4

    :cond_3
    iget v5, v0, Lr/w0;->g:I

    iget-object v0, v0, Lr/w0;->j:LA/J;

    invoke-interface {v4, v2, v3, v5, v0}, Lp/q0;->e(JILA/J;)J

    goto :goto_1

    :cond_4
    iget-object v4, v0, Lr/w0;->h:Lr/X;

    invoke-static {v0, v4, v2, v3, v8}, Lr/w0;->a(Lr/w0;Lr/X;JI)J

    :goto_1
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_2
    check-cast v0, Lo0/s;

    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, Lp0/c;

    invoke-static {v2, v0}, Ld1/L;->b(Lp0/c;Lo0/s;)V

    sget-object v0, Lv0/f0;->q:LJ/Y0;

    iget-object v4, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v4, Lr/n0;

    invoke-static {v4, v0}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/N0;

    invoke-interface {v0}, Lv0/N0;->a()F

    move-result v0

    invoke-static {v0, v0}, LE1/b;->m(FF)J

    move-result-wide v8

    invoke-static {v8, v9}, LP0/o;->b(J)F

    move-result v0

    cmpl-float v0, v0, v3

    if-lez v0, :cond_8

    invoke-static {v8, v9}, LP0/o;->c(J)F

    move-result v0

    cmpl-float v0, v0, v3

    if-lez v0, :cond_8

    invoke-static {v8, v9}, LP0/o;->b(J)F

    move-result v0

    iget-object v5, v2, Lp0/c;->a:Lp0/b;

    invoke-virtual {v5, v0}, Lp0/b;->b(F)F

    move-result v0

    invoke-static {v8, v9}, LP0/o;->c(J)F

    move-result v7

    iget-object v8, v2, Lp0/c;->b:Lp0/b;

    invoke-virtual {v8, v7}, Lp0/b;->b(F)F

    move-result v7

    invoke-static {v0, v7}, LE1/b;->m(FF)J

    move-result-wide v9

    iget-object v0, v5, Lp0/b;->d:[Lp0/a;

    invoke-static {v0}, Lr2/k;->H([Ljava/lang/Object;)V

    iput v6, v5, Lp0/b;->e:I

    iget-object v0, v8, Lp0/b;->d:[Lp0/a;

    invoke-static {v0}, Lr2/k;->H([Ljava/lang/Object;)V

    iput v6, v8, Lp0/b;->e:I

    const-wide/16 v5, 0x0

    iput-wide v5, v2, Lp0/c;->c:J

    iget-object v0, v4, Lr/n0;->w:LS2/e;

    if-eqz v0, :cond_7

    new-instance v2, Lr/u;

    sget v4, Lr/P;->a:I

    invoke-static {v9, v10}, LP0/o;->b(J)F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-eqz v4, :cond_5

    move v4, v3

    goto :goto_2

    :cond_5
    invoke-static {v9, v10}, LP0/o;->b(J)F

    move-result v4

    :goto_2
    invoke-static {v9, v10}, LP0/o;->c(J)F

    move-result v5

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-eqz v5, :cond_6

    goto :goto_3

    :cond_6
    invoke-static {v9, v10}, LP0/o;->c(J)F

    move-result v3

    :goto_3
    invoke-static {v4, v3}, LE1/b;->m(FF)J

    move-result-wide v3

    invoke-direct {v2, v3, v4}, Lr/u;-><init>(J)V

    invoke-interface {v0, v2}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "maximumVelocity should be a positive value. You specified="

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v8, v9}, LP0/o;->f(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ld1/r;->r(Ljava/lang/String;)V

    throw v7

    :pswitch_3
    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Lo0/h;

    iget-object v0, v0, Lo0/h;->a:LL/d;

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, Lr/h;

    invoke-virtual {v0, v2}, LL/d;->n(Ljava/lang/Object;)Z

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_4
    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v0, Ls/h;

    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, Ls/i;

    invoke-virtual {v2, v0}, Ls/i;->b(Ls/h;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_5
    move-object v2, v0

    check-cast v2, Lu0/F;

    invoke-virtual {v2}, Lu0/F;->c()V

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lc0/i;

    const/4 v6, 0x0

    const/16 v7, 0x3c

    iget-object v0, v1, LA/w;->g:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lc0/p;

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Le0/d;->d0(Le0/d;Lc0/I;Lc0/p;FLe0/g;I)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_6
    move-object v2, v0

    check-cast v2, Lu0/F;

    invoke-virtual {v2}, Lu0/F;->c()V

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Lc0/E;

    iget-object v3, v0, Lc0/E;->a:Lc0/i;

    const/4 v6, 0x0

    const/16 v7, 0x3c

    iget-object v0, v1, LA/w;->g:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lc0/p;

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Le0/d;->d0(Le0/d;Lc0/I;Lc0/p;FLe0/g;I)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    check-cast v0, LJ/J;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Lo/h0;

    iget-object v3, v0, Lo/h0;->i:LT/t;

    iget-object v4, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v4, Lo/d0;

    invoke-virtual {v3, v4}, LT/t;->add(Ljava/lang/Object;)Z

    new-instance v3, Lo/J;

    invoke-direct {v3, v0, v4, v2}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v3

    :pswitch_8
    check-cast v0, LJ/J;

    new-instance v0, Lo/J;

    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, Lo/h0;

    iget-object v3, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v3, Lo/b0;

    invoke-direct {v0, v2, v3, v5}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v0

    :pswitch_9
    check-cast v0, LJ/J;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Lo/h0;

    iget-object v2, v0, Lo/h0;->j:LT/t;

    iget-object v3, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v3, Lo/h0;

    invoke-virtual {v2, v3}, LT/t;->add(Ljava/lang/Object;)Z

    new-instance v2, Lo/J;

    invoke-direct {v2, v0, v3, v8}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v2

    :pswitch_a
    check-cast v0, LJ/J;

    sget-object v0, LQ2/x;->g:LQ2/x;

    new-instance v2, Lo/f0;

    iget-object v3, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v3, Lo/h0;

    invoke-direct {v2, v3, v7}, Lo/f0;-><init>(Lo/h0;Lu2/d;)V

    iget-object v3, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v3, LV2/c;

    invoke-static {v3, v7, v0, v2, v8}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v0, Lo/g0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :pswitch_b
    check-cast v0, LJ/J;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Lo/H;

    iget-object v2, v0, Lo/H;->a:LL/d;

    iget-object v3, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v3, Lo/E;

    invoke-virtual {v2, v3}, LL/d;->c(Ljava/lang/Object;)V

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v4, v0, Lo/H;->b:LJ/j0;

    invoke-virtual {v4, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    new-instance v2, Lo/J;

    invoke-direct {v2, v0, v3, v6}, Lo/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v2

    :pswitch_c
    move-object v2, v0

    check-cast v2, Ljava/lang/Throwable;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, LA/J;

    invoke-virtual {v0, v2}, LA/J;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v1, LA/w;->g:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lh1/m;

    iget-object v0, v3, Lh1/m;->f:Ljava/lang/Object;

    check-cast v0, LS2/e;

    invoke-virtual {v0, v2, v6}, LS2/e;->i(Ljava/lang/Throwable;Z)Z

    :cond_9
    iget-object v0, v3, Lh1/m;->f:Ljava/lang/Object;

    check-cast v0, LS2/e;

    invoke-virtual {v0}, LS2/e;->g()Ljava/lang/Object;

    move-result-object v0

    instance-of v4, v0, LS2/k;

    if-nez v4, :cond_a

    goto :goto_4

    :cond_a
    move-object v0, v7

    :goto_4
    sget-object v4, Lq2/y;->a:Lq2/y;

    if-eqz v0, :cond_b

    sget-object v5, Lh1/L;->e:Lh1/L;

    invoke-virtual {v5, v0, v2}, Lh1/L;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v0, v4

    goto :goto_5

    :cond_b
    move-object v0, v7

    :goto_5
    if-nez v0, :cond_9

    return-object v4

    :pswitch_d
    check-cast v0, Ls0/P;

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, Lc0/Q;

    iget-object v2, v2, Lc0/Q;->H:LA/J;

    iget-object v3, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v3, Ls0/Q;

    invoke-static {v0, v3, v2}, Ls0/P;->h(Ls0/P;Ls0/Q;LD2/c;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_e
    check-cast v0, Ls0/P;

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, Lc0/n;

    iget-object v2, v2, Lc0/n;->q:LD2/c;

    iget-object v3, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v3, Ls0/Q;

    invoke-static {v0, v3, v2}, Ls0/P;->h(Ls0/P;Ls0/Q;LD2/c;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_f
    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, Landroid/os/CancellationSignal;

    invoke-virtual {v0}, Landroid/os/CancellationSignal;->cancel()V

    iget-object v0, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v0, LQ2/B;

    invoke-virtual {v0, v7}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_10
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v3, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    iget-object v3, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v3, LQ2/q;

    invoke-virtual {v3, v2, v0}, LQ2/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_11
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, LG1/c;

    invoke-virtual {v2, v0}, LG1/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_12
    check-cast v0, LJ/J;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, LS0/t;

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, LS0/w;

    invoke-virtual {v0, v2}, LS0/t;->setPositionProvider(LS0/w;)V

    invoke-virtual {v0}, LS0/t;->l()V

    new-instance v0, LS0/d;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0

    :pswitch_13
    check-cast v0, LJ0/i;

    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, LJ0/i;

    if-ne v2, v0, :cond_c

    const-string v2, " > "

    goto :goto_6

    :cond_c
    const-string v2, "   "

    :goto_6
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, LA/A;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v2, v0, LJ0/a;

    const/16 v4, 0x29

    const-string v5, ", newCursorPosition="

    if-eqz v2, :cond_d

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "CommitTextCommand(text.length="

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, LJ0/a;

    iget-object v6, v0, LJ0/a;->a:LD0/g;

    iget-object v6, v6, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, v0, LJ0/a;->b:I

    invoke-static {v2, v0, v4}, LB/j;->l(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_7

    :cond_d
    instance-of v2, v0, LJ0/u;

    if-eqz v2, :cond_e

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v6, "SetComposingTextCommand(text.length="

    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    check-cast v0, LJ0/u;

    iget-object v6, v0, LJ0/u;->a:LD0/g;

    iget-object v6, v6, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, v0, LJ0/u;->b:I

    invoke-static {v2, v0, v4}, LB/j;->l(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_e
    instance-of v2, v0, LJ0/t;

    if-eqz v2, :cond_f

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_f
    instance-of v2, v0, LJ0/g;

    if-eqz v2, :cond_10

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_10
    instance-of v2, v0, LJ0/h;

    if-eqz v2, :cond_11

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_11
    instance-of v2, v0, LJ0/v;

    if-eqz v2, :cond_12

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_12
    instance-of v2, v0, LJ0/k;

    if-eqz v2, :cond_13

    check-cast v0, LJ0/k;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "FinishComposingTextCommand()"

    goto :goto_7

    :cond_13
    instance-of v2, v0, LJ0/f;

    if-eqz v2, :cond_14

    check-cast v0, LJ0/f;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "DeleteAllCommand()"

    goto :goto_7

    :cond_14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v0

    invoke-virtual {v0}, LE2/f;->b()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_15

    const-string v0, "{anonymous EditCommand}"

    :cond_15
    const-string v2, "Unknown EditCommand: "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_7
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_14
    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, LJ/u;

    invoke-virtual {v2, v0}, LJ/u;->x(Ljava/lang/Object;)V

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, Ll/D;

    if-eqz v2, :cond_16

    invoke-virtual {v2, v0}, Ll/D;->a(Ljava/lang/Object;)Z

    :cond_16
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_15
    invoke-direct/range {p0 .. p1}, LA/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_16
    invoke-direct/range {p0 .. p1}, LA/w;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_17
    check-cast v0, Ljava/lang/Throwable;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, LJ/g;

    iget-object v2, v0, LJ/g;->e:Ljava/lang/Object;

    iget-object v3, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v3, LJ/f;

    monitor-enter v2

    :try_start_0
    iget-object v4, v0, LJ/g;->g:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v3, v0, LJ/g;->g:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_17

    iget-object v0, v0, LJ/g;->i:LJ/e;

    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_8

    :catchall_0
    move-exception v0

    goto :goto_9

    :cond_17
    :goto_8
    monitor-exit v2

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :goto_9
    monitor-exit v2

    throw v0

    :pswitch_18
    check-cast v0, LI0/M;

    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, LA/A;

    iget-object v3, v2, LA/A;->e:Ljava/lang/Object;

    check-cast v3, LI0/E;

    iget-object v4, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v4, LI0/J;

    monitor-enter v3

    :try_start_1
    invoke-interface {v0}, LI0/M;->b()Z

    move-result v5

    if-eqz v5, :cond_18

    iget-object v2, v2, LA/A;->f:Ljava/lang/Object;

    check-cast v2, LH0/b;

    invoke-virtual {v2, v4, v0}, LH0/b;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :catchall_1
    move-exception v0

    goto :goto_b

    :cond_18
    iget-object v0, v2, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LH0/b;

    invoke-virtual {v0, v4}, LH0/b;->c(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_a
    monitor-exit v3

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :goto_b
    monitor-exit v3

    throw v0

    :pswitch_19
    move-object v14, v0

    check-cast v14, LD2/c;

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, LI0/m;

    iget-object v2, v0, LI0/m;->d:LI0/r;

    iget-object v3, v1, LA/w;->g:Ljava/lang/Object;

    move-object v12, v3

    check-cast v12, LI0/J;

    iget-object v15, v0, LI0/m;->a:LI0/b;

    iget-object v0, v0, LI0/m;->f:LA/J;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v12, LI0/J;->a:LI0/l;

    instance-of v9, v3, LI0/o;

    if-nez v9, :cond_19

    move-object v0, v7

    goto/16 :goto_28

    :cond_19
    check-cast v3, LI0/o;

    iget-object v3, v3, LI0/o;->f:Ljava/util/List;

    iget-object v9, v12, LI0/J;->b:LI0/y;

    iget v10, v12, LI0/J;->c:I

    new-instance v11, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v13

    invoke-direct {v11, v13}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v13

    move v4, v6

    :goto_c
    if-ge v4, v13, :cond_1b

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, LI0/a;

    iget-object v6, v7, LI0/a;->b:LI0/y;

    invoke-static {v6, v9}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1a

    iget v6, v7, LI0/a;->c:I

    invoke-static {v6, v10}, LI0/s;->a(II)Z

    move-result v6

    if-eqz v6, :cond_1a

    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1a
    add-int/2addr v4, v8

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v7, 0x0

    goto :goto_c

    :cond_1b
    invoke-virtual {v11}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_1c

    goto/16 :goto_21

    :cond_1c
    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_d
    if-ge v6, v5, :cond_1e

    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v11, v7

    check-cast v11, LI0/a;

    iget v11, v11, LI0/a;->c:I

    invoke-static {v11, v10}, LI0/s;->a(II)Z

    move-result v11

    if-eqz v11, :cond_1d

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1d
    add-int/2addr v6, v8

    goto :goto_d

    :cond_1e
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_1f

    goto :goto_e

    :cond_1f
    move-object v3, v4

    :goto_e
    sget-object v4, LI0/y;->e:LI0/y;

    invoke-virtual {v9, v4}, LI0/y;->a(LI0/y;)I

    move-result v4

    iget v5, v9, LI0/y;->d:I

    if-gez v4, :cond_29

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    :goto_f
    if-ge v9, v4, :cond_25

    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LI0/a;

    iget-object v10, v10, LI0/a;->b:LI0/y;

    iget v11, v10, LI0/y;->d:I

    invoke-static {v11, v5}, LE2/l;->f(II)I

    move-result v11

    iget v13, v10, LI0/y;->d:I

    if-gez v11, :cond_21

    if-eqz v6, :cond_20

    iget v11, v6, LI0/y;->d:I

    invoke-static {v13, v11}, LE2/l;->f(II)I

    move-result v11

    if-lez v11, :cond_23

    :cond_20
    move-object v6, v10

    goto :goto_10

    :cond_21
    invoke-static {v13, v5}, LE2/l;->f(II)I

    move-result v11

    if-lez v11, :cond_24

    if-eqz v7, :cond_22

    iget v11, v7, LI0/y;->d:I

    invoke-static {v13, v11}, LE2/l;->f(II)I

    move-result v11

    if-gez v11, :cond_23

    :cond_22
    move-object v7, v10

    :cond_23
    :goto_10
    add-int/2addr v9, v8

    goto :goto_f

    :cond_24
    move-object v6, v10

    move-object v7, v6

    :cond_25
    if-nez v6, :cond_26

    move-object v6, v7

    :cond_26
    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    const/4 v7, 0x0

    :goto_11
    if-ge v7, v5, :cond_28

    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, LI0/a;

    iget-object v10, v10, LI0/a;->b:LI0/y;

    invoke-static {v10, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_27

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_27
    add-int/2addr v7, v8

    goto :goto_11

    :cond_28
    move-object v11, v4

    goto/16 :goto_21

    :cond_29
    sget-object v4, LI0/y;->f:LI0/y;

    invoke-virtual {v9, v4}, LI0/y;->a(LI0/y;)I

    move-result v6

    if-lez v6, :cond_32

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    :goto_12
    if-ge v9, v4, :cond_2f

    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LI0/a;

    iget-object v10, v10, LI0/a;->b:LI0/y;

    iget v11, v10, LI0/y;->d:I

    invoke-static {v11, v5}, LE2/l;->f(II)I

    move-result v11

    iget v13, v10, LI0/y;->d:I

    if-gez v11, :cond_2b

    if-eqz v6, :cond_2a

    iget v11, v6, LI0/y;->d:I

    invoke-static {v13, v11}, LE2/l;->f(II)I

    move-result v11

    if-lez v11, :cond_2d

    :cond_2a
    move-object v6, v10

    goto :goto_13

    :cond_2b
    invoke-static {v13, v5}, LE2/l;->f(II)I

    move-result v11

    if-lez v11, :cond_2e

    if-eqz v7, :cond_2c

    iget v11, v7, LI0/y;->d:I

    invoke-static {v13, v11}, LE2/l;->f(II)I

    move-result v11

    if-gez v11, :cond_2d

    :cond_2c
    move-object v7, v10

    :cond_2d
    :goto_13
    add-int/2addr v9, v8

    goto :goto_12

    :cond_2e
    move-object v6, v10

    move-object v7, v6

    :cond_2f
    if-nez v7, :cond_30

    goto :goto_14

    :cond_30
    move-object v6, v7

    :goto_14
    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    const/4 v7, 0x0

    :goto_15
    if-ge v7, v5, :cond_28

    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, LI0/a;

    iget-object v10, v10, LI0/a;->b:LI0/y;

    invoke-static {v10, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_31

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_31
    add-int/2addr v7, v8

    goto :goto_15

    :cond_32
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_16
    if-ge v10, v6, :cond_38

    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LI0/a;

    iget-object v11, v11, LI0/a;->b:LI0/y;

    iget v13, v11, LI0/y;->d:I

    iget v8, v4, LI0/y;->d:I

    invoke-static {v13, v8}, LE2/l;->f(II)I

    move-result v8

    if-gtz v8, :cond_34

    iget v8, v11, LI0/y;->d:I

    invoke-static {v8, v5}, LE2/l;->f(II)I

    move-result v8

    iget v13, v11, LI0/y;->d:I

    if-gez v8, :cond_35

    if-eqz v7, :cond_33

    iget v8, v7, LI0/y;->d:I

    invoke-static {v13, v8}, LE2/l;->f(II)I

    move-result v8

    if-lez v8, :cond_34

    :cond_33
    move-object v7, v11

    :cond_34
    :goto_17
    const/4 v8, 0x1

    goto :goto_18

    :cond_35
    invoke-static {v13, v5}, LE2/l;->f(II)I

    move-result v8

    if-lez v8, :cond_37

    if-eqz v9, :cond_36

    iget v8, v9, LI0/y;->d:I

    invoke-static {v13, v8}, LE2/l;->f(II)I

    move-result v8

    if-gez v8, :cond_34

    :cond_36
    move-object v9, v11

    goto :goto_17

    :cond_37
    move-object v7, v11

    move-object v9, v7

    goto :goto_19

    :goto_18
    add-int/2addr v10, v8

    goto :goto_16

    :cond_38
    :goto_19
    if-nez v9, :cond_39

    goto :goto_1a

    :cond_39
    move-object v7, v9

    :goto_1a
    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    const/4 v8, 0x0

    :goto_1b
    if-ge v8, v6, :cond_3b

    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, LI0/a;

    iget-object v10, v10, LI0/a;->b:LI0/y;

    invoke-static {v10, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_3a

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3a
    const/4 v9, 0x1

    add-int/2addr v8, v9

    goto :goto_1b

    :cond_3b
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_28

    sget-object v4, LI0/y;->f:LI0/y;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    :goto_1c
    if-ge v9, v6, :cond_42

    invoke-interface {v3, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LI0/a;

    iget-object v10, v10, LI0/a;->b:LI0/y;

    if-eqz v4, :cond_3c

    iget v11, v10, LI0/y;->d:I

    iget v13, v4, LI0/y;->d:I

    invoke-static {v11, v13}, LE2/l;->f(II)I

    move-result v11

    if-ltz v11, :cond_3e

    :cond_3c
    iget v11, v10, LI0/y;->d:I

    invoke-static {v11, v5}, LE2/l;->f(II)I

    move-result v11

    iget v13, v10, LI0/y;->d:I

    if-gez v11, :cond_3f

    if-eqz v7, :cond_3d

    iget v11, v7, LI0/y;->d:I

    invoke-static {v13, v11}, LE2/l;->f(II)I

    move-result v11

    if-lez v11, :cond_3e

    :cond_3d
    move-object v7, v10

    :cond_3e
    :goto_1d
    const/4 v10, 0x1

    goto :goto_1e

    :cond_3f
    invoke-static {v13, v5}, LE2/l;->f(II)I

    move-result v11

    if-lez v11, :cond_41

    if-eqz v8, :cond_40

    iget v11, v8, LI0/y;->d:I

    invoke-static {v13, v11}, LE2/l;->f(II)I

    move-result v11

    if-gez v11, :cond_3e

    :cond_40
    move-object v8, v10

    goto :goto_1d

    :goto_1e
    add-int/2addr v9, v10

    goto :goto_1c

    :cond_41
    move-object v7, v10

    move-object v8, v7

    :cond_42
    if-nez v8, :cond_43

    goto :goto_1f

    :cond_43
    move-object v7, v8

    :goto_1f
    new-instance v4, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    const/4 v6, 0x0

    :goto_20
    if-ge v6, v5, :cond_28

    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LI0/a;

    iget-object v9, v9, LI0/a;->b:LI0/y;

    invoke-static {v9, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_44

    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_44
    const/4 v8, 0x1

    add-int/2addr v6, v8

    goto :goto_20

    :goto_21
    iget-object v3, v2, LI0/r;->a:LI0/h;

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v4

    if-lez v4, :cond_49

    const/4 v4, 0x0

    invoke-interface {v11, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LI0/a;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v3, LI0/h;->g:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LI0/E;

    monitor-enter v5

    :try_start_2
    new-instance v0, LI0/g;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v0, v4}, LI0/g;-><init>(LI0/a;)V

    iget-object v6, v3, LI0/h;->e:Ljava/lang/Object;

    check-cast v6, LH0/b;

    invoke-virtual {v6, v0}, LH0/b;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LI0/f;

    if-nez v6, :cond_45

    iget-object v6, v3, LI0/h;->f:Ljava/lang/Object;

    check-cast v6, LH0/c;

    invoke-virtual {v6, v0}, LH0/c;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, LI0/f;

    goto :goto_22

    :catchall_2
    move-exception v0

    goto/16 :goto_26

    :cond_45
    :goto_22
    if-eqz v6, :cond_46

    iget-object v0, v6, LI0/f;->a:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    monitor-exit v5

    goto :goto_24

    :cond_46
    monitor-exit v5

    :try_start_3
    invoke-virtual {v15, v4}, LI0/b;->b(LI0/a;)Landroid/graphics/Typeface;

    move-result-object v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LI0/g;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {v5, v4}, LI0/g;-><init>(LI0/a;)V

    iget-object v6, v3, LI0/h;->g:Ljava/lang/Object;

    check-cast v6, LI0/E;

    monitor-enter v6

    if-nez v0, :cond_47

    :try_start_4
    iget-object v3, v3, LI0/h;->f:Ljava/lang/Object;

    check-cast v3, LH0/c;

    new-instance v7, LI0/f;

    const/4 v8, 0x0

    invoke-direct {v7, v8}, LI0/f;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v3, v5, v7}, LH0/c;->d(LI0/g;LI0/f;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LI0/f;

    goto :goto_23

    :catchall_3
    move-exception v0

    goto :goto_25

    :cond_47
    iget-object v3, v3, LI0/h;->e:Ljava/lang/Object;

    check-cast v3, LH0/b;

    new-instance v7, LI0/f;

    invoke-direct {v7, v0}, LI0/f;-><init>(Ljava/lang/Object;)V

    invoke-virtual {v3, v5, v7}, LH0/b;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LI0/f;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :goto_23
    monitor-exit v6

    :goto_24
    if-eqz v0, :cond_48

    iget v3, v12, LI0/J;->d:I

    iget-object v5, v12, LI0/J;->b:LI0/y;

    iget v6, v12, LI0/J;->c:I

    invoke-static {v3, v0, v4, v5, v6}, Landroid/support/v4/media/session/b;->Y(ILjava/lang/Object;LI0/a;LI0/y;I)Ljava/lang/Object;

    move-result-object v0

    new-instance v3, Lq2/i;

    const/4 v4, 0x0

    invoke-direct {v3, v4, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_27

    :cond_48
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unable to load font "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_25
    monitor-exit v6

    throw v0

    :catch_0
    move-exception v0

    move-object v2, v0

    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "Unable to load font "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :goto_26
    monitor-exit v5

    throw v0

    :cond_49
    invoke-virtual {v0, v12}, LA/J;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    new-instance v3, Lq2/i;

    const/4 v4, 0x0

    invoke-direct {v3, v4, v0}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_27
    iget-object v0, v3, Lq2/i;->d:Ljava/lang/Object;

    move-object v10, v0

    check-cast v10, Ljava/util/List;

    iget-object v11, v3, Lq2/i;->e:Ljava/lang/Object;

    if-nez v10, :cond_4a

    new-instance v0, LI0/L;

    const/4 v2, 0x1

    invoke-direct {v0, v11, v2}, LI0/L;-><init>(Ljava/lang/Object;Z)V

    goto :goto_28

    :cond_4a
    new-instance v0, LI0/e;

    iget-object v13, v2, LI0/r;->a:LI0/h;

    move-object v9, v0

    invoke-direct/range {v9 .. v15}, LI0/e;-><init>(Ljava/util/List;Ljava/lang/Object;LI0/J;LI0/h;LD2/c;LI0/b;)V

    iget-object v2, v2, LI0/r;->b:LV2/c;

    sget-object v3, LQ2/x;->g:LQ2/x;

    new-instance v4, LI0/p;

    const/4 v5, 0x0

    invoke-direct {v4, v0, v5}, LI0/p;-><init>(LI0/e;Lu2/d;)V

    const/4 v6, 0x1

    invoke-static {v2, v5, v3, v4, v6}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v2, LI0/K;

    invoke-direct {v2, v0}, LI0/K;-><init>(LI0/e;)V

    move-object v0, v2

    :goto_28
    if-nez v0, :cond_5a

    iget-object v0, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v0, LI0/m;

    iget-object v0, v0, LI0/m;->e:LA/G;

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, LI0/J;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v2, LI0/J;->a:LI0/l;

    if-nez v3, :cond_4b

    const/4 v4, 0x1

    goto :goto_29

    :cond_4b
    instance-of v4, v3, LI0/i;

    :goto_29
    iget-object v0, v0, LA/G;->e:Ljava/lang/Object;

    check-cast v0, LI0/E;

    iget v5, v2, LI0/J;->c:I

    iget-object v2, v2, LI0/J;->b:LI0/y;

    if-eqz v4, :cond_4c

    iget v0, v0, LI0/E;->d:I

    packed-switch v0, :pswitch_data_1

    const/4 v0, 0x0

    invoke-static {v0, v2, v5}, LI0/E;->k(Ljava/lang/String;LI0/y;I)Landroid/graphics/Typeface;

    move-result-object v0

    goto/16 :goto_2d

    :pswitch_1a
    const/4 v0, 0x0

    invoke-static {v0, v2, v5}, LI0/E;->j(Ljava/lang/String;LI0/y;I)Landroid/graphics/Typeface;

    move-result-object v0

    goto/16 :goto_2d

    :cond_4c
    instance-of v4, v3, LI0/A;

    if-eqz v4, :cond_58

    check-cast v3, LI0/A;

    iget v0, v0, LI0/E;->d:I

    packed-switch v0, :pswitch_data_2

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, v2, LI0/y;->d:I

    div-int/lit8 v0, v0, 0x64

    const-string v3, "sans-serif"

    const/4 v4, 0x2

    if-ltz v0, :cond_4d

    if-ge v0, v4, :cond_4d

    const-string v0, "sans-serif-thin"

    goto :goto_2b

    :cond_4d
    if-gt v4, v0, :cond_4e

    const/4 v4, 0x4

    if-ge v0, v4, :cond_4f

    const-string v0, "sans-serif-light"

    goto :goto_2b

    :cond_4e
    const/4 v4, 0x4

    :cond_4f
    if-ne v0, v4, :cond_50

    goto :goto_2a

    :cond_50
    const/4 v4, 0x5

    if-ne v0, v4, :cond_51

    const-string v0, "sans-serif-medium"

    goto :goto_2b

    :cond_51
    const/4 v4, 0x6

    const/16 v6, 0x8

    if-gt v4, v0, :cond_52

    if-ge v0, v6, :cond_52

    goto :goto_2a

    :cond_52
    if-gt v6, v0, :cond_53

    const/16 v4, 0xb

    if-ge v0, v4, :cond_53

    const-string v0, "sans-serif-black"

    goto :goto_2b

    :cond_53
    :goto_2a
    move-object v0, v3

    :goto_2b
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_54

    const/4 v7, 0x0

    goto :goto_2c

    :cond_54
    invoke-static {v0, v2, v5}, LI0/E;->k(Ljava/lang/String;LI0/y;I)Landroid/graphics/Typeface;

    move-result-object v0

    sget-object v4, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    invoke-static {v2, v5}, LG2/a;->v(LI0/y;I)I

    move-result v6

    invoke-static {v4, v6}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object v4

    invoke-static {v0, v4}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_55

    const/4 v4, 0x0

    invoke-static {v4, v2, v5}, LI0/E;->k(Ljava/lang/String;LI0/y;I)Landroid/graphics/Typeface;

    move-result-object v6

    invoke-static {v0, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_56

    move-object v7, v0

    goto :goto_2c

    :cond_55
    const/4 v4, 0x0

    :cond_56
    move-object v7, v4

    :goto_2c
    if-nez v7, :cond_57

    invoke-static {v3, v2, v5}, LI0/E;->k(Ljava/lang/String;LI0/y;I)Landroid/graphics/Typeface;

    move-result-object v7

    :cond_57
    move-object v0, v7

    goto :goto_2d

    :pswitch_1b
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "sans-serif"

    invoke-static {v0, v2, v5}, LI0/E;->j(Ljava/lang/String;LI0/y;I)Landroid/graphics/Typeface;

    move-result-object v0

    :goto_2d
    new-instance v7, LI0/L;

    const/4 v2, 0x1

    invoke-direct {v7, v0, v2}, LI0/L;-><init>(Ljava/lang/Object;Z)V

    goto :goto_2e

    :cond_58
    const/4 v4, 0x0

    move-object v7, v4

    :goto_2e
    if-eqz v7, :cond_59

    move-object v0, v7

    goto :goto_2f

    :cond_59
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Could not load font"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5a
    :goto_2f
    return-object v0

    :pswitch_1c
    check-cast v0, Lq/i;

    iget-object v3, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v3, LC/X;

    invoke-virtual {v3}, LC/X;->j()LJ0/w;

    move-result-object v4

    iget-wide v4, v4, LJ0/w;->b:J

    invoke-static {v4, v5}, LD0/I;->b(J)Z

    move-result v4

    iget-object v5, v3, LC/X;->j:LJ/j0;

    if-nez v4, :cond_5b

    invoke-virtual {v5}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    if-eqz v6, :cond_5b

    const/4 v6, 0x1

    goto :goto_30

    :cond_5b
    const/4 v6, 0x0

    :goto_30
    new-instance v7, Ly/r;

    const/4 v8, 0x1

    invoke-direct {v7, v8}, Ly/r;-><init>(I)V

    new-instance v9, LC/b0;

    iget-object v10, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v10, Lq/n;

    const/4 v11, 0x0

    invoke-direct {v9, v10, v3, v11}, LC/b0;-><init>(Lq/n;LC/X;I)V

    invoke-static {v0, v7, v6, v9}, Lq/i;->b(Lq/i;Ly/r;ZLD2/a;)V

    xor-int/2addr v4, v8

    new-instance v6, Ly/r;

    const/4 v7, 0x2

    invoke-direct {v6, v7}, Ly/r;-><init>(I)V

    new-instance v7, LC/b0;

    invoke-direct {v7, v10, v3, v8}, LC/b0;-><init>(Lq/n;LC/X;I)V

    invoke-static {v0, v6, v4, v7}, Lq/i;->b(Lq/i;Ly/r;ZLD2/a;)V

    invoke-virtual {v5}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_5d

    iget-object v4, v3, LC/X;->f:Lv0/c0;

    if-eqz v4, :cond_5d

    check-cast v4, Lv0/h;

    iget-object v4, v4, Lv0/h;->a:Landroid/content/ClipboardManager;

    invoke-virtual {v4}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    move-result-object v4

    if-eqz v4, :cond_5c

    const-string v5, "text/*"

    invoke-virtual {v4, v5}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v4

    :goto_31
    const/4 v5, 0x1

    goto :goto_32

    :cond_5c
    move v4, v11

    goto :goto_31

    :goto_32
    if-ne v4, v5, :cond_5d

    const/4 v8, 0x1

    goto :goto_33

    :cond_5d
    move v8, v11

    :goto_33
    new-instance v4, Ly/r;

    invoke-direct {v4, v2}, Ly/r;-><init>(I)V

    new-instance v5, LC/b0;

    const/4 v6, 0x2

    invoke-direct {v5, v10, v3, v6}, LC/b0;-><init>(Lq/n;LC/X;I)V

    invoke-static {v0, v4, v8, v5}, Lq/i;->b(Lq/i;Ly/r;ZLD2/a;)V

    invoke-virtual {v3}, LC/X;->j()LJ0/w;

    move-result-object v4

    iget-wide v4, v4, LJ0/w;->b:J

    invoke-static {v4, v5}, LD0/I;->c(J)I

    move-result v4

    invoke-virtual {v3}, LC/X;->j()LJ0/w;

    move-result-object v5

    iget-object v5, v5, LJ0/w;->a:LD0/g;

    iget-object v5, v5, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-eq v4, v5, :cond_5e

    const/4 v6, 0x1

    goto :goto_34

    :cond_5e
    move v6, v11

    :goto_34
    new-instance v4, Ly/r;

    const/4 v5, 0x4

    invoke-direct {v4, v5}, Ly/r;-><init>(I)V

    new-instance v5, LC/b0;

    invoke-direct {v5, v10, v3, v2}, LC/b0;-><init>(Lq/n;LC/X;I)V

    invoke-static {v0, v4, v6, v5}, Lq/i;->b(Lq/i;Ly/r;ZLD2/a;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1d
    move v11, v6

    check-cast v0, Lo0/s;

    iget-wide v4, v0, Lo0/s;->c:J

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    move-object v7, v2

    check-cast v7, LC/r;

    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, LA/G;

    iget-object v3, v2, LA/G;->e:Ljava/lang/Object;

    check-cast v3, LC/X;

    invoke-virtual {v3}, LC/X;->h()Z

    move-result v6

    if-eqz v6, :cond_61

    invoke-virtual {v3}, LC/X;->j()LJ0/w;

    move-result-object v6

    iget-object v6, v6, LJ0/w;->a:LD0/g;

    iget-object v6, v6, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_5f

    goto :goto_35

    :cond_5f
    iget-object v6, v3, LC/X;->d:Ly/b0;

    if-eqz v6, :cond_61

    invoke-virtual {v6}, Ly/b0;->d()Ly/D0;

    move-result-object v6

    if-nez v6, :cond_60

    goto :goto_35

    :cond_60
    invoke-virtual {v3}, LC/X;->j()LJ0/w;

    move-result-object v3

    const/4 v6, 0x0

    invoke-virtual/range {v2 .. v7}, LA/G;->C(LJ0/w;JZLC/r;)V

    const/4 v6, 0x1

    goto :goto_36

    :cond_61
    :goto_35
    move v6, v11

    :goto_36
    if-eqz v6, :cond_62

    invoke-virtual {v0}, Lo0/s;->a()V

    :cond_62
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_1e
    check-cast v0, LN2/i;

    iget-object v2, v1, LA/w;->f:Ljava/lang/Object;

    check-cast v2, LE2/u;

    iget v3, v2, LE2/u;->d:I

    const/4 v4, -0x1

    if-ne v3, v4, :cond_63

    invoke-virtual {v0}, LN2/i;->b()LK2/d;

    move-result-object v3

    iget v3, v3, LK2/b;->d:I

    iput v3, v2, LE2/u;->d:I

    :cond_63
    invoke-virtual {v0}, LN2/i;->b()LK2/d;

    move-result-object v0

    iget v0, v0, LK2/b;->e:I

    const/4 v2, 0x1

    add-int/2addr v0, v2

    iget-object v2, v1, LA/w;->g:Ljava/lang/Object;

    check-cast v2, LE2/u;

    iput v0, v2, LE2/u;->d:I

    const-string v0, ""

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1a
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_1b
    .end packed-switch
.end method
