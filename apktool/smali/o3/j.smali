.class public final Lo3/j;
.super Lk3/a;
.source "SourceFile"


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p4, p0, Lo3/j;->e:I

    iput-object p2, p0, Lo3/j;->f:Ljava/lang/Object;

    iput-object p3, p0, Lo3/j;->g:Ljava/lang/Object;

    const/4 p2, 0x1

    invoke-direct {p0, p1, p2}, Lk3/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 16

    move-object/from16 v1, p0

    const/4 v2, 0x2

    const/4 v3, 0x0

    iget v0, v1, Lo3/j;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, Lo3/j;->f:Ljava/lang/Object;

    check-cast v0, LV1/Y1;

    iget-object v6, v1, Lo3/j;->g:Ljava/lang/Object;

    check-cast v6, Lo3/A;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, LE2/w;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    iget-object v0, v0, LV1/Y1;->f:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Lo3/o;

    iget-object v9, v8, Lo3/o;->z:Lo3/x;

    monitor-enter v9

    :try_start_0
    monitor-enter v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v0, v8, Lo3/o;->t:Lo3/A;

    new-instance v10, Lo3/A;

    invoke-direct {v10}, Lo3/A;-><init>()V

    invoke-virtual {v10, v0}, Lo3/A;->b(Lo3/A;)V

    invoke-virtual {v10, v6}, Lo3/A;->b(Lo3/A;)V

    iput-object v10, v7, LE2/w;->d:Ljava/lang/Object;

    invoke-virtual {v10}, Lo3/A;->a()I

    move-result v6

    int-to-long v10, v6

    invoke-virtual {v0}, Lo3/A;->a()I

    move-result v0

    int-to-long v12, v0

    sub-long/2addr v10, v12

    const-wide/16 v12, 0x0

    cmp-long v6, v10, v12

    if-eqz v6, :cond_1

    iget-object v0, v8, Lo3/o;->e:Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, v8, Lo3/o;->e:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    new-array v14, v3, [Lo3/w;

    invoke-interface {v0, v14}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lo3/w;

    :goto_0
    move-object v14, v0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_1
    :goto_1
    const/4 v0, 0x0

    goto :goto_0

    :goto_2
    iget-object v0, v7, LE2/w;->d:Ljava/lang/Object;

    check-cast v0, Lo3/A;

    const-string v15, "<set-?>"

    invoke-static {v15, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object v0, v8, Lo3/o;->t:Lo3/A;

    iget-object v0, v8, Lo3/o;->m:Lk3/c;

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v8, Lo3/o;->f:Ljava/lang/String;

    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " onSettings"

    invoke-virtual {v15, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lo3/j;

    invoke-direct {v5, v4, v8, v7, v3}, Lo3/j;-><init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v5, v12, v13}, Lk3/c;->c(Lk3/a;J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    iget-object v0, v8, Lo3/o;->z:Lo3/x;

    iget-object v4, v7, LE2/w;->d:Ljava/lang/Object;

    check-cast v4, Lo3/A;

    invoke-virtual {v0, v4}, Lo3/x;->b(Lo3/A;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_6

    :catch_0
    move-exception v0

    :try_start_4
    invoke-virtual {v8, v2, v2, v0}, Lo3/o;->b(IILjava/io/IOException;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_3
    monitor-exit v9

    if-eqz v14, :cond_3

    array-length v0, v14

    :goto_4
    if-ge v3, v0, :cond_3

    aget-object v2, v14, v3

    monitor-enter v2

    :try_start_5
    iget-wide v4, v2, Lo3/w;->f:J

    add-long/2addr v4, v10

    iput-wide v4, v2, Lo3/w;->f:J

    if-lez v6, :cond_2

    invoke-virtual {v2}, Ljava/lang/Object;->notifyAll()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :cond_2
    monitor-exit v2

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :catchall_2
    move-exception v0

    monitor-exit v2

    throw v0

    :cond_3
    const-wide/16 v2, -0x1

    return-wide v2

    :goto_5
    :try_start_6
    monitor-exit v8

    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :goto_6
    monitor-exit v9

    throw v0

    :pswitch_0
    :try_start_7
    iget-object v0, v1, Lo3/j;->f:Ljava/lang/Object;

    check-cast v0, Lo3/o;

    iget-object v0, v0, Lo3/o;->d:Lo3/i;

    iget-object v3, v1, Lo3/j;->g:Ljava/lang/Object;

    check-cast v3, Lo3/w;

    invoke-virtual {v0, v3}, Lo3/i;->b(Lo3/w;)V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2

    :catch_1
    :goto_7
    const-wide/16 v2, -0x1

    goto :goto_8

    :catch_2
    move-exception v0

    sget-object v3, Lp3/n;->a:Lp3/n;

    sget-object v3, Lp3/n;->a:Lp3/n;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Http2Connection.Listener failure for "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, v1, Lo3/j;->f:Ljava/lang/Object;

    check-cast v5, Lo3/o;

    iget-object v5, v5, Lo3/o;->f:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v3, 0x4

    invoke-static {v4, v0, v3}, Lp3/n;->i(Ljava/lang/String;Ljava/lang/Throwable;I)V

    :try_start_8
    iget-object v3, v1, Lo3/j;->g:Ljava/lang/Object;

    check-cast v3, Lo3/w;

    invoke-virtual {v3, v0, v2}, Lo3/w;->c(Ljava/io/IOException;I)V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_1

    goto :goto_7

    :goto_8
    return-wide v2

    :pswitch_1
    const-wide/16 v2, -0x1

    iget-object v0, v1, Lo3/j;->f:Ljava/lang/Object;

    check-cast v0, Lo3/o;

    iget-object v4, v0, Lo3/o;->d:Lo3/i;

    iget-object v5, v1, Lo3/j;->g:Ljava/lang/Object;

    check-cast v5, LE2/w;

    iget-object v5, v5, LE2/w;->d:Ljava/lang/Object;

    check-cast v5, Lo3/A;

    invoke-virtual {v4, v0, v5}, Lo3/i;->a(Lo3/o;Lo3/A;)V

    return-wide v2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
