.class public final LC/c0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p3, p0, LC/c0;->e:I

    iput-object p1, p0, LC/c0;->f:Ljava/lang/Object;

    iput-object p2, p0, LC/c0;->g:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    const/4 v1, 0x3

    const/4 v2, 0x2

    const/16 v3, 0x8

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x1

    sget-object v9, Lq2/y;->a:Lq2/y;

    iget-object v10, v0, LC/c0;->g:Ljava/lang/Object;

    iget-object v11, v0, LC/c0;->f:Ljava/lang/Object;

    iget v12, v0, LC/c0;->e:I

    packed-switch v12, :pswitch_data_0

    check-cast v11, Ly/b0;

    check-cast v10, LJ0/m;

    iget v1, v10, LJ0/m;->e:I

    new-instance v2, LJ0/l;

    invoke-direct {v2, v1}, LJ0/l;-><init>(I)V

    iget-object v1, v11, Ly/b0;->u:Ly/A;

    invoke-virtual {v1, v2}, Ly/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v1

    :pswitch_0
    check-cast v11, Ly/G0;

    if-eqz v11, :cond_2

    iget-object v1, v11, Ly/G0;->d:LT/t;

    invoke-virtual {v1}, LT/t;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v11, Ly/G0;->c:LD0/g;

    goto :goto_1

    :cond_0
    new-instance v2, LD0/d;

    invoke-direct {v2}, LD0/d;-><init>()V

    iget-object v3, v11, Ly/G0;->a:LD0/g;

    invoke-virtual {v2, v3}, LD0/d;->b(LD0/g;)V

    new-instance v3, Ly/k0;

    invoke-direct {v3, v2}, Ly/k0;-><init>(LD0/d;)V

    invoke-virtual {v1}, LT/t;->size()I

    move-result v4

    const/4 v7, 0x0

    :goto_0
    if-ge v7, v4, :cond_1

    invoke-virtual {v1, v7}, LT/t;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD2/c;

    invoke-interface {v5, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    add-int/2addr v7, v8

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, LD0/d;->c()LD0/g;

    move-result-object v1

    :goto_1
    iput-object v1, v11, Ly/G0;->c:LD0/g;

    if-nez v1, :cond_3

    :cond_2
    move-object v1, v10

    check-cast v1, LD0/g;

    :cond_3
    return-object v1

    :pswitch_1
    check-cast v11, LJ0/w;

    check-cast v10, LJ/c0;

    invoke-interface {v10}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ0/w;

    iget-wide v1, v1, LJ0/w;->b:J

    iget-wide v3, v11, LJ0/w;->b:J

    invoke-static {v3, v4, v1, v2}, LD0/I;->a(JJ)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v10}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ0/w;

    iget-object v1, v1, LJ0/w;->c:LD0/I;

    iget-object v2, v11, LJ0/w;->c:LD0/I;

    invoke-static {v2, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    :cond_4
    invoke-interface {v10, v11}, LJ/c0;->setValue(Ljava/lang/Object;)V

    :cond_5
    return-object v9

    :pswitch_2
    check-cast v11, Lb0/d;

    if-nez v11, :cond_7

    check-cast v10, Lu0/Z;

    invoke-virtual {v10}, Lu0/Z;->V0()LV/p;

    move-result-object v1

    iget-boolean v1, v1, LV/p;->p:Z

    if-eqz v1, :cond_6

    goto :goto_2

    :cond_6
    move-object v10, v6

    :goto_2
    if-eqz v10, :cond_8

    iget-wide v1, v10, Ls0/Q;->f:J

    invoke-static {v1, v2}, Lp3/d;->R(J)J

    move-result-wide v1

    invoke-static {v4, v5, v1, v2}, Landroid/support/v4/media/session/b;->k(JJ)Lb0/d;

    move-result-object v6

    goto :goto_3

    :cond_7
    move-object v6, v11

    :cond_8
    :goto_3
    return-object v6

    :pswitch_3
    check-cast v11, Lv0/F0;

    iget-object v1, v11, Lv0/F0;->h:LB0/g;

    iget-object v2, v11, Lv0/F0;->i:LB0/g;

    iget-object v3, v11, Lv0/F0;->f:Ljava/lang/Float;

    iget-object v4, v11, Lv0/F0;->g:Ljava/lang/Float;

    const/4 v5, 0x0

    if-eqz v1, :cond_9

    if-eqz v3, :cond_9

    iget-object v6, v1, LB0/g;->a:LE2/m;

    invoke-interface {v6}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    sub-float/2addr v6, v3

    goto :goto_4

    :cond_9
    move v6, v5

    :goto_4
    if-eqz v2, :cond_a

    if-eqz v4, :cond_a

    iget-object v3, v2, LB0/g;->a:LE2/m;

    invoke-interface {v3}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    move-result v4

    sub-float/2addr v3, v4

    goto :goto_5

    :cond_a
    move v3, v5

    :goto_5
    cmpg-float v4, v6, v5

    if-nez v4, :cond_b

    cmpg-float v3, v3, v5

    if-nez v3, :cond_b

    goto :goto_6

    :cond_b
    iget v3, v11, Lv0/F0;->d:I

    check-cast v10, Lv0/D;

    invoke-virtual {v10, v3}, Lv0/D;->w(I)I

    move-result v3

    invoke-virtual {v10}, Lv0/D;->l()Ll/s;

    move-result-object v4

    iget v5, v10, Lv0/D;->n:I

    invoke-virtual {v4, v5}, Ll/s;->f(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lv0/H0;

    if-eqz v4, :cond_c

    :try_start_0
    iget-object v5, v10, Lv0/D;->o:Le1/d;

    if-eqz v5, :cond_c

    invoke-virtual {v10, v4}, Lv0/D;->c(Lv0/H0;)Landroid/graphics/Rect;

    move-result-object v4

    iget-object v5, v5, Le1/d;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v5, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_c
    iget-object v4, v10, Lv0/D;->d:Lv0/t;

    invoke-virtual {v4}, Landroid/view/View;->invalidate()V

    invoke-virtual {v10}, Lv0/D;->l()Ll/s;

    move-result-object v4

    invoke-virtual {v4, v3}, Ll/s;->f(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lv0/H0;

    if-eqz v4, :cond_f

    iget-object v4, v4, Lv0/H0;->a:LB0/n;

    if-eqz v4, :cond_f

    iget-object v4, v4, LB0/n;->c:Lu0/D;

    if-eqz v4, :cond_f

    if-eqz v1, :cond_d

    iget-object v5, v10, Lv0/D;->q:Ll/s;

    invoke-virtual {v5, v3, v1}, Ll/s;->i(ILjava/lang/Object;)V

    :cond_d
    if-eqz v2, :cond_e

    iget-object v5, v10, Lv0/D;->r:Ll/s;

    invoke-virtual {v5, v3, v2}, Ll/s;->i(ILjava/lang/Object;)V

    :cond_e
    invoke-virtual {v10, v4}, Lv0/D;->s(Lu0/D;)V

    :cond_f
    :goto_6
    if-eqz v1, :cond_10

    iget-object v1, v1, LB0/g;->a:LE2/m;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    iput-object v1, v11, Lv0/F0;->f:Ljava/lang/Float;

    :cond_10
    if-eqz v2, :cond_11

    iget-object v1, v2, LB0/g;->a:LE2/m;

    invoke-interface {v1}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    iput-object v1, v11, Lv0/F0;->g:Ljava/lang/Float;

    :cond_11
    return-object v9

    :pswitch_4
    check-cast v11, Lv0/t;

    check-cast v10, Landroid/view/KeyEvent;

    invoke-static {v11, v10}, Lv0/t;->a(Lv0/t;Landroid/view/KeyEvent;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    return-object v1

    :pswitch_5
    check-cast v11, Lu0/j0;

    iget-object v1, v11, Lu0/j0;->d:Ls0/I;

    invoke-interface {v1}, Ls0/I;->n()LD2/c;

    move-result-object v1

    if-eqz v1, :cond_12

    check-cast v10, Lu0/N;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lu0/M;

    invoke-direct {v2, v10}, Lu0/M;-><init>(Lu0/N;)V

    invoke-interface {v1, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_12
    return-object v9

    :pswitch_6
    check-cast v11, Lu0/K;

    invoke-virtual {v11}, Lu0/K;->a()Lu0/Z;

    move-result-object v1

    iget-object v1, v1, Lu0/Z;->q:Lu0/Z;

    if-eqz v1, :cond_13

    iget-object v1, v1, Lu0/N;->l:Ls0/E;

    if-nez v1, :cond_14

    :cond_13
    iget-object v1, v11, Lu0/K;->a:Lu0/D;

    invoke-static {v1}, Lu0/G;->a(Lu0/D;)Lu0/f0;

    move-result-object v1

    check-cast v1, Lv0/t;

    invoke-virtual {v1}, Lv0/t;->getPlacementScope()Ls0/P;

    move-result-object v1

    :cond_14
    check-cast v10, Lu0/J;

    iget-object v2, v10, Lu0/J;->C:LD2/c;

    if-nez v2, :cond_15

    invoke-virtual {v11}, Lu0/K;->a()Lu0/Z;

    move-result-object v2

    iget-wide v3, v10, Lu0/J;->D:J

    iget v5, v10, Lu0/J;->E:F

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v2}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v7, v2, Ls0/Q;->h:J

    invoke-static {v3, v4, v7, v8}, LP0/h;->c(JJ)J

    move-result-wide v3

    invoke-virtual {v2, v3, v4, v5, v6}, Ls0/Q;->q0(JFLD2/c;)V

    goto :goto_7

    :cond_15
    invoke-virtual {v11}, Lu0/K;->a()Lu0/Z;

    move-result-object v3

    iget-wide v4, v10, Lu0/J;->D:J

    iget v6, v10, Lu0/J;->E:F

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v3}, Ls0/P;->a(Ls0/P;Ls0/Q;)V

    iget-wide v7, v3, Ls0/Q;->h:J

    invoke-static {v4, v5, v7, v8}, LP0/h;->c(JJ)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5, v6, v2}, Ls0/Q;->q0(JFLD2/c;)V

    :goto_7
    return-object v9

    :pswitch_7
    check-cast v11, Lu0/D;

    iget-object v1, v11, Lu0/D;->y:LJ/t;

    iget-object v2, v1, LJ/t;->f:Ljava/lang/Object;

    check-cast v2, LV/p;

    iget v2, v2, LV/p;->g:I

    and-int/2addr v2, v3

    if-eqz v2, :cond_20

    iget-object v1, v1, LJ/t;->e:Ljava/lang/Object;

    check-cast v1, Lu0/n0;

    :goto_8
    if-eqz v1, :cond_20

    iget v2, v1, LV/p;->f:I

    and-int/2addr v2, v3

    if-eqz v2, :cond_1f

    move-object v2, v1

    move-object v4, v6

    :goto_9
    if-eqz v2, :cond_1f

    instance-of v5, v2, Lu0/m0;

    if-eqz v5, :cond_18

    check-cast v2, Lu0/m0;

    invoke-interface {v2}, Lu0/m0;->g0()Z

    move-result v5

    move-object v11, v10

    check-cast v11, LE2/w;

    if-eqz v5, :cond_16

    new-instance v5, LB0/i;

    invoke-direct {v5}, LB0/i;-><init>()V

    iput-object v5, v11, LE2/w;->d:Ljava/lang/Object;

    iput-boolean v8, v5, LB0/i;->f:Z

    :cond_16
    invoke-interface {v2}, Lu0/m0;->j0()Z

    move-result v5

    if-eqz v5, :cond_17

    iget-object v5, v11, LE2/w;->d:Ljava/lang/Object;

    check-cast v5, LB0/i;

    iput-boolean v8, v5, LB0/i;->e:Z

    :cond_17
    iget-object v5, v11, LE2/w;->d:Ljava/lang/Object;

    check-cast v5, LB0/i;

    invoke-interface {v2, v5}, Lu0/m0;->B(LB0/i;)V

    goto :goto_c

    :cond_18
    iget v5, v2, LV/p;->f:I

    and-int/2addr v5, v3

    if-eqz v5, :cond_1e

    instance-of v5, v2, Lu0/n;

    if-eqz v5, :cond_1e

    move-object v5, v2

    check-cast v5, Lu0/n;

    iget-object v5, v5, Lu0/n;->r:LV/p;

    const/4 v11, 0x0

    :goto_a
    if-eqz v5, :cond_1d

    iget v12, v5, LV/p;->f:I

    and-int/2addr v12, v3

    if-eqz v12, :cond_1c

    add-int/2addr v11, v8

    if-ne v11, v8, :cond_19

    move-object v2, v5

    goto :goto_b

    :cond_19
    if-nez v4, :cond_1a

    new-instance v4, LL/d;

    const/16 v12, 0x10

    new-array v12, v12, [LV/p;

    invoke-direct {v4, v12}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_1a
    if-eqz v2, :cond_1b

    invoke-virtual {v4, v2}, LL/d;->c(Ljava/lang/Object;)V

    move-object v2, v6

    :cond_1b
    invoke-virtual {v4, v5}, LL/d;->c(Ljava/lang/Object;)V

    :cond_1c
    :goto_b
    iget-object v5, v5, LV/p;->i:LV/p;

    goto :goto_a

    :cond_1d
    if-ne v11, v8, :cond_1e

    goto :goto_9

    :cond_1e
    :goto_c
    invoke-static {v4}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v2

    goto :goto_9

    :cond_1f
    iget-object v1, v1, LV/p;->h:LV/p;

    goto :goto_8

    :cond_20
    return-object v9

    :pswitch_8
    sget-object v1, Ls0/O;->a:LJ/z;

    check-cast v10, Lp/N;

    invoke-static {v10, v1}, Lu0/f;->i(Lu0/l;LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v11, LE2/w;

    iput-object v1, v11, LE2/w;->d:Ljava/lang/Object;

    return-object v9

    :pswitch_9
    check-cast v11, LS2/i;

    invoke-interface {v11, v10}, LS2/t;->l(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v9

    :pswitch_a
    check-cast v11, Landroid/content/Context;

    check-cast v10, Lk1/b;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, ".preferences_pb"

    const-string v2, "ar_music_prefs"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "fileName"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Ljava/io/File;

    invoke-virtual {v11}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v3

    const-string v4, "datastore/"

    invoke-virtual {v4, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v3, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    return-object v2

    :pswitch_b
    check-cast v10, La0/t;

    invoke-virtual {v10}, La0/t;->I0()La0/l;

    move-result-object v1

    check-cast v11, LE2/w;

    iput-object v1, v11, LE2/w;->d:Ljava/lang/Object;

    return-object v9

    :pswitch_c
    check-cast v11, LZ/c;

    iget-object v1, v11, LZ/c;->s:LD2/c;

    check-cast v10, LZ/d;

    invoke-interface {v1, v10}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v9

    :pswitch_d
    check-cast v11, Ll/D;

    iget-object v4, v11, Ll/D;->b:[Ljava/lang/Object;

    iget-object v5, v11, Ll/D;->a:[J

    array-length v6, v5

    sub-int/2addr v6, v2

    if-ltz v6, :cond_24

    const/4 v2, 0x0

    :goto_d
    aget-wide v11, v5, v2

    not-long v13, v11

    const/4 v15, 0x7

    shl-long/2addr v13, v15

    and-long/2addr v13, v11

    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v13, v15

    cmp-long v13, v13, v15

    if-eqz v13, :cond_23

    sub-int v13, v2, v6

    not-int v13, v13

    ushr-int/lit8 v13, v13, 0x1f

    rsub-int/lit8 v13, v13, 0x8

    const/4 v14, 0x0

    :goto_e
    if-ge v14, v13, :cond_22

    const-wide/16 v15, 0xff

    and-long/2addr v15, v11

    const-wide/16 v17, 0x80

    cmp-long v15, v15, v17

    if-gez v15, :cond_21

    shl-int/lit8 v15, v2, 0x3

    add-int/2addr v15, v14

    aget-object v15, v4, v15

    move-object v7, v10

    check-cast v7, LJ/u;

    invoke-virtual {v7, v15}, LJ/u;->x(Ljava/lang/Object;)V

    :cond_21
    shr-long/2addr v11, v3

    add-int/2addr v14, v8

    goto :goto_e

    :cond_22
    if-ne v13, v3, :cond_24

    :cond_23
    if-eq v2, v6, :cond_24

    add-int/2addr v2, v8

    goto :goto_d

    :cond_24
    return-object v9

    :pswitch_e
    check-cast v10, LJ/c0;

    invoke-interface {v10}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LP0/j;

    iget-wide v9, v3, LP0/j;->a:J

    check-cast v11, LC/X;

    invoke-virtual {v11}, LC/X;->g()Lb0/c;

    move-result-object v3

    const-wide v12, 0x7fc000007fc00000L    # 2.247117487993712E307

    if-eqz v3, :cond_2d

    iget-object v7, v11, LC/X;->d:Ly/b0;

    if-eqz v7, :cond_25

    iget-object v6, v7, Ly/b0;->a:Ly/l0;

    iget-object v6, v6, Ly/l0;->a:LD0/g;

    :cond_25
    if-eqz v6, :cond_2d

    iget-object v6, v6, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_26

    goto/16 :goto_12

    :cond_26
    iget-object v6, v11, LC/X;->o:LJ/j0;

    invoke-virtual {v6}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ly/O;

    const/4 v7, -0x1

    if-nez v6, :cond_27

    move v6, v7

    goto :goto_f

    :cond_27
    sget-object v14, LC/a0;->a:[I

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v6, v14, v6

    :goto_f
    if-eq v6, v7, :cond_2d

    const/16 v7, 0x20

    if-eq v6, v8, :cond_29

    if-eq v6, v2, :cond_29

    if-ne v6, v1, :cond_28

    invoke-virtual {v11}, LC/X;->j()LJ0/w;

    move-result-object v1

    iget-wide v14, v1, LJ0/w;->b:J

    sget v1, LD0/I;->c:I

    const-wide v17, 0xffffffffL

    and-long v14, v14, v17

    :goto_10
    long-to-int v1, v14

    goto :goto_11

    :cond_28
    new-instance v1, LB1/c;

    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    throw v1

    :cond_29
    invoke-virtual {v11}, LC/X;->j()LJ0/w;

    move-result-object v1

    iget-wide v14, v1, LJ0/w;->b:J

    sget v1, LD0/I;->c:I

    shr-long/2addr v14, v7

    goto :goto_10

    :goto_11
    iget-object v6, v11, LC/X;->d:Ly/b0;

    if-eqz v6, :cond_2d

    invoke-virtual {v6}, Ly/b0;->d()Ly/D0;

    move-result-object v6

    if-nez v6, :cond_2a

    goto :goto_12

    :cond_2a
    iget-object v8, v11, LC/X;->d:Ly/b0;

    if-eqz v8, :cond_2d

    iget-object v8, v8, Ly/b0;->a:Ly/l0;

    iget-object v8, v8, Ly/l0;->a:LD0/g;

    if-nez v8, :cond_2b

    goto :goto_12

    :cond_2b
    iget-object v11, v11, LC/X;->b:Ly/J0;

    invoke-virtual {v11, v1}, Ly/J0;->a(I)I

    iget-object v8, v8, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    const/4 v11, 0x0

    invoke-static {v1, v11, v8}, LE1/b;->C(III)I

    move-result v1

    iget-wide v14, v3, Lb0/c;->a:J

    invoke-virtual {v6, v14, v15}, Ly/D0;->d(J)J

    move-result-wide v14

    invoke-static {v14, v15}, Lb0/c;->d(J)F

    move-result v3

    iget-object v6, v6, Ly/D0;->a:LD0/G;

    invoke-virtual {v6, v1}, LD0/G;->e(I)I

    move-result v1

    invoke-virtual {v6, v1}, LD0/G;->f(I)F

    move-result v8

    invoke-virtual {v6, v1}, LD0/G;->g(I)F

    move-result v11

    invoke-static {v8, v11}, Ljava/lang/Math;->min(FF)F

    move-result v14

    invoke-static {v8, v11}, Ljava/lang/Math;->max(FF)F

    move-result v8

    invoke-static {v3, v14, v8}, LE1/b;->B(FFF)F

    move-result v8

    invoke-static {v9, v10, v4, v5}, LP0/j;->a(JJ)Z

    move-result v4

    if-nez v4, :cond_2c

    sub-float/2addr v3, v8

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    shr-long v4, v9, v7

    long-to-int v4, v4

    div-int/2addr v4, v2

    int-to-float v4, v4

    cmpl-float v3, v3, v4

    if-lez v3, :cond_2c

    goto :goto_12

    :cond_2c
    iget-object v3, v6, LD0/G;->b:LD0/n;

    invoke-virtual {v3, v1}, LD0/n;->d(I)F

    move-result v4

    invoke-virtual {v3, v1}, LD0/n;->b(I)F

    move-result v1

    sub-float/2addr v1, v4

    int-to-float v2, v2

    div-float/2addr v1, v2

    add-float/2addr v1, v4

    invoke-static {v8, v1}, La/a;->P(FF)J

    move-result-wide v12

    :cond_2d
    :goto_12
    new-instance v1, Lb0/c;

    invoke-direct {v1, v12, v13}, Lb0/c;-><init>(J)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
.end method
