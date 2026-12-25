.class public final LS0/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/H;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, LS0/h;->a:I

    iput-object p1, p0, LS0/h;->b:Ljava/lang/Object;

    iput-object p2, p0, LS0/h;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget v3, v0, LS0/h;->a:I

    packed-switch v3, :pswitch_data_0

    new-instance v3, Ljava/util/ArrayList;

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    move v6, v5

    :goto_0
    if-ge v6, v4, :cond_1

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ls0/G;

    invoke-interface {v8}, Ls0/G;->j()Ljava/lang/Object;

    move-result-object v8

    instance-of v8, v8, Ly/H0;

    if-nez v8, :cond_0

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_1
    iget-object v4, v0, LS0/h;->c:Ljava/lang/Object;

    check-cast v4, LD2/a;

    invoke-interface {v4}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    const/4 v6, 0x0

    if-eqz v4, :cond_5

    new-instance v7, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v8

    move v9, v5

    :goto_1
    if-ge v9, v8, :cond_4

    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lb0/d;

    if-eqz v10, :cond_2

    new-instance v11, Lq2/i;

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ls0/G;

    invoke-virtual {v10}, Lb0/d;->c()F

    move-result v13

    float-to-double v13, v13

    invoke-static {v13, v14}, Ljava/lang/Math;->floor(D)D

    move-result-wide v13

    double-to-float v13, v13

    float-to-int v13, v13

    invoke-virtual {v10}, Lb0/d;->b()F

    move-result v14

    float-to-double v14, v14

    invoke-static {v14, v15}, Ljava/lang/Math;->floor(D)D

    move-result-wide v14

    double-to-float v14, v14

    float-to-int v14, v14

    const/4 v15, 0x5

    invoke-static {v13, v14, v15}, Lp3/l;->e(III)J

    move-result-wide v13

    invoke-interface {v12, v13, v14}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v12

    iget v13, v10, Lb0/d;->a:F

    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    move-result v13

    iget v10, v10, Lb0/d;->b:F

    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    move-result v10

    invoke-static {v13, v10}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v13

    new-instance v10, LP0/h;

    invoke-direct {v10, v13, v14}, LP0/h;-><init>(J)V

    invoke-direct {v11, v12, v10}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    move-object v11, v6

    :goto_2
    if-eqz v11, :cond_3

    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_4
    move-object v6, v7

    :cond_5
    new-instance v3, Ljava/util/ArrayList;

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v4

    :goto_3
    if-ge v5, v4, :cond_7

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ls0/G;

    invoke-interface {v8}, Ls0/G;->j()Ljava/lang/Object;

    move-result-object v8

    instance-of v8, v8, Ly/H0;

    if-eqz v8, :cond_6

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_6
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_7
    iget-object v2, v0, LS0/h;->b:Ljava/lang/Object;

    check-cast v2, LD2/a;

    invoke-static {v3, v2}, Ly/X;->l(Ljava/util/List;LD2/a;)Ljava/util/ArrayList;

    move-result-object v2

    invoke-static/range {p3 .. p4}, LP0/a;->h(J)I

    move-result v3

    invoke-static/range {p3 .. p4}, LP0/a;->g(J)I

    move-result v4

    new-instance v5, Lv/M;

    const/16 v7, 0xc

    invoke-direct {v5, v6, v2, v7}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    sget-object v2, Lr2/u;->d:Lr2/u;

    invoke-interface {v1, v3, v4, v2, v5}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v1

    return-object v1

    :pswitch_0
    iget-object v2, v0, LS0/h;->b:Ljava/lang/Object;

    check-cast v2, LS0/t;

    iget-object v3, v0, LS0/h;->c:Ljava/lang/Object;

    check-cast v3, LP0/k;

    invoke-virtual {v2, v3}, LS0/t;->setParentLayoutDirection(LP0/k;)V

    sget-object v2, LS0/e;->g:LS0/e;

    sget-object v3, Lr2/u;->d:Lr2/u;

    const/4 v4, 0x0

    invoke-interface {v1, v4, v4, v3, v2}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object v1

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
