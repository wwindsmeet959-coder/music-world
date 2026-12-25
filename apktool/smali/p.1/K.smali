.class public final Lp/K;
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

    iput p1, p0, Lp/K;->e:I

    iput-object p2, p0, Lp/K;->f:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 30

    move-object/from16 v1, p0

    const/4 v0, 0x7

    const/4 v2, 0x0

    const/4 v3, 0x0

    sget-object v4, Lq2/y;->a:Lq2/y;

    iget-object v6, v1, Lp/K;->f:Ljava/lang/Object;

    iget v7, v1, Lp/K;->e:I

    packed-switch v7, :pswitch_data_0

    check-cast v6, Lz1/g;

    iget-object v0, v6, Lz1/g;->e:Ljava/lang/String;

    new-instance v0, Lz1/f;

    new-instance v2, Lz1/c;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v3, v2, Lz1/c;->a:Lz1/b;

    iget-object v3, v6, Lz1/g;->e:Ljava/lang/String;

    iget-object v4, v6, Lz1/g;->f:LC/l;

    iget-object v5, v6, Lz1/g;->d:Landroid/content/Context;

    invoke-direct {v0, v5, v3, v2, v4}, Lz1/f;-><init>(Landroid/content/Context;Ljava/lang/String;Lz1/c;LC/l;)V

    iget-boolean v2, v6, Lz1/g;->h:Z

    invoke-virtual {v0, v2}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    return-object v0

    :pswitch_0
    check-cast v6, LP0/i;

    iget v0, v6, LP0/i;->a:I

    iget v2, v6, LP0/i;->b:I

    invoke-static {v0, v2}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v2

    new-instance v0, LP0/h;

    invoke-direct {v0, v2, v3}, LP0/h;-><init>(J)V

    return-object v0

    :pswitch_1
    new-instance v0, Ly/B0;

    const/4 v2, 0x0

    check-cast v6, Lr/T;

    invoke-direct {v0, v6, v2}, Ly/B0;-><init>(Lr/T;F)V

    return-object v0

    :pswitch_2
    check-cast v6, Ly/b0;

    invoke-virtual {v6}, Ly/b0;->d()Ly/D0;

    move-result-object v0

    return-object v0

    :pswitch_3
    sget-object v0, Lq/k;->a:Lq/k;

    check-cast v6, Lq/n;

    iget-object v2, v6, Lq/n;->a:LJ/j0;

    invoke-virtual {v2, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-object v4

    :pswitch_4
    check-cast v6, LD0/g;

    return-object v6

    :pswitch_5
    check-cast v6, Lv3/f;

    iget-object v0, v6, Lv3/f;->b:Ljava/lang/ClassLoader;

    const-string v4, ""

    invoke-virtual {v0, v4}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    move-result-object v4

    const-string v7, "getResources(...)"

    invoke-static {v7, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v4}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    move-result-object v4

    const-string v8, "list(...)"

    invoke-static {v8, v4}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    iget-object v11, v6, Lv3/f;->c:Lu3/o;

    if-eqz v10, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/net/URL;

    invoke-static {v10}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v10}, Ljava/net/URL;->getProtocol()Ljava/lang/String;

    move-result-object v12

    const-string v13, "file"

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_1

    move-object v12, v3

    goto :goto_1

    :cond_1
    sget-object v12, Lu3/z;->e:Ljava/lang/String;

    new-instance v12, Ljava/io/File;

    invoke-virtual {v10}, Ljava/net/URL;->toURI()Ljava/net/URI;

    move-result-object v10

    invoke-direct {v12, v10}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    invoke-static {v12}, Lu1/c;->i(Ljava/io/File;)Lu3/z;

    move-result-object v10

    new-instance v12, Lq2/i;

    invoke-direct {v12, v11, v10}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_1
    if-eqz v12, :cond_0

    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    const-string v4, "META-INF/MANIFEST.MF"

    invoke-virtual {v0, v4}, Ljava/lang/ClassLoader;->getResources(Ljava/lang/String;)Ljava/util/Enumeration;

    move-result-object v0

    invoke-static {v7, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v8, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_16

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/net/URL;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v7, "toString(...)"

    invoke-static {v7, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v7, "jar:file:"

    invoke-static {v0, v2, v7}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_3

    :goto_3
    move-object v0, v3

    move-object/from16 v18, v6

    goto/16 :goto_15

    :cond_3
    const/4 v7, 0x6

    const-string v8, "!"

    invoke-static {v0, v8, v7}, LN2/o;->J0(Ljava/lang/String;Ljava/lang/String;I)I

    move-result v7

    const/4 v8, -0x1

    if-ne v7, v8, :cond_4

    goto :goto_3

    :cond_4
    sget-object v8, Lu3/z;->e:Ljava/lang/String;

    new-instance v8, Ljava/io/File;

    const/4 v10, 0x4

    invoke-virtual {v0, v10, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string v7, "substring(...)"

    invoke-static {v7, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, Ljava/net/URI;->create(Ljava/lang/String;)Ljava/net/URI;

    move-result-object v0

    invoke-direct {v8, v0}, Ljava/io/File;-><init>(Ljava/net/URI;)V

    invoke-static {v8}, Lu1/c;->i(Ljava/io/File;)Lu3/z;

    move-result-object v7

    const-string v0, "not a zip: size="

    invoke-virtual {v11, v7}, Lu3/o;->i(Lu3/z;)Lu3/u;

    move-result-object v8

    :try_start_0
    invoke-virtual {v8}, Lu3/u;->c()J

    move-result-wide v12

    const/16 v10, 0x16

    int-to-long v14, v10

    sub-long/2addr v12, v14

    const-wide/16 v14, 0x0

    cmp-long v10, v12, v14

    if-ltz v10, :cond_14

    const-wide/32 v16, 0x10000

    sub-long v2, v12, v16

    invoke-static {v2, v3, v14, v15}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    :goto_4
    invoke-virtual {v8, v12, v13}, Lu3/u;->f(J)Lu3/m;

    move-result-object v0

    invoke-static {v0}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    :try_start_1
    invoke-virtual {v10}, Lu3/D;->k()I

    move-result v0

    const v5, 0x6054b50

    if-ne v0, v5, :cond_12

    invoke-virtual {v10}, Lu3/D;->z()S

    move-result v0

    const v2, 0xffff

    and-int/2addr v0, v2

    invoke-virtual {v10}, Lu3/D;->z()S

    move-result v3

    and-int/2addr v3, v2

    invoke-virtual {v10}, Lu3/D;->z()S

    move-result v5

    and-int/2addr v5, v2

    int-to-long v14, v5

    invoke-virtual {v10}, Lu3/D;->z()S

    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_c

    and-int/2addr v5, v2

    move/from16 v19, v3

    int-to-long v2, v5

    cmp-long v2, v14, v2

    const-string v3, "unsupported zip: spanned"

    if-nez v2, :cond_11

    if-nez v0, :cond_11

    if-nez v19, :cond_11

    const-wide/16 v0, 0x4

    :try_start_2
    invoke-virtual {v10, v0, v1}, Lu3/D;->G(J)V

    invoke-virtual {v10}, Lu3/D;->k()I

    move-result v0

    int-to-long v0, v0

    const-wide v19, 0xffffffffL

    and-long v21, v0, v19

    invoke-virtual {v10}, Lu3/D;->z()S

    move-result v0

    const v1, 0xffff

    and-int/2addr v0, v1

    new-instance v1, Lv3/d;

    move-object/from16 v18, v1

    move-wide/from16 v19, v14

    move/from16 v23, v0

    invoke-direct/range {v18 .. v23}, Lv3/d;-><init>(JJI)V

    int-to-long v14, v0

    invoke-virtual {v10, v14, v15}, Lu3/D;->A(J)Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_c

    :try_start_3
    invoke-virtual {v10}, Lu3/D;->close()V

    const/16 v2, 0x14

    int-to-long v14, v2

    sub-long/2addr v12, v14

    const-wide/16 v14, 0x0

    cmp-long v2, v12, v14

    if-lez v2, :cond_b

    invoke-virtual {v8, v12, v13}, Lu3/u;->f(J)Lu3/m;

    move-result-object v2

    invoke-static {v2}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_6

    :try_start_4
    invoke-virtual {v2}, Lu3/D;->k()I

    move-result v5

    const v10, 0x7064b50

    if-ne v5, v10, :cond_9

    invoke-virtual {v2}, Lu3/D;->k()I

    move-result v5

    invoke-virtual {v2}, Lu3/D;->n()J

    move-result-wide v12

    invoke-virtual {v2}, Lu3/D;->k()I

    move-result v10

    const/4 v14, 0x1

    if-ne v10, v14, :cond_8

    if-nez v5, :cond_8

    invoke-virtual {v8, v12, v13}, Lu3/u;->f(J)Lu3/m;

    move-result-object v5

    invoke-static {v5}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    invoke-virtual {v5}, Lu3/D;->k()I

    move-result v10

    const v12, 0x6064b50

    if-ne v10, v12, :cond_6

    const-wide/16 v12, 0xc

    invoke-virtual {v5, v12, v13}, Lu3/D;->G(J)V

    invoke-virtual {v5}, Lu3/D;->k()I

    move-result v10

    invoke-virtual {v5}, Lu3/D;->k()I

    move-result v12

    invoke-virtual {v5}, Lu3/D;->n()J

    move-result-wide v25

    invoke-virtual {v5}, Lu3/D;->n()J

    move-result-wide v13

    cmp-long v13, v25, v13

    if-nez v13, :cond_5

    if-nez v10, :cond_5

    if-nez v12, :cond_5

    const-wide/16 v12, 0x8

    invoke-virtual {v5, v12, v13}, Lu3/D;->G(J)V

    invoke-virtual {v5}, Lu3/D;->n()J

    move-result-wide v27

    new-instance v3, Lv3/d;

    move-object/from16 v24, v3

    move/from16 v29, v0

    invoke-direct/range {v24 .. v29}, Lv3/d;-><init>(JJI)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-virtual {v5}, Lu3/D;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    const/4 v0, 0x0

    goto :goto_5

    :catchall_0
    move-exception v0

    :goto_5
    move-object v1, v3

    goto :goto_9

    :cond_5
    :try_start_7
    new-instance v0, Ljava/io/IOException;

    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_6
    move-object v3, v0

    goto :goto_7

    :cond_6
    new-instance v0, Ljava/io/IOException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "bad zip: expected "

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v12}, Lv3/b;->c(I)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, " but was "

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v10}, Lv3/b;->c(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :catchall_1
    move-exception v0

    goto :goto_6

    :goto_7
    :try_start_8
    invoke-virtual {v5}, Lu3/D;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    goto :goto_8

    :catchall_2
    move-exception v0

    move-object v5, v0

    :try_start_9
    invoke-static {v3, v5}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_8
    move-object v0, v3

    :goto_9
    if-nez v0, :cond_7

    goto :goto_a

    :cond_7
    throw v0

    :catchall_3
    move-exception v0

    move-object v3, v1

    move-object v1, v0

    goto :goto_b

    :cond_8
    new-instance v0, Ljava/io/IOException;

    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    :cond_9
    :goto_a
    :try_start_a
    invoke-virtual {v2}, Lu3/D;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    const/4 v0, 0x0

    goto :goto_d

    :catchall_4
    move-exception v0

    goto :goto_d

    :goto_b
    :try_start_b
    invoke-virtual {v2}, Lu3/D;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    goto :goto_c

    :catchall_5
    move-exception v0

    move-object v2, v0

    :try_start_c
    invoke-static {v1, v2}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_c
    move-object v0, v1

    move-object v1, v3

    :goto_d
    if-nez v0, :cond_a

    goto :goto_e

    :cond_a
    throw v0

    :catchall_6
    move-exception v0

    move-object v1, v0

    goto/16 :goto_17

    :cond_b
    :goto_e
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-wide v12, v1, Lv3/d;->b:J

    invoke-virtual {v8, v12, v13}, Lu3/u;->f(J)Lu3/m;

    move-result-object v0

    invoke-static {v0}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    :try_start_d
    iget-wide v12, v1, Lv3/d;->a:J

    const-wide/16 v14, 0x0

    :goto_f
    cmp-long v0, v14, v12

    if-gez v0, :cond_e

    invoke-static {v3}, Lv3/b;->d(Lu3/D;)Lv3/g;

    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    move-object/from16 v18, v6

    :try_start_e
    iget-wide v5, v0, Lv3/g;->h:J

    move-wide/from16 v19, v12

    iget-wide v12, v1, Lv3/d;->b:J

    cmp-long v5, v5, v12

    if-gez v5, :cond_d

    sget-object v5, Lv3/f;->e:Lu3/z;

    iget-object v5, v0, Lv3/g;->a:Lu3/z;

    invoke-static {v5}, Lu1/c;->c(Lu3/z;)Z

    move-result v5

    if-eqz v5, :cond_c

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :catchall_7
    move-exception v0

    :goto_10
    move-object v1, v0

    goto :goto_12

    :cond_c
    :goto_11
    const-wide/16 v5, 0x1

    add-long/2addr v14, v5

    move-object/from16 v6, v18

    move-wide/from16 v12, v19

    goto :goto_f

    :cond_d
    new-instance v0, Ljava/io/IOException;

    const-string v1, "bad zip: local file header offset >= central directory offset"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    :catchall_8
    move-exception v0

    move-object/from16 v18, v6

    goto :goto_10

    :cond_e
    move-object/from16 v18, v6

    :try_start_f
    invoke-virtual {v3}, Lu3/D;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_9

    const/4 v0, 0x0

    goto :goto_14

    :catchall_9
    move-exception v0

    goto :goto_14

    :goto_12
    :try_start_10
    invoke-virtual {v3}, Lu3/D;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    goto :goto_13

    :catchall_a
    move-exception v0

    move-object v3, v0

    :try_start_11
    invoke-static {v1, v3}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_13
    move-object v0, v1

    :goto_14
    if-nez v0, :cond_10

    invoke-static {v2}, Lv3/b;->b(Ljava/util/ArrayList;)Ljava/util/LinkedHashMap;

    move-result-object v0

    new-instance v1, Lu3/M;

    invoke-direct {v1, v7, v11, v0}, Lu3/M;-><init>(Lu3/z;Lu3/o;Ljava/util/LinkedHashMap;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    :try_start_12
    invoke-virtual {v8}, Lu3/u;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_b

    :catchall_b
    new-instance v0, Lq2/i;

    sget-object v2, Lv3/f;->e:Lu3/z;

    invoke-direct {v0, v1, v2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_15
    if-eqz v0, :cond_f

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_f
    move-object/from16 v1, p0

    move-object/from16 v6, v18

    const/4 v2, 0x0

    const/4 v3, 0x0

    goto/16 :goto_2

    :cond_10
    :try_start_13
    throw v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    :catchall_c
    move-exception v0

    goto :goto_16

    :cond_11
    :try_start_14
    new-instance v0, Ljava/io/IOException;

    invoke-direct {v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_c

    :cond_12
    move-object/from16 v18, v6

    :try_start_15
    invoke-virtual {v10}, Lu3/D;->close()V

    const-wide/16 v0, -0x1

    add-long/2addr v12, v0

    cmp-long v0, v12, v2

    if-ltz v0, :cond_13

    move-object/from16 v1, p0

    move-object/from16 v6, v18

    const-wide/16 v14, 0x0

    goto/16 :goto_4

    :cond_13
    new-instance v0, Ljava/io/IOException;

    const-string v1, "not a zip: end of central directory signature not found"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_16
    invoke-virtual {v10}, Lu3/D;->close()V

    throw v0

    :cond_14
    new-instance v1, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Lu3/u;->c()J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_6

    :goto_17
    if-eqz v8, :cond_15

    :try_start_16
    invoke-virtual {v8}, Lu3/u;->close()V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_d

    goto :goto_18

    :catchall_d
    move-exception v0

    move-object v2, v0

    invoke-static {v1, v2}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_15
    :goto_18
    throw v1

    :cond_16
    invoke-static {v9, v4}, Lr2/l;->Q(Ljava/util/Collection;Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0

    :pswitch_6
    check-cast v6, Lv0/S;

    const/4 v1, 0x0

    iput-object v1, v6, Lv0/S;->b:Landroid/view/ActionMode;

    return-object v4

    :pswitch_7
    move-object v1, v3

    check-cast v6, Lv0/Q;

    iget-object v0, v6, Lv0/Q;->f:LQ2/w;

    invoke-static {v0, v1}, LQ2/y;->c(LQ2/w;Ljava/util/concurrent/CancellationException;)V

    return-object v4

    :pswitch_8
    new-instance v0, Lv/N;

    sget-object v1, Lr2/u;->d:Lr2/u;

    check-cast v6, LS/k;

    invoke-direct {v0, v6, v1}, Lv/N;-><init>(LS/k;Ljava/util/Map;)V

    return-object v0

    :pswitch_9
    sget-object v0, Lu0/Z;->H:Lc0/M;

    check-cast v6, LD2/c;

    invoke-interface {v6, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lc0/M;->r:Lc0/P;

    iget-wide v2, v0, Lc0/M;->u:J

    iget-object v5, v0, Lc0/M;->w:LP0/k;

    iget-object v6, v0, Lc0/M;->v:LP0/b;

    invoke-interface {v1, v2, v3, v5, v6}, Lc0/P;->c(JLP0/k;LP0/b;)Lc0/H;

    move-result-object v1

    iput-object v1, v0, Lc0/M;->y:Lc0/H;

    return-object v4

    :pswitch_a
    check-cast v6, Lu0/Z;

    iget-object v0, v6, Lu0/Z;->q:Lu0/Z;

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Lu0/Z;->b1()V

    :cond_17
    return-object v4

    :pswitch_b
    check-cast v6, Lu0/K;

    invoke-virtual {v6}, Lu0/K;->a()Lu0/Z;

    move-result-object v0

    iget-wide v1, v6, Lu0/K;->t:J

    invoke-interface {v0, v1, v2}, Ls0/G;->c(J)Ls0/Q;

    return-object v4

    :pswitch_c
    check-cast v6, Lu0/J;

    iget-object v0, v6, Lu0/J;->H:Lu0/K;

    const/4 v1, 0x0

    iput v1, v0, Lu0/K;->k:I

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->v()LL/d;

    move-result-object v0

    iget v1, v0, LL/d;->f:I

    const v2, 0x7fffffff

    if-lez v1, :cond_1a

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    :cond_18
    aget-object v5, v0, v3

    check-cast v5, Lu0/D;

    iget-object v5, v5, Lu0/D;->z:Lu0/K;

    iget-object v5, v5, Lu0/K;->r:Lu0/J;

    iget v7, v5, Lu0/J;->k:I

    iput v7, v5, Lu0/J;->j:I

    iput v2, v5, Lu0/J;->k:I

    const/4 v7, 0x0

    iput-boolean v7, v5, Lu0/J;->u:Z

    iget v7, v5, Lu0/J;->n:I

    const/4 v8, 0x2

    if-ne v7, v8, :cond_19

    const/4 v7, 0x3

    iput v7, v5, Lu0/J;->n:I

    :cond_19
    const/4 v5, 0x1

    add-int/2addr v3, v5

    if-lt v3, v1, :cond_18

    :cond_1a
    iget-object v0, v6, Lu0/J;->H:Lu0/K;

    iget-object v1, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v1}, Lu0/D;->v()LL/d;

    move-result-object v1

    iget v3, v1, LL/d;->f:I

    if-lez v3, :cond_1c

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    const/4 v5, 0x0

    :cond_1b
    aget-object v7, v1, v5

    check-cast v7, Lu0/D;

    iget-object v7, v7, Lu0/D;->z:Lu0/K;

    iget-object v7, v7, Lu0/K;->r:Lu0/J;

    iget-object v7, v7, Lu0/J;->v:Lu0/E;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v7, 0x1

    add-int/2addr v5, v7

    if-lt v5, v3, :cond_1b

    :cond_1c
    invoke-virtual {v6}, Lu0/J;->v()Lu0/t;

    move-result-object v1

    invoke-virtual {v1}, Lu0/Z;->E0()Ls0/I;

    move-result-object v1

    invoke-interface {v1}, Ls0/I;->m()V

    iget-object v0, v0, Lu0/K;->a:Lu0/D;

    invoke-virtual {v0}, Lu0/D;->v()LL/d;

    move-result-object v1

    iget v3, v1, LL/d;->f:I

    if-lez v3, :cond_1f

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    const/4 v5, 0x0

    :cond_1d
    aget-object v6, v1, v5

    check-cast v6, Lu0/D;

    iget-object v7, v6, Lu0/D;->z:Lu0/K;

    iget-object v7, v7, Lu0/K;->r:Lu0/J;

    iget v7, v7, Lu0/J;->j:I

    invoke-virtual {v6}, Lu0/D;->t()I

    move-result v8

    if-eq v7, v8, :cond_1e

    invoke-virtual {v0}, Lu0/D;->K()V

    invoke-virtual {v0}, Lu0/D;->y()V

    invoke-virtual {v6}, Lu0/D;->t()I

    move-result v7

    if-ne v7, v2, :cond_1e

    iget-object v6, v6, Lu0/D;->z:Lu0/K;

    iget-object v6, v6, Lu0/K;->r:Lu0/J;

    invoke-virtual {v6}, Lu0/J;->z0()V

    :cond_1e
    const/4 v6, 0x1

    add-int/2addr v5, v6

    if-lt v5, v3, :cond_1d

    :cond_1f
    invoke-virtual {v0}, Lu0/D;->v()LL/d;

    move-result-object v0

    iget v1, v0, LL/d;->f:I

    if-lez v1, :cond_21

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    const/4 v2, 0x0

    :cond_20
    aget-object v3, v0, v2

    check-cast v3, Lu0/D;

    iget-object v3, v3, Lu0/D;->z:Lu0/K;

    iget-object v3, v3, Lu0/K;->r:Lu0/J;

    iget-object v3, v3, Lu0/J;->v:Lu0/E;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    iput-boolean v5, v3, Lu0/E;->c:Z

    const/4 v3, 0x1

    add-int/2addr v2, v3

    if-lt v2, v1, :cond_20

    :cond_21
    return-object v4

    :pswitch_d
    const/4 v3, 0x1

    check-cast v6, Lu0/D;

    iget-object v0, v6, Lu0/D;->z:Lu0/K;

    iget-object v1, v0, Lu0/K;->r:Lu0/J;

    iput-boolean v3, v1, Lu0/J;->x:Z

    iget-object v0, v0, Lu0/K;->s:Lu0/I;

    if-eqz v0, :cond_22

    iput-boolean v3, v0, Lu0/I;->u:Z

    :cond_22
    return-object v4

    :pswitch_e
    check-cast v6, Lt0/c;

    const/4 v1, 0x0

    iput-boolean v1, v6, Lt0/c;->f:Z

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iget-object v1, v6, Lt0/c;->d:LL/d;

    iget v2, v1, LL/d;->f:I

    iget-object v3, v6, Lt0/c;->e:LL/d;

    if-lez v2, :cond_25

    iget-object v5, v1, LL/d;->d:[Ljava/lang/Object;

    const/16 v16, 0x0

    :goto_19
    aget-object v7, v5, v16

    check-cast v7, Lu0/D;

    iget-object v8, v3, LL/d;->d:[Ljava/lang/Object;

    aget-object v8, v8, v16

    check-cast v8, Lt0/g;

    iget-object v7, v7, Lu0/D;->y:LJ/t;

    iget-object v7, v7, LJ/t;->f:Ljava/lang/Object;

    check-cast v7, LV/p;

    iget-boolean v9, v7, LV/p;->p:Z

    if-eqz v9, :cond_23

    invoke-static {v7, v8, v0}, Lt0/c;->b(LV/p;Lt0/g;Ljava/util/HashSet;)V

    :cond_23
    const/4 v7, 0x1

    add-int/lit8 v8, v16, 0x1

    if-lt v8, v2, :cond_24

    goto :goto_1a

    :cond_24
    move/from16 v16, v8

    goto :goto_19

    :cond_25
    :goto_1a
    invoke-virtual {v1}, LL/d;->h()V

    invoke-virtual {v3}, LL/d;->h()V

    iget-object v1, v6, Lt0/c;->b:LL/d;

    iget v2, v1, LL/d;->f:I

    iget-object v3, v6, Lt0/c;->c:LL/d;

    if-lez v2, :cond_28

    iget-object v5, v1, LL/d;->d:[Ljava/lang/Object;

    const/4 v10, 0x0

    :cond_26
    aget-object v6, v5, v10

    check-cast v6, Lu0/c;

    iget-object v7, v3, LL/d;->d:[Ljava/lang/Object;

    aget-object v7, v7, v10

    check-cast v7, Lt0/g;

    iget-boolean v8, v6, LV/p;->p:Z

    if-eqz v8, :cond_27

    invoke-static {v6, v7, v0}, Lt0/c;->b(LV/p;Lt0/g;Ljava/util/HashSet;)V

    :cond_27
    const/4 v6, 0x1

    add-int/2addr v10, v6

    if-lt v10, v2, :cond_26

    :cond_28
    invoke-virtual {v1}, LL/d;->h()V

    invoke-virtual {v3}, LL/d;->h()V

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_29

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu0/c;

    invoke-virtual {v1}, Lu0/c;->K0()V

    goto :goto_1b

    :cond_29
    return-object v4

    :pswitch_f
    check-cast v6, Ls0/Z;

    invoke-virtual {v6}, Ls0/Z;->a()Ls0/D;

    move-result-object v1

    iget-object v2, v1, Ls0/D;->d:Lu0/D;

    invoke-virtual {v2}, Lu0/D;->p()Ljava/util/List;

    move-result-object v3

    check-cast v3, LL/a;

    iget-object v3, v3, LL/a;->d:LL/d;

    iget v3, v3, LL/d;->f:I

    iget v5, v1, Ls0/D;->q:I

    if-eq v5, v3, :cond_2b

    iget-object v1, v1, Ls0/D;->i:Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls0/u;

    const/4 v5, 0x1

    iput-boolean v5, v3, Ls0/u;->d:Z

    goto :goto_1c

    :cond_2a
    iget-object v1, v2, Lu0/D;->z:Lu0/K;

    iget-boolean v1, v1, Lu0/K;->d:Z

    if-nez v1, :cond_2b

    const/4 v3, 0x0

    invoke-static {v2, v3, v0}, Lu0/D;->R(Lu0/D;ZI)V

    :cond_2b
    return-object v4

    :pswitch_10
    check-cast v6, [Ljava/lang/Object;

    invoke-static {v6}, LE2/l;->g([Ljava/lang/Object;)LE2/b;

    move-result-object v0

    return-object v0

    :pswitch_11
    move-object v1, v3

    move v3, v2

    check-cast v6, Lp/M;

    iget-object v2, v6, LV/p;->d:LV/p;

    move-object v4, v1

    :goto_1d
    sget-object v5, La0/i;->j:La0/i;

    const/16 v7, 0x10

    if-eqz v2, :cond_34

    instance-of v8, v2, La0/t;

    if-eqz v8, :cond_2d

    check-cast v2, La0/t;

    invoke-virtual {v2}, La0/t;->I0()La0/l;

    move-result-object v1

    iget-boolean v1, v1, La0/l;->a:Z

    if-eqz v1, :cond_2c

    :goto_1e
    invoke-static {v2}, La0/d;->B(La0/t;)Z

    move-result v0

    :goto_1f
    move v2, v0

    goto/16 :goto_27

    :cond_2c
    invoke-static {v2, v0, v5}, La0/d;->i(La0/t;ILD2/c;)Z

    move-result v0

    goto :goto_1f

    :cond_2d
    iget v5, v2, LV/p;->f:I

    and-int/lit16 v5, v5, 0x400

    if-eqz v5, :cond_33

    instance-of v5, v2, Lu0/n;

    if-eqz v5, :cond_33

    move-object v5, v2

    check-cast v5, Lu0/n;

    iget-object v5, v5, Lu0/n;->r:LV/p;

    move v8, v3

    :goto_20
    if-eqz v5, :cond_32

    iget v9, v5, LV/p;->f:I

    and-int/lit16 v9, v9, 0x400

    if-eqz v9, :cond_31

    const/4 v9, 0x1

    add-int/2addr v8, v9

    if-ne v8, v9, :cond_2e

    move-object v2, v5

    goto :goto_21

    :cond_2e
    if-nez v4, :cond_2f

    new-instance v4, LL/d;

    new-array v9, v7, [LV/p;

    invoke-direct {v4, v9}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_2f
    if-eqz v2, :cond_30

    invoke-virtual {v4, v2}, LL/d;->c(Ljava/lang/Object;)V

    move-object v2, v1

    :cond_30
    invoke-virtual {v4, v5}, LL/d;->c(Ljava/lang/Object;)V

    :cond_31
    :goto_21
    iget-object v5, v5, LV/p;->i:LV/p;

    goto :goto_20

    :cond_32
    const/4 v5, 0x1

    if-ne v8, v5, :cond_33

    goto :goto_1d

    :cond_33
    invoke-static {v4}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v2

    goto :goto_1d

    :cond_34
    iget-object v2, v6, LV/p;->d:LV/p;

    iget-boolean v4, v2, LV/p;->p:Z

    if-eqz v4, :cond_42

    new-instance v4, LL/d;

    new-array v6, v7, [LV/p;

    invoke-direct {v4, v6}, LL/d;-><init>([Ljava/lang/Object;)V

    iget-object v6, v2, LV/p;->i:LV/p;

    if-nez v6, :cond_35

    invoke-static {v4, v2}, Lu0/f;->b(LL/d;LV/p;)V

    goto :goto_22

    :cond_35
    invoke-virtual {v4, v6}, LL/d;->c(Ljava/lang/Object;)V

    :cond_36
    :goto_22
    invoke-virtual {v4}, LL/d;->m()Z

    move-result v2

    if-eqz v2, :cond_41

    iget v2, v4, LL/d;->f:I

    const/4 v6, 0x1

    sub-int/2addr v2, v6

    invoke-virtual {v4, v2}, LL/d;->o(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV/p;

    iget v6, v2, LV/p;->g:I

    and-int/lit16 v6, v6, 0x400

    if-nez v6, :cond_37

    invoke-static {v4, v2}, Lu0/f;->b(LL/d;LV/p;)V

    goto :goto_22

    :cond_37
    :goto_23
    if-eqz v2, :cond_36

    iget v6, v2, LV/p;->f:I

    and-int/lit16 v6, v6, 0x400

    if-eqz v6, :cond_40

    move-object v6, v1

    :goto_24
    if-eqz v2, :cond_36

    instance-of v8, v2, La0/t;

    if-eqz v8, :cond_38

    check-cast v2, La0/t;

    invoke-virtual {v2}, La0/t;->I0()La0/l;

    move-result-object v1

    iget-boolean v1, v1, La0/l;->a:Z

    if-eqz v1, :cond_2c

    goto/16 :goto_1e

    :cond_38
    iget v8, v2, LV/p;->f:I

    and-int/lit16 v8, v8, 0x400

    if-eqz v8, :cond_3e

    instance-of v8, v2, Lu0/n;

    if-eqz v8, :cond_3e

    move-object v8, v2

    check-cast v8, Lu0/n;

    iget-object v8, v8, Lu0/n;->r:LV/p;

    move v9, v3

    :goto_25
    if-eqz v8, :cond_3d

    iget v10, v8, LV/p;->f:I

    and-int/lit16 v10, v10, 0x400

    if-eqz v10, :cond_3c

    const/4 v10, 0x1

    add-int/2addr v9, v10

    if-ne v9, v10, :cond_39

    move-object v2, v8

    goto :goto_26

    :cond_39
    if-nez v6, :cond_3a

    new-instance v6, LL/d;

    new-array v10, v7, [LV/p;

    invoke-direct {v6, v10}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_3a
    if-eqz v2, :cond_3b

    invoke-virtual {v6, v2}, LL/d;->c(Ljava/lang/Object;)V

    move-object v2, v1

    :cond_3b
    invoke-virtual {v6, v8}, LL/d;->c(Ljava/lang/Object;)V

    :cond_3c
    :goto_26
    iget-object v8, v8, LV/p;->i:LV/p;

    goto :goto_25

    :cond_3d
    const/4 v8, 0x1

    if-ne v9, v8, :cond_3f

    goto :goto_24

    :cond_3e
    const/4 v8, 0x1

    :cond_3f
    invoke-static {v6}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v2

    goto :goto_24

    :cond_40
    const/4 v8, 0x1

    iget-object v2, v2, LV/p;->i:LV/p;

    goto :goto_23

    :cond_41
    move v2, v3

    :goto_27
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_42
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "visitChildren called on an unattached node"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
