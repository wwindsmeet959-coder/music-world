.class public final Lh3/e;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lh3/e;->e:I

    iput-object p1, p0, Lh3/e;->f:Ljava/lang/Object;

    iput-object p2, p0, Lh3/e;->g:Ljava/lang/Object;

    iput-object p3, p0, Lh3/e;->h:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lw/i;Lu0/Z;LD2/a;)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, Lh3/e;->e:I

    .line 2
    iput-object p1, p0, Lh3/e;->f:Ljava/lang/Object;

    iput-object p2, p0, Lh3/e;->g:Ljava/lang/Object;

    check-cast p3, LE2/m;

    iput-object p3, p0, Lh3/e;->h:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 13

    const/4 v0, 0x0

    sget-object v1, Lq2/y;->a:Lq2/y;

    const/4 v2, 0x1

    iget-object v3, p0, Lh3/e;->f:Ljava/lang/Object;

    iget-object v4, p0, Lh3/e;->h:Ljava/lang/Object;

    iget-object v5, p0, Lh3/e;->g:Ljava/lang/Object;

    iget v6, p0, Lh3/e;->e:I

    packed-switch v6, :pswitch_data_0

    check-cast v5, LD0/e;

    iget-object v0, v5, LD0/e;->a:Ljava/lang/Object;

    check-cast v0, LD0/l;

    check-cast v4, Lv0/W;

    check-cast v3, Ly/G0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v2, v0, LD0/k;

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    check-cast v0, LD0/k;

    iget-object v0, v0, LD0/k;->a:Ljava/lang/String;

    invoke-virtual {v4, v0}, Lv0/W;->a(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    instance-of v2, v0, LD0/j;

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :catch_0
    :cond_1
    :goto_0
    return-object v1

    :pswitch_0
    check-cast v5, Lu0/Z;

    check-cast v4, LE2/m;

    check-cast v3, Lw/i;

    invoke-static {v3, v5, v4}, Lw/i;->I0(Lw/i;Lu0/Z;LD2/a;)Lb0/d;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v1, v3, Lw/i;->q:Lr/k;

    iget-wide v2, v1, Lr/k;->y:J

    const-wide/16 v4, 0x0

    invoke-static {v2, v3, v4, v5}, LP0/j;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_2

    iget-wide v2, v1, Lr/k;->y:J

    invoke-virtual {v1, v0, v2, v3}, Lr/k;->M0(Lb0/d;J)J

    move-result-wide v1

    const-wide v3, -0x7fffffff80000000L    # -1.0609978955E-314

    xor-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Lb0/d;->h(J)Lb0/d;

    move-result-object v0

    goto :goto_1

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Expected BringIntoViewRequester to not be used before parents are placed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    const/4 v0, 0x0

    :goto_1
    return-object v0

    :pswitch_1
    check-cast v3, Lv0/a;

    check-cast v5, Lv0/w;

    invoke-virtual {v3, v5}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    check-cast v4, Landroidx/media3/extractor/metadata/id3/a;

    const-string v0, "listener"

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v3}, Lr2/x;->j(Landroid/view/View;)Lg1/a;

    move-result-object v0

    iget-object v0, v0, Lg1/a;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-object v1

    :pswitch_2
    sget-object v0, Lu0/Z;->H:Lc0/M;

    check-cast v5, Lc0/r;

    check-cast v4, Lf0/b;

    check-cast v3, Lu0/Z;

    invoke-virtual {v3, v5, v4}, Lu0/Z;->P0(Lc0/r;Lf0/b;)V

    return-object v1

    :pswitch_3
    check-cast v3, Lu0/I;

    iget-object v6, v3, Lu0/I;->z:Lu0/K;

    iput v0, v6, Lu0/K;->j:I

    iget-object v6, v6, Lu0/K;->a:Lu0/D;

    invoke-virtual {v6}, Lu0/D;->v()LL/d;

    move-result-object v6

    iget v7, v6, LL/d;->f:I

    const v8, 0x7fffffff

    if-lez v7, :cond_6

    iget-object v6, v6, LL/d;->d:[Ljava/lang/Object;

    move v9, v0

    :cond_4
    aget-object v10, v6, v9

    check-cast v10, Lu0/D;

    iget-object v10, v10, Lu0/D;->z:Lu0/K;

    iget-object v10, v10, Lu0/K;->s:Lu0/I;

    invoke-static {v10}, LE2/l;->b(Ljava/lang/Object;)V

    iget v11, v10, Lu0/I;->k:I

    iput v11, v10, Lu0/I;->j:I

    iput v8, v10, Lu0/I;->k:I

    iget v11, v10, Lu0/I;->l:I

    const/4 v12, 0x2

    if-ne v11, v12, :cond_5

    const/4 v11, 0x3

    iput v11, v10, Lu0/I;->l:I

    :cond_5
    add-int/2addr v9, v2

    if-lt v9, v7, :cond_4

    :cond_6
    iget-object v6, v3, Lu0/I;->z:Lu0/K;

    iget-object v7, v6, Lu0/K;->a:Lu0/D;

    invoke-virtual {v7}, Lu0/D;->v()LL/d;

    move-result-object v7

    iget v9, v7, LL/d;->f:I

    if-lez v9, :cond_8

    iget-object v7, v7, LL/d;->d:[Ljava/lang/Object;

    move v10, v0

    :cond_7
    aget-object v11, v7, v10

    check-cast v11, Lu0/D;

    iget-object v11, v11, Lu0/D;->z:Lu0/K;

    iget-object v11, v11, Lu0/K;->s:Lu0/I;

    invoke-static {v11}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v11, v11, Lu0/I;->s:Lu0/E;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/2addr v10, v2

    if-lt v10, v9, :cond_7

    :cond_8
    invoke-virtual {v3}, Lu0/I;->v()Lu0/t;

    move-result-object v7

    iget-object v7, v7, Lu0/t;->N:Lu0/s;

    check-cast v4, Lu0/K;

    if-eqz v7, :cond_a

    iget-boolean v7, v7, Lu0/N;->k:Z

    iget-object v9, v4, Lu0/K;->a:Lu0/D;

    invoke-virtual {v9}, Lu0/D;->n()Ljava/util/List;

    move-result-object v9

    check-cast v9, LL/a;

    iget-object v10, v9, LL/a;->d:LL/d;

    iget v10, v10, LL/d;->f:I

    move v11, v0

    :goto_2
    if-ge v11, v10, :cond_a

    invoke-virtual {v9, v11}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lu0/D;

    iget-object v12, v12, Lu0/D;->y:LJ/t;

    iget-object v12, v12, LJ/t;->d:Ljava/lang/Object;

    check-cast v12, Lu0/Z;

    invoke-virtual {v12}, Lu0/Z;->T0()Lu0/O;

    move-result-object v12

    if-nez v12, :cond_9

    goto :goto_3

    :cond_9
    iput-boolean v7, v12, Lu0/N;->k:Z

    :goto_3
    add-int/2addr v11, v2

    goto :goto_2

    :cond_a
    check-cast v5, Lu0/s;

    invoke-virtual {v5}, Lu0/O;->E0()Ls0/I;

    move-result-object v5

    invoke-interface {v5}, Ls0/I;->m()V

    invoke-virtual {v3}, Lu0/I;->v()Lu0/t;

    move-result-object v3

    iget-object v3, v3, Lu0/t;->N:Lu0/s;

    if-eqz v3, :cond_c

    iget-object v3, v4, Lu0/K;->a:Lu0/D;

    invoke-virtual {v3}, Lu0/D;->n()Ljava/util/List;

    move-result-object v3

    check-cast v3, LL/a;

    iget-object v4, v3, LL/a;->d:LL/d;

    iget v4, v4, LL/d;->f:I

    move v5, v0

    :goto_4
    if-ge v5, v4, :cond_c

    invoke-virtual {v3, v5}, LL/a;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lu0/D;

    iget-object v7, v7, Lu0/D;->y:LJ/t;

    iget-object v7, v7, LJ/t;->d:Ljava/lang/Object;

    check-cast v7, Lu0/Z;

    invoke-virtual {v7}, Lu0/Z;->T0()Lu0/O;

    move-result-object v7

    if-nez v7, :cond_b

    goto :goto_5

    :cond_b
    iput-boolean v0, v7, Lu0/N;->k:Z

    :goto_5
    add-int/2addr v5, v2

    goto :goto_4

    :cond_c
    iget-object v3, v6, Lu0/K;->a:Lu0/D;

    invoke-virtual {v3}, Lu0/D;->v()LL/d;

    move-result-object v4

    iget v5, v4, LL/d;->f:I

    if-lez v5, :cond_f

    iget-object v4, v4, LL/d;->d:[Ljava/lang/Object;

    move v6, v0

    :cond_d
    aget-object v7, v4, v6

    check-cast v7, Lu0/D;

    iget-object v7, v7, Lu0/D;->z:Lu0/K;

    iget-object v7, v7, Lu0/K;->s:Lu0/I;

    invoke-static {v7}, LE2/l;->b(Ljava/lang/Object;)V

    iget v9, v7, Lu0/I;->j:I

    iget v10, v7, Lu0/I;->k:I

    if-eq v9, v10, :cond_e

    if-ne v10, v8, :cond_e

    invoke-virtual {v7}, Lu0/I;->y0()V

    :cond_e
    add-int/2addr v6, v2

    if-lt v6, v5, :cond_d

    :cond_f
    invoke-virtual {v3}, Lu0/D;->v()LL/d;

    move-result-object v3

    iget v4, v3, LL/d;->f:I

    if-lez v4, :cond_11

    iget-object v3, v3, LL/d;->d:[Ljava/lang/Object;

    move v5, v0

    :cond_10
    aget-object v6, v3, v5

    check-cast v6, Lu0/D;

    iget-object v6, v6, Lu0/D;->z:Lu0/K;

    iget-object v6, v6, Lu0/K;->s:Lu0/I;

    invoke-static {v6}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v6, v6, Lu0/I;->s:Lu0/E;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-boolean v0, v6, Lu0/E;->c:Z

    add-int/2addr v5, v2

    if-lt v5, v4, :cond_10

    :cond_11
    return-object v1

    :pswitch_4
    check-cast v3, LJ/G;

    invoke-virtual {v3}, LJ/G;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lu/g;

    new-instance v1, LC/l;

    check-cast v5, Lu/w;

    iget-object v2, v5, Lu/w;->d:LF/F;

    iget-object v2, v2, LF/F;->e:Ljava/lang/Object;

    check-cast v2, Lv/z;

    invoke-virtual {v2}, Lv/z;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LK2/d;

    invoke-direct {v1, v2, v0}, LC/l;-><init>(LK2/d;Lu/g;)V

    new-instance v2, Lu/i;

    check-cast v4, Lu/c;

    invoke-direct {v2, v5, v0, v4, v1}, Lu/i;-><init>(Lu/w;Lu/g;Lu/c;LC/l;)V

    return-object v2

    :pswitch_5
    check-cast v3, Lr/k;

    iget-object v6, v3, Lr/k;->u:Lo0/h;

    :goto_6
    iget-object v7, v6, Lo0/h;->a:LL/d;

    invoke-virtual {v7}, LL/d;->m()Z

    move-result v7

    if-eqz v7, :cond_14

    iget-object v7, v6, Lo0/h;->a:LL/d;

    invoke-virtual {v7}, LL/d;->l()Z

    move-result v8

    if-nez v8, :cond_13

    iget v8, v7, LL/d;->f:I

    sub-int/2addr v8, v2

    iget-object v9, v7, LL/d;->d:[Ljava/lang/Object;

    aget-object v8, v9, v8

    check-cast v8, Lr/h;

    iget-object v8, v8, Lr/h;->a:Lw/e;

    invoke-virtual {v8}, Lw/e;->a()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lb0/d;

    if-nez v8, :cond_12

    move v8, v2

    goto :goto_7

    :cond_12
    iget-wide v9, v3, Lr/k;->y:J

    invoke-virtual {v3, v8, v9, v10}, Lr/k;->K0(Lb0/d;J)Z

    move-result v8

    :goto_7
    if-eqz v8, :cond_14

    iget v8, v7, LL/d;->f:I

    sub-int/2addr v8, v2

    invoke-virtual {v7, v8}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lr/h;

    iget-object v7, v7, Lr/h;->b:LQ2/h;

    invoke-virtual {v7, v1}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    goto :goto_6

    :cond_13
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "MutableVector is empty."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_14
    iget-boolean v6, v3, Lr/k;->x:Z

    if-eqz v6, :cond_16

    invoke-virtual {v3}, Lr/k;->J0()Lb0/d;

    move-result-object v6

    if-eqz v6, :cond_15

    iget-wide v7, v3, Lr/k;->y:J

    invoke-virtual {v3, v6, v7, v8}, Lr/k;->K0(Lb0/d;J)Z

    move-result v6

    if-ne v6, v2, :cond_15

    goto :goto_8

    :cond_15
    move v2, v0

    :goto_8
    if-eqz v2, :cond_16

    iput-boolean v0, v3, Lr/k;->x:Z

    :cond_16
    check-cast v4, Lr/d;

    invoke-static {v3, v4}, Lr/k;->I0(Lr/k;Lr/d;)F

    move-result v0

    check-cast v5, Lr/Y0;

    iput v0, v5, Lr/Y0;->e:F

    return-object v1

    :pswitch_6
    check-cast v5, Lp/p;

    iget-object v0, v5, Lp/p;->t:Lc0/P;

    check-cast v4, Lu0/F;

    iget-object v2, v4, Lu0/F;->d:Le0/b;

    invoke-interface {v2}, Le0/d;->b()J

    move-result-wide v5

    invoke-virtual {v4}, Lu0/F;->getLayoutDirection()LP0/k;

    move-result-object v2

    invoke-interface {v0, v5, v6, v2, v4}, Lc0/P;->c(JLP0/k;LP0/b;)Lc0/H;

    move-result-object v0

    check-cast v3, LE2/w;

    iput-object v0, v3, LE2/w;->d:Ljava/lang/Object;

    return-object v1

    :pswitch_7
    check-cast v3, Lh3/f;

    iget-object v0, v3, Lh3/f;->b:Ld1/S;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v5, Lh3/l;

    invoke-virtual {v5}, Lh3/l;->a()Ljava/util/List;

    move-result-object v1

    check-cast v4, Lh3/a;

    iget-object v2, v4, Lh3/a;->h:Lh3/o;

    iget-object v2, v2, Lh3/o;->d:Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, Ld1/S;->f(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :pswitch_8
    check-cast v3, Lh3/f;

    iget-object v0, v3, Lh3/f;->b:Ld1/S;

    check-cast v5, Ljava/util/List;

    if-eqz v0, :cond_17

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v0, v4, v5}, Ld1/S;->f(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;

    move-result-object v5

    :cond_17
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v5, v1}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/security/cert/Certificate;

    const-string v3, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {v3, v2}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v2, Ljava/security/cert/X509Certificate;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_18
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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
.end method
