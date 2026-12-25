.class public final LA/z;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LA/z;->e:I

    iput-object p2, p0, LA/z;->f:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method

.method public constructor <init>(LD2/a;)V
    .locals 1

    const/16 v0, 0x15

    iput v0, p0, LA/z;->e:I

    .line 2
    check-cast p1, LE2/m;

    iput-object p1, p0, LA/z;->f:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 21

    move-object/from16 v1, p0

    const/4 v0, 0x0

    const/4 v3, 0x1

    iget v4, v1, LA/z;->e:I

    packed-switch v4, :pswitch_data_0

    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Lp/A;

    iget-object v0, v0, Lp/A;->L:LD2/a;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_0
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Lp/j;

    iget-object v0, v0, Lp/j;->x:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_1
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LQ2/w;

    invoke-interface {v0}, LQ2/w;->n()Lu2/i;

    move-result-object v0

    invoke-static {v0}, Lo/e;->i(Lu2/i;)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Ln0/e;

    invoke-virtual {v0}, Ln0/e;->I0()LQ2/w;

    move-result-object v0

    return-object v0

    :pswitch_3
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LI0/h;

    iget-object v0, v0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, LQ2/w;

    return-object v0

    :pswitch_4
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Ll3/j;

    iget-object v0, v0, Ll3/j;->e:Lh3/l;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lh3/l;->a()Ljava/util/List;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/security/cert/Certificate;

    const-string v4, "null cannot be cast to non-null type java.security.cert.X509Certificate"

    invoke-static {v4, v3}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v3, Ljava/security/cert/X509Certificate;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v2

    :pswitch_5
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LC/c0;

    invoke-virtual {v0}, LC/c0;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "getName(...)"

    invoke-static {v3, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/16 v3, 0x2e

    const-string v4, ""

    invoke-static {v2, v3, v4}, LN2/o;->X0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "preferences_pb"

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object v2, Lu3/z;->e:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/io/File;->getAbsoluteFile()Ljava/io/File;

    move-result-object v0

    const-string v2, "file.absoluteFile"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Lu1/c;->i(Ljava/io/File;)Lu3/z;

    move-result-object v0

    return-object v0

    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "File extension for file: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " does not match required extension for Preferences file: preferences_pb"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :pswitch_6
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Li0/I;

    iget v2, v0, Li0/I;->n:I

    iget-object v0, v0, Li0/I;->k:LJ/g0;

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v4

    if-ne v2, v4, :cond_3

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v2

    add-int/2addr v2, v3

    invoke-virtual {v0, v2}, LJ/g0;->i(I)V

    :cond_3
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_7
    :try_start_0
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LE2/m;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;
    :try_end_0
    .catch Ljavax/net/ssl/SSLPeerUnverifiedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    sget-object v0, Lr2/t;->d:Lr2/t;

    :goto_1
    return-object v0

    :pswitch_8
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    return-object v0

    :pswitch_9
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Landroidx/room/A;

    invoke-static {v0}, Landroidx/room/A;->access$createNewStatement(Landroidx/room/A;)Ly1/e;

    move-result-object v0

    return-object v0

    :pswitch_a
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Lc/l;

    invoke-static {v0}, Landroidx/lifecycle/N;->g(Landroidx/lifecycle/Y;)Landroidx/lifecycle/P;

    move-result-object v0

    return-object v0

    :pswitch_b
    new-instance v0, LX1/a;

    iget-object v2, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v2, LX1/b;

    invoke-direct {v0, v2}, LX1/a;-><init>(LX1/b;)V

    return-object v0

    :goto_2
    :pswitch_c
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LT/w;

    iget-object v5, v4, LT/w;->f:LL/d;

    monitor-enter v5

    :try_start_1
    iget-boolean v0, v4, LT/w;->c:Z

    if-nez v0, :cond_b

    iput-boolean v3, v4, LT/w;->c:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    iget-object v0, v4, LT/w;->f:LL/d;

    iget v6, v0, LL/d;->f:I

    if-lez v6, :cond_9

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v7, 0x0

    :goto_3
    aget-object v8, v0, v7

    check-cast v8, LT/v;

    iget-object v9, v8, LT/v;->g:Ll/D;

    iget-object v10, v9, Ll/D;->b:[Ljava/lang/Object;

    iget-object v11, v9, Ll/D;->a:[J

    array-length v12, v11

    add-int/lit8 v12, v12, -0x2

    if-ltz v12, :cond_7

    const/4 v13, 0x0

    :goto_4
    aget-wide v14, v11, v13

    not-long v2, v14

    const/16 v16, 0x7

    shl-long v2, v2, v16

    and-long/2addr v2, v14

    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long v2, v2, v16

    cmp-long v2, v2, v16

    if-eqz v2, :cond_6

    sub-int v2, v13, v12

    not-int v2, v2

    ushr-int/lit8 v2, v2, 0x1f

    const/16 v3, 0x8

    rsub-int/lit8 v2, v2, 0x8

    const/4 v3, 0x0

    :goto_5
    if-ge v3, v2, :cond_5

    const-wide/16 v17, 0xff

    and-long v17, v14, v17

    const-wide/16 v19, 0x80

    cmp-long v17, v17, v19

    if-gez v17, :cond_4

    shl-int/lit8 v17, v13, 0x3

    add-int v17, v17, v3

    move-object/from16 v18, v0

    aget-object v0, v10, v17

    move-object/from16 v17, v10

    iget-object v10, v8, LT/v;->a:LD2/c;

    invoke-interface {v10, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_6
    const/16 v0, 0x8

    goto :goto_7

    :cond_4
    move-object/from16 v18, v0

    move-object/from16 v17, v10

    goto :goto_6

    :goto_7
    shr-long/2addr v14, v0

    const/4 v10, 0x1

    add-int/2addr v3, v10

    move-object/from16 v10, v17

    move-object/from16 v0, v18

    goto :goto_5

    :cond_5
    move-object/from16 v18, v0

    move-object/from16 v17, v10

    const/16 v0, 0x8

    const/4 v10, 0x1

    if-ne v2, v0, :cond_8

    goto :goto_8

    :cond_6
    move-object/from16 v18, v0

    move-object/from16 v17, v10

    const/4 v10, 0x1

    :goto_8
    if-eq v13, v12, :cond_8

    add-int/2addr v13, v10

    move v3, v10

    move-object/from16 v10, v17

    move-object/from16 v0, v18

    goto :goto_4

    :cond_7
    move-object/from16 v18, v0

    move v10, v3

    :cond_8
    invoke-virtual {v9}, Ll/D;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    add-int/2addr v7, v10

    if-lt v7, v6, :cond_a

    :cond_9
    const/4 v2, 0x0

    goto :goto_a

    :cond_a
    move-object/from16 v0, v18

    const/4 v3, 0x1

    goto :goto_3

    :goto_9
    const/4 v2, 0x0

    goto :goto_b

    :catchall_0
    move-exception v0

    goto :goto_9

    :goto_a
    :try_start_3
    iput-boolean v2, v4, LT/w;->c:Z

    goto :goto_c

    :goto_b
    iput-boolean v2, v4, LT/w;->c:Z

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    goto :goto_d

    :cond_b
    :goto_c
    monitor-exit v5

    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LT/w;

    invoke-static {v0}, LT/w;->a(LT/w;)Z

    move-result v0

    if-nez v0, :cond_c

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :cond_c
    const/4 v3, 0x1

    goto/16 :goto_2

    :goto_d
    monitor-exit v5

    throw v0

    :pswitch_d
    iget-object v2, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v2, LS0/t;

    invoke-static {v2}, LS0/t;->g(LS0/t;)Ls0/r;

    move-result-object v3

    if-eqz v3, :cond_d

    invoke-interface {v3}, Ls0/r;->U()Z

    move-result v4

    if-eqz v4, :cond_d

    move-object v0, v3

    :cond_d
    if-eqz v0, :cond_e

    invoke-virtual {v2}, LS0/t;->getPopupContentSize-bOM6tXw()LP0/j;

    move-result-object v0

    if-eqz v0, :cond_e

    const/4 v2, 0x1

    goto :goto_e

    :cond_e
    const/4 v2, 0x0

    :goto_e
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :pswitch_e
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LS/b;

    iget-object v2, v0, LS/b;->d:LS/n;

    iget-object v3, v0, LS/b;->g:Ljava/lang/Object;

    if-eqz v3, :cond_f

    invoke-interface {v2, v0, v3}, LS/n;->c(LS/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "Value should be initialized"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_f
    iget-object v2, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v2, LN0/b;

    iget-object v3, v2, LN0/b;->c:LJ/j0;

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lb0/f;

    iget-wide v3, v3, Lb0/f;->a:J

    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v3, v3, v5

    if-nez v3, :cond_10

    goto :goto_f

    :cond_10
    iget-object v3, v2, LN0/b;->c:LJ/j0;

    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lb0/f;

    iget-wide v4, v4, Lb0/f;->a:J

    invoke-static {v4, v5}, Lb0/f;->f(J)Z

    move-result v4

    if-eqz v4, :cond_11

    goto :goto_f

    :cond_11
    invoke-virtual {v3}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb0/f;

    iget-wide v3, v0, Lb0/f;->a:J

    iget-object v0, v2, LN0/b;->a:Lc0/N;

    invoke-virtual {v0, v3, v4}, Lc0/N;->M(J)Landroid/graphics/Shader;

    move-result-object v0

    :goto_f
    return-object v0

    :pswitch_10
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    return-object v0

    :pswitch_11
    new-instance v0, Landroid/view/inputmethod/BaseInputConnection;

    iget-object v2, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v2, LJ0/z;

    iget-object v2, v2, LJ0/z;->a:Landroid/view/View;

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3}, Landroid/view/inputmethod/BaseInputConnection;-><init>(Landroid/view/View;Z)V

    return-object v0

    :pswitch_12
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LI0/h;

    iget-object v0, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v2, "input_method"

    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    invoke-static {v2, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    return-object v0

    :pswitch_13
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LJ/z0;

    iget-object v2, v0, LJ/z0;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_4
    invoke-virtual {v0}, LJ/z0;->t()LQ2/f;

    move-result-object v3

    iget-object v4, v0, LJ/z0;->r:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LJ/t0;

    sget-object v5, LJ/t0;->e:LJ/t0;

    invoke-virtual {v4, v5}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    if-lez v4, :cond_13

    monitor-exit v2

    if-eqz v3, :cond_12

    sget-object v0, Lq2/y;->a:Lq2/y;

    check-cast v3, LQ2/h;

    invoke-virtual {v3, v0}, LQ2/h;->resumeWith(Ljava/lang/Object;)V

    :cond_12
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :cond_13
    :try_start_5
    const-string v3, "Recomposer shutdown; frame clock awaiter will never resume"

    iget-object v0, v0, LJ/z0;->d:Ljava/lang/Throwable;

    new-instance v4, Ljava/util/concurrent/CancellationException;

    invoke-direct {v4, v3}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception v0

    monitor-exit v2

    throw v0

    :pswitch_14
    iget-object v2, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v2, LJ/m0;

    iget-object v3, v2, LJ/m0;->a:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-instance v4, Ll/A;

    invoke-direct {v4, v3}, Ll/A;-><init>(I)V

    iget-object v2, v2, LJ/m0;->a:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v5, 0x0

    :goto_10
    if-ge v5, v3, :cond_1b

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LJ/S;

    iget-object v7, v6, LJ/S;->b:Ljava/lang/Object;

    iget v8, v6, LJ/S;->a:I

    if-eqz v7, :cond_14

    new-instance v7, LJ/Q;

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget-object v9, v6, LJ/S;->b:Ljava/lang/Object;

    invoke-direct {v7, v8, v9}, LJ/Q;-><init>(Ljava/lang/Integer;Ljava/lang/Object;)V

    goto :goto_11

    :cond_14
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    :goto_11
    invoke-virtual {v4, v7}, Ll/A;->d(Ljava/lang/Object;)I

    move-result v8

    if-gez v8, :cond_15

    const/4 v9, 0x1

    goto :goto_12

    :cond_15
    const/4 v9, 0x0

    :goto_12
    if-eqz v9, :cond_16

    move-object v10, v0

    goto :goto_13

    :cond_16
    iget-object v10, v4, Ll/A;->c:[Ljava/lang/Object;

    aget-object v10, v10, v8

    :goto_13
    if-nez v10, :cond_17

    goto :goto_14

    :cond_17
    instance-of v11, v10, Ljava/util/List;

    if-eqz v11, :cond_19

    instance-of v11, v10, LF2/a;

    if-eqz v11, :cond_18

    instance-of v11, v10, LF2/c;

    if-eqz v11, :cond_19

    :cond_18
    invoke-static {v10}, LE2/A;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    invoke-interface {v10, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-object v6, v10

    goto :goto_14

    :cond_19
    filled-new-array {v10, v6}, [Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lr2/m;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v6

    :goto_14
    if-eqz v9, :cond_1a

    not-int v8, v8

    iget-object v9, v4, Ll/A;->b:[Ljava/lang/Object;

    aput-object v7, v9, v8

    iget-object v7, v4, Ll/A;->c:[Ljava/lang/Object;

    aput-object v6, v7, v8

    :goto_15
    const/4 v6, 0x1

    goto :goto_16

    :cond_1a
    iget-object v7, v4, Ll/A;->c:[Ljava/lang/Object;

    aput-object v6, v7, v8

    goto :goto_15

    :goto_16
    add-int/2addr v5, v6

    goto :goto_10

    :cond_1b
    new-instance v0, LJ/b0;

    invoke-direct {v0, v4}, LJ/b0;-><init>(Ll/A;)V

    return-object v0

    :pswitch_15
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, Lu0/i;

    invoke-virtual {v0}, Lu0/i;->a()Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_16
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LF/b;

    invoke-static {v0}, Lu0/f;->n(Lu0/o;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_17
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LF/a;

    iget-object v2, v0, LF/a;->m:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v3, 0x1

    xor-int/2addr v2, v3

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    iget-object v0, v0, LF/a;->m:LJ/j0;

    invoke-virtual {v0, v2}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_18
    sget-object v0, LC/L;->a:Lo/o;

    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LJ/X0;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb0/c;

    iget-wide v2, v0, Lb0/c;->a:J

    new-instance v0, Lb0/c;

    invoke-direct {v0, v2, v3}, Lb0/c;-><init>(J)V

    return-object v0

    :pswitch_19
    iget-object v2, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v2, LB/m;

    iput-object v0, v2, LB/m;->B:LB/k;

    invoke-static {v2}, Lu0/f;->p(Lu0/m0;)V

    invoke-static {v2}, Lu0/f;->o(Lu0/w;)V

    invoke-static {v2}, Lu0/f;->n(Lu0/o;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_1a
    iget-object v2, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v2, LB/i;

    iput-object v0, v2, LB/i;->F:LB/f;

    invoke-static {v2}, Lu0/f;->p(Lu0/m0;)V

    invoke-static {v2}, Lu0/f;->o(Lu0/w;)V

    invoke-static {v2}, Lu0/f;->n(Lu0/o;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_1b
    new-instance v0, Landroid/view/inputmethod/BaseInputConnection;

    iget-object v2, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v2, LA/H;

    iget-object v2, v2, LA/H;->a:Landroid/view/View;

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3}, Landroid/view/inputmethod/BaseInputConnection;-><init>(Landroid/view/View;Z)V

    return-object v0

    :pswitch_1c
    iget-object v0, v1, LA/z;->f:Ljava/lang/Object;

    check-cast v0, LA/A;

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v2, "input_method"

    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    invoke-static {v2, v0}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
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
.end method
