.class public final LV1/Z0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/f;


# instance fields
.field public final synthetic d:Z

.field public final synthetic e:Lcom/ar/music/app/data/Track;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Z

.field public final synthetic j:Z

.field public final synthetic k:LV1/j4;

.field public final synthetic l:LV1/S2;


# direct methods
.method public constructor <init>(ZLcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLV1/j4;LV1/S2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LV1/Z0;->d:Z

    iput-object p2, p0, LV1/Z0;->e:Lcom/ar/music/app/data/Track;

    iput-object p3, p0, LV1/Z0;->f:Ljava/lang/String;

    iput-object p4, p0, LV1/Z0;->g:Ljava/lang/String;

    iput-object p5, p0, LV1/Z0;->h:Ljava/lang/String;

    iput-boolean p6, p0, LV1/Z0;->i:Z

    iput-boolean p7, p0, LV1/Z0;->j:Z

    iput-object p8, p0, LV1/Z0;->k:LV1/j4;

    iput-object p9, p0, LV1/Z0;->l:LV1/S2;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lt/r;

    move-object/from16 v13, p2

    check-cast v13, LJ/p;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    const-string v3, "$this$GlassPanel"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    and-int/lit8 v1, v2, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1

    invoke-virtual {v13}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v13}, LJ/p;->Q()V

    goto/16 :goto_3

    :cond_1
    :goto_0
    sget-object v1, LJ/l;->a:LJ/W;

    iget-object v14, v0, LV1/Z0;->g:Ljava/lang/String;

    iget-object v8, v0, LV1/Z0;->f:Ljava/lang/String;

    iget-object v15, v0, LV1/Z0;->e:Lcom/ar/music/app/data/Track;

    sget-object v12, LV/n;->a:LV/n;

    const/high16 v9, 0x3f800000    # 1.0f

    iget-boolean v2, v0, LV1/Z0;->d:Z

    const/4 v11, 0x0

    const/4 v10, 0x1

    if-eqz v2, :cond_7

    const v2, 0x1a97191

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    invoke-static {v12, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    sget-object v3, LV/b;->n:LV/h;

    sget-object v4, Lt/i;->a:Lt/g0;

    const/16 v5, 0x30

    invoke-static {v4, v3, v13, v5}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v3

    iget v4, v13, LJ/p;->P:I

    invoke-virtual {v13}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v13, v2}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v2

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v13}, LJ/p;->Z()V

    iget-boolean v7, v13, LJ/p;->O:Z

    if-eqz v7, :cond_2

    invoke-virtual {v13, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_1

    :cond_2
    invoke-virtual {v13}, LJ/p;->i0()V

    :goto_1
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v13, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v13, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v13, LJ/p;->O:Z

    if-nez v5, :cond_3

    invoke-virtual {v13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    :cond_3
    invoke-static {v4, v13, v4, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_4
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v13, v2}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v9}, Lt/f0;->c(F)LV/q;

    move-result-object v16

    sget v9, Lcom/ar/music/app/data/Track;->$stable:I

    const/high16 v2, 0x1200000

    or-int v17, v9, v2

    iget-object v5, v0, LV1/Z0;->h:Ljava/lang/String;

    iget-boolean v6, v0, LV1/Z0;->i:Z

    iget-boolean v7, v0, LV1/Z0;->j:Z

    iget-object v4, v0, LV1/Z0;->k:LV1/j4;

    iget-object v3, v0, LV1/Z0;->l:LV1/S2;

    move-object v2, v15

    move-object/from16 p1, v3

    move-object v3, v8

    move-object v8, v4

    move-object v4, v14

    move/from16 p2, v7

    move v0, v9

    move-object/from16 v9, p1

    move-object/from16 v10, v16

    move-object/from16 v16, v14

    move v14, v11

    move-object v11, v13

    move-object v14, v12

    move/from16 v12, v17

    invoke-static/range {v2 .. v12}, LE1/b;->e(Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLV1/j4;LV1/S2;LV/q;LJ/p;I)V

    const/16 v2, 0x1a

    int-to-float v2, v2

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v2

    invoke-static {v13, v2}, Lt/b;->b(LJ/p;LV/q;)V

    const/16 v2, 0x12c

    int-to-float v2, v2

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/a;->x(LV/q;F)LV/q;

    move-result-object v4

    const v2, 0x512b6214

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    move/from16 v2, p2

    invoke-virtual {v13, v2}, LJ/p;->h(Z)Z

    move-result v3

    move-object/from16 v5, p1

    invoke-virtual {v13, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v13, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_5

    if-ne v6, v1, :cond_6

    :cond_5
    new-instance v6, LV1/U0;

    const/4 v1, 0x2

    invoke-direct {v6, v2, v5, v15, v1}, LV1/U0;-><init>(ZLV1/S2;Ljava/lang/Object;I)V

    invoke-virtual {v13, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_6
    move-object v5, v6

    check-cast v5, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v13, v1}, LJ/p;->q(Z)V

    or-int/lit16 v7, v0, 0x180

    move-object v2, v15

    move-object/from16 v3, v16

    move-object v6, v13

    invoke-static/range {v2 .. v7}, LE1/b;->g(Lcom/ar/music/app/data/Track;Ljava/lang/String;LV/q;LD2/a;LJ/p;I)V

    const/4 v0, 0x1

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    const/4 v2, 0x0

    invoke-virtual {v13, v2}, LJ/p;->q(Z)V

    goto/16 :goto_3

    :cond_7
    move v0, v10

    move v2, v11

    move-object/from16 v16, v14

    move-object v14, v12

    const v3, 0x1afc269

    invoke-virtual {v13, v3}, LJ/p;->V(I)V

    invoke-static {v14, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    sget-object v4, Lt/i;->c:Lt/c;

    sget-object v5, LV/b;->p:LV/g;

    invoke-static {v4, v5, v13, v2}, Lt/u;->a(Lt/g;LV/g;LJ/p;I)Lt/w;

    move-result-object v4

    iget v2, v13, LJ/p;->P:I

    invoke-virtual {v13}, LJ/p;->n()LJ/n0;

    move-result-object v5

    invoke-static {v13, v3}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v3

    sget-object v6, Lu0/k;->c:Lu0/j;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, Lu0/j;->b:Lu0/i;

    invoke-virtual {v13}, LJ/p;->Z()V

    iget-boolean v7, v13, LJ/p;->O:Z

    if-eqz v7, :cond_8

    invoke-virtual {v13, v6}, LJ/p;->m(LD2/a;)V

    goto :goto_2

    :cond_8
    invoke-virtual {v13}, LJ/p;->i0()V

    :goto_2
    sget-object v6, Lu0/j;->f:Lu0/h;

    invoke-static {v6, v13, v4}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->e:Lu0/h;

    invoke-static {v4, v13, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v4, Lu0/j;->g:Lu0/h;

    iget-boolean v5, v13, LJ/p;->O:Z

    if-nez v5, :cond_9

    invoke-virtual {v13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v5, v6}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    :cond_9
    invoke-static {v2, v13, v2, v4}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v2, Lu0/j;->d:Lu0/h;

    invoke-static {v2, v13, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    invoke-static {v14, v9}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v2

    const/16 v3, 0x118

    int-to-float v3, v3

    invoke-static {v2, v3}, Landroidx/compose/foundation/layout/a;->j(LV/q;F)LV/q;

    move-result-object v4

    const v2, 0x512b7f94

    invoke-virtual {v13, v2}, LJ/p;->V(I)V

    move-object/from16 v12, p0

    iget-boolean v10, v12, LV1/Z0;->j:Z

    invoke-virtual {v13, v10}, LJ/p;->h(Z)Z

    move-result v2

    iget-object v11, v12, LV1/Z0;->l:LV1/S2;

    invoke-virtual {v13, v11}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v13, v15}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    invoke-virtual {v13}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_b

    if-ne v3, v1, :cond_c

    :cond_b
    new-instance v3, LV1/U0;

    const/4 v1, 0x3

    invoke-direct {v3, v10, v11, v15, v1}, LV1/U0;-><init>(ZLV1/S2;Ljava/lang/Object;I)V

    invoke-virtual {v13, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_c
    move-object v5, v3

    check-cast v5, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v13, v1}, LJ/p;->q(Z)V

    sget v1, Lcom/ar/music/app/data/Track;->$stable:I

    or-int/lit16 v7, v1, 0x180

    move-object v2, v15

    move-object/from16 v3, v16

    move-object v6, v13

    invoke-static/range {v2 .. v7}, LE1/b;->g(Lcom/ar/music/app/data/Track;Ljava/lang/String;LV/q;LD2/a;LJ/p;I)V

    const/16 v2, 0x12

    int-to-float v2, v2

    invoke-static {v14, v2, v13, v14, v9}, LB/j;->e(LV/n;FLJ/p;LV/n;F)LV/q;

    move-result-object v14

    const/high16 v2, 0x7200000

    or-int/2addr v1, v2

    iget-object v5, v12, LV1/Z0;->h:Ljava/lang/String;

    iget-boolean v6, v12, LV1/Z0;->i:Z

    iget-object v9, v12, LV1/Z0;->k:LV1/j4;

    move-object v2, v15

    move-object v3, v8

    move-object/from16 v4, v16

    move v7, v10

    move-object v8, v9

    move-object v9, v11

    move-object v10, v14

    move-object v11, v13

    move v12, v1

    invoke-static/range {v2 .. v12}, LE1/b;->e(Lcom/ar/music/app/data/Track;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLV1/j4;LV1/S2;LV/q;LJ/p;I)V

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    const/4 v0, 0x0

    invoke-virtual {v13, v0}, LJ/p;->q(Z)V

    :goto_3
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
