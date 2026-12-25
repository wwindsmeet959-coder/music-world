.class public final LA/a;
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

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LA/r;Ly/J0;LJ0/w;Ly/b0;Lc0/p;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, LA/a;->e:I

    .line 1
    iput-object p1, p0, LA/a;->g:Ljava/lang/Object;

    iput-object p2, p0, LA/a;->h:Ljava/lang/Object;

    iput-object p3, p0, LA/a;->f:Ljava/lang/Object;

    iput-object p4, p0, LA/a;->i:Ljava/lang/Object;

    iput-object p5, p0, LA/a;->j:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p6, p0, LA/a;->e:I

    iput-object p1, p0, LA/a;->f:Ljava/lang/Object;

    iput-object p2, p0, LA/a;->g:Ljava/lang/Object;

    iput-object p3, p0, LA/a;->h:Ljava/lang/Object;

    iput-object p4, p0, LA/a;->i:Ljava/lang/Object;

    iput-object p5, p0, LA/a;->j:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    move-object/from16 v0, p0

    sget-object v1, Lq2/y;->a:Lq2/y;

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v5, 0x1

    iget-object v6, v0, LA/a;->j:Ljava/lang/Object;

    iget-object v7, v0, LA/a;->i:Ljava/lang/Object;

    iget-object v8, v0, LA/a;->h:Ljava/lang/Object;

    iget-object v9, v0, LA/a;->f:Ljava/lang/Object;

    iget-object v10, v0, LA/a;->g:Ljava/lang/Object;

    iget v11, v0, LA/a;->e:I

    packed-switch v11, :pswitch_data_0

    move-object/from16 v11, p1

    check-cast v11, Lu0/F;

    invoke-virtual {v11}, Lu0/F;->c()V

    check-cast v10, LA/r;

    iget-object v10, v10, LA/r;->b:LJ/f0;

    invoke-virtual {v10}, LJ/f0;->f()F

    move-result v10

    const/4 v12, 0x0

    cmpg-float v13, v10, v12

    if-nez v13, :cond_0

    goto/16 :goto_4

    :cond_0
    check-cast v9, LJ0/w;

    sget v13, LD0/I;->c:I

    const/16 v13, 0x20

    iget-wide v14, v9, LJ0/w;->b:J

    shr-long v13, v14, v13

    long-to-int v9, v13

    check-cast v8, Ly/J0;

    invoke-virtual {v8, v9}, Ly/J0;->a(I)I

    check-cast v7, Ly/b0;

    invoke-virtual {v7}, Ly/b0;->d()Ly/D0;

    move-result-object v7

    if-eqz v7, :cond_1

    iget-object v7, v7, Ly/D0;->a:LD0/G;

    invoke-virtual {v7, v9}, LD0/G;->c(I)Lb0/d;

    move-result-object v7

    goto :goto_0

    :cond_1
    new-instance v7, Lb0/d;

    invoke-direct {v7, v12, v12, v12, v12}, Lb0/d;-><init>(FFFF)V

    :goto_0
    sget v8, Ly/p0;->a:F

    invoke-virtual {v11, v8}, Lu0/F;->E(F)F

    move-result v8

    int-to-float v3, v3

    div-float v3, v8, v3

    iget v9, v7, Lb0/d;->a:F

    add-float/2addr v9, v3

    iget-object v11, v11, Lu0/F;->d:Le0/b;

    invoke-interface {v11}, Le0/d;->b()J

    move-result-wide v12

    invoke-static {v12, v13}, Lb0/f;->e(J)F

    move-result v12

    sub-float/2addr v12, v3

    invoke-static {v9, v12}, LE1/b;->z(FF)F

    move-result v9

    invoke-static {v9, v3}, LE1/b;->y(FF)F

    move-result v3

    iget v9, v7, Lb0/d;->b:F

    invoke-static {v3, v9}, La/a;->P(FF)J

    move-result-wide v13

    iget v7, v7, Lb0/d;->d:F

    invoke-static {v3, v7}, La/a;->P(FF)J

    move-result-wide v15

    iget-object v3, v11, Le0/b;->d:Le0/a;

    iget-object v12, v3, Le0/a;->c:Lc0/r;

    iget-object v3, v11, Le0/b;->g:LT2/I;

    if-nez v3, :cond_2

    invoke-static {}, Lc0/p;->g()LT2/I;

    move-result-object v3

    invoke-virtual {v3, v5}, LT2/I;->l(I)V

    iput-object v3, v11, Le0/b;->g:LT2/I;

    :cond_2
    check-cast v6, Lc0/p;

    if-eqz v6, :cond_3

    invoke-interface {v11}, Le0/d;->b()J

    move-result-wide v4

    invoke-virtual {v6, v10, v4, v5, v3}, Lc0/p;->l(FJLT2/I;)V

    goto :goto_1

    :cond_3
    iget-object v4, v3, LT2/I;->b:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Paint;

    invoke-virtual {v4}, Landroid/graphics/Paint;->getAlpha()I

    move-result v4

    int-to-float v4, v4

    const/high16 v5, 0x437f0000    # 255.0f

    div-float/2addr v4, v5

    cmpg-float v4, v4, v10

    if-nez v4, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v3, v10}, LT2/I;->c(F)V

    :goto_1
    iget-object v4, v3, LT2/I;->d:Ljava/lang/Object;

    check-cast v4, Lc0/l;

    const/4 v5, 0x0

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_5

    invoke-virtual {v3, v5}, LT2/I;->f(Lc0/l;)V

    :cond_5
    iget v4, v3, LT2/I;->a:I

    const/4 v5, 0x3

    invoke-static {v4, v5}, Lc0/p;->o(II)Z

    move-result v4

    if-nez v4, :cond_6

    invoke-virtual {v3, v5}, LT2/I;->d(I)V

    :cond_6
    iget-object v4, v3, LT2/I;->b:Ljava/lang/Object;

    check-cast v4, Landroid/graphics/Paint;

    invoke-virtual {v4}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v5

    cmpg-float v5, v5, v8

    if-nez v5, :cond_7

    goto :goto_2

    :cond_7
    invoke-virtual {v3, v8}, LT2/I;->k(F)V

    :goto_2
    invoke-virtual {v4}, Landroid/graphics/Paint;->getStrokeMiter()F

    move-result v5

    const/high16 v6, 0x40800000    # 4.0f

    cmpg-float v5, v5, v6

    if-nez v5, :cond_8

    goto :goto_3

    :cond_8
    iget-object v5, v3, LT2/I;->b:Ljava/lang/Object;

    check-cast v5, Landroid/graphics/Paint;

    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    :goto_3
    invoke-virtual {v3}, LT2/I;->a()I

    move-result v5

    invoke-static {v5, v2}, Lc0/p;->r(II)Z

    move-result v5

    if-nez v5, :cond_9

    invoke-virtual {v3, v2}, LT2/I;->i(I)V

    :cond_9
    invoke-virtual {v3}, LT2/I;->b()I

    move-result v5

    invoke-static {v5, v2}, Lc0/p;->s(II)Z

    move-result v5

    if-nez v5, :cond_a

    invoke-virtual {v3, v2}, LT2/I;->j(I)V

    :cond_a
    const/4 v5, 0x0

    invoke-static {v5, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_b

    iget-object v2, v3, LT2/I;->b:Ljava/lang/Object;

    check-cast v2, Landroid/graphics/Paint;

    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    :cond_b
    invoke-virtual {v4}, Landroid/graphics/Paint;->isFilterBitmap()Z

    move-result v2

    const/4 v4, 0x1

    invoke-static {v2, v4}, Lc0/p;->q(II)Z

    move-result v2

    if-nez v2, :cond_c

    invoke-virtual {v3, v4}, LT2/I;->g(I)V

    :cond_c
    move-object/from16 v17, v3

    invoke-interface/range {v12 .. v17}, Lc0/r;->v(JJLT2/I;)V

    :goto_4
    return-object v1

    :pswitch_0
    const/4 v5, 0x0

    move-object/from16 v1, p1

    check-cast v1, LJ/J;

    new-instance v1, LT/h;

    check-cast v6, LJ/c0;

    const/16 v2, 0x9

    invoke-direct {v1, v2, v6}, LT/h;-><init>(ILjava/lang/Object;)V

    check-cast v10, Lc/k;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "key"

    check-cast v8, Ljava/lang/String;

    invoke-static {v2, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v7, Ld1/S;

    iget-object v2, v10, Lc/k;->b:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    if-eqz v4, :cond_d

    goto :goto_5

    :cond_d
    sget-object v4, Lf/d;->e:Lf/d;

    new-instance v6, LM2/i;

    new-instance v11, LM2/o;

    const/4 v12, 0x1

    invoke-direct {v11, v12, v12}, LM2/o;-><init>(II)V

    invoke-direct {v6, v4, v11}, LM2/i;-><init>(LD2/a;LD2/c;)V

    new-instance v4, LM2/a;

    invoke-direct {v4, v6}, LM2/a;-><init>(LM2/j;)V

    invoke-virtual {v4}, LM2/a;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_e
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_13

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v11

    iget-object v12, v10, Lc/k;->a:Ljava/util/LinkedHashMap;

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-interface {v12, v11}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_e

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v12, v6, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v2, v8, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_5
    iget-object v2, v10, Lc/k;->e:Ljava/util/LinkedHashMap;

    new-instance v4, Lf/c;

    invoke-direct {v4, v1, v7}, Lf/c;-><init>(LT/h;Ld1/S;)V

    invoke-interface {v2, v8, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v10, Lc/k;->f:Ljava/util/LinkedHashMap;

    invoke-interface {v2, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    iget-object v1, v1, LT/h;->e:Ljava/lang/Object;

    check-cast v1, LJ/c0;

    if-eqz v4, :cond_f

    invoke-virtual {v2, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v2, v8}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LD2/c;

    invoke-interface {v2, v4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x22

    iget-object v6, v10, Lc/k;->g:Landroid/os/Bundle;

    if-lt v2, v4, :cond_10

    invoke-static {v8, v6}, LZ0/b;->a(Ljava/lang/String;Landroid/os/Bundle;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_7

    :cond_10
    invoke-virtual {v6, v8}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v2

    const-class v4, Lf/a;

    invoke-virtual {v4, v2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    move-object v4, v2

    goto :goto_6

    :cond_11
    move-object v4, v5

    :goto_6
    move-object v2, v4

    :goto_7
    check-cast v2, Lf/a;

    if-eqz v2, :cond_12

    invoke-virtual {v6, v8}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    iget v4, v2, Lf/a;->d:I

    iget-object v2, v2, Lf/a;->e:Landroid/content/Intent;

    invoke-virtual {v7, v2, v4}, Ld1/S;->n(Landroid/content/Intent;I)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD2/c;

    invoke-interface {v1, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_12
    new-instance v1, Lf/e;

    invoke-direct {v1, v10, v8, v7}, Lf/e;-><init>(Lc/k;Ljava/lang/String;Ld1/S;)V

    check-cast v9, Ld/a;

    iput-object v1, v9, Ld/a;->a:Lf/e;

    new-instance v1, LS0/b;

    invoke-direct {v1, v3, v9}, LS0/b;-><init>(ILjava/lang/Object;)V

    return-object v1

    :cond_13
    new-instance v1, Ljava/util/NoSuchElementException;

    const-string v2, "Sequence contains no element matching the predicate."

    invoke-direct {v1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LJ/J;

    check-cast v9, LS0/t;

    iget-object v1, v9, LS0/t;->r:Landroid/view/WindowManager$LayoutParams;

    iget-object v3, v9, LS0/t;->q:Landroid/view/WindowManager;

    invoke-interface {v3, v9, v1}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    check-cast v7, Ljava/lang/String;

    check-cast v6, LP0/k;

    check-cast v10, LD2/a;

    check-cast v8, LS0/x;

    invoke-virtual {v9, v10, v8, v7, v6}, LS0/t;->i(LD2/a;LS0/x;Ljava/lang/String;LP0/k;)V

    new-instance v1, LS0/b;

    invoke-direct {v1, v2, v9}, LS0/b;-><init>(ILjava/lang/Object;)V

    return-object v1

    :pswitch_2
    const/4 v5, 0x0

    move-object/from16 v2, p1

    check-cast v2, LA/H;

    check-cast v10, LA/h;

    iget-object v3, v10, LA/h;->a:LA/C;

    check-cast v9, LJ0/w;

    iput-object v9, v2, LA/H;->h:LJ0/w;

    check-cast v8, LJ0/m;

    iput-object v8, v2, LA/H;->i:LJ0/m;

    check-cast v7, LS/h;

    iput-object v7, v2, LA/H;->c:LE2/m;

    check-cast v6, Ly/A;

    iput-object v6, v2, LA/H;->d:LE2/m;

    if-eqz v3, :cond_14

    iget-object v4, v3, LA/C;->r:Ly/b0;

    goto :goto_8

    :cond_14
    move-object v4, v5

    :goto_8
    iput-object v4, v2, LA/H;->e:Ly/b0;

    if-eqz v3, :cond_15

    iget-object v4, v3, LA/C;->s:LC/X;

    goto :goto_9

    :cond_15
    move-object v4, v5

    :goto_9
    iput-object v4, v2, LA/H;->f:LC/X;

    if-eqz v3, :cond_16

    sget-object v4, Lv0/f0;->q:LJ/Y0;

    invoke-static {v3, v4}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lv0/N0;

    goto :goto_a

    :cond_16
    move-object v4, v5

    :goto_a
    iput-object v4, v2, LA/H;->g:Lv0/N0;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
