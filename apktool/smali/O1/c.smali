.class public final LO1/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lh3/u;

.field public final b:LO1/b;

.field public final c:Ljava/util/Date;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/util/Date;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/util/Date;

.field public final h:J

.field public final i:J

.field public final j:Ljava/lang/String;

.field public final k:I


# direct methods
.method public constructor <init>(Lh3/u;LO1/b;)V
    .locals 13

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO1/c;->a:Lh3/u;

    iput-object p2, p0, LO1/c;->b:LO1/b;

    const/4 p1, -0x1

    iput p1, p0, LO1/c;->k:I

    if-eqz p2, :cond_1a

    iget-wide v0, p2, LO1/b;->c:J

    iput-wide v0, p0, LO1/c;->h:J

    iget-wide v0, p2, LO1/b;->d:J

    iput-wide v0, p0, LO1/c;->i:J

    iget-object p2, p2, LO1/b;->f:Lh3/m;

    invoke-virtual {p2}, Lh3/m;->size()I

    move-result v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_1a

    invoke-virtual {p2, v2}, Lh3/m;->g(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "Date"

    invoke-static {v3, v4}, LN2/v;->m0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_6

    invoke-virtual {p2, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_5

    sget-object v4, Lm3/c;->a:LI2/b;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_0

    goto :goto_4

    :cond_0
    new-instance v4, Ljava/text/ParsePosition;

    invoke-direct {v4, v1}, Ljava/text/ParsePosition;-><init>(I)V

    sget-object v5, Lm3/c;->a:LI2/b;

    invoke-virtual {v5}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/text/DateFormat;

    invoke-virtual {v5, v3, v4}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object v5

    invoke-virtual {v4}, Ljava/text/ParsePosition;->getIndex()I

    move-result v7

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v8

    if-ne v7, v8, :cond_1

    move-object v6, v5

    goto :goto_4

    :cond_1
    sget-object v5, Lm3/c;->b:[Ljava/lang/String;

    monitor-enter v5

    :try_start_0
    array-length v7, v5

    move v8, v1

    :goto_1
    if-ge v8, v7, :cond_4

    sget-object v9, Lm3/c;->c:[Ljava/text/DateFormat;

    aget-object v10, v9, v8

    if-nez v10, :cond_2

    new-instance v10, Ljava/text/SimpleDateFormat;

    sget-object v11, Lm3/c;->b:[Ljava/lang/String;

    aget-object v11, v11, v8

    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v10, v11, v12}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sget-object v11, Li3/b;->e:Ljava/util/TimeZone;

    invoke-virtual {v10, v11}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    aput-object v10, v9, v8

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v4, v1}, Ljava/text/ParsePosition;->setIndex(I)V

    invoke-virtual {v10, v3, v4}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object v9

    invoke-virtual {v4}, Ljava/text/ParsePosition;->getIndex()I

    move-result v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v10, :cond_3

    monitor-exit v5

    move-object v6, v9

    goto :goto_4

    :cond_3
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_4
    monitor-exit v5

    goto :goto_4

    :goto_3
    monitor-exit v5

    throw p1

    :cond_5
    :goto_4
    iput-object v6, p0, LO1/c;->c:Ljava/util/Date;

    invoke-virtual {p2, v2}, Lh3/m;->i(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LO1/c;->d:Ljava/lang/String;

    goto/16 :goto_e

    :cond_6
    const-string v4, "Expires"

    invoke-static {v3, v4}, LN2/v;->m0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-virtual {p2, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_c

    sget-object v4, Lm3/c;->a:LI2/b;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_7

    goto :goto_8

    :cond_7
    new-instance v4, Ljava/text/ParsePosition;

    invoke-direct {v4, v1}, Ljava/text/ParsePosition;-><init>(I)V

    sget-object v5, Lm3/c;->a:LI2/b;

    invoke-virtual {v5}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/text/DateFormat;

    invoke-virtual {v5, v3, v4}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object v5

    invoke-virtual {v4}, Ljava/text/ParsePosition;->getIndex()I

    move-result v7

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v8

    if-ne v7, v8, :cond_8

    move-object v6, v5

    goto :goto_8

    :cond_8
    sget-object v5, Lm3/c;->b:[Ljava/lang/String;

    monitor-enter v5

    :try_start_1
    array-length v7, v5

    move v8, v1

    :goto_5
    if-ge v8, v7, :cond_b

    sget-object v9, Lm3/c;->c:[Ljava/text/DateFormat;

    aget-object v10, v9, v8

    if-nez v10, :cond_9

    new-instance v10, Ljava/text/SimpleDateFormat;

    sget-object v11, Lm3/c;->b:[Ljava/lang/String;

    aget-object v11, v11, v8

    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v10, v11, v12}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sget-object v11, Li3/b;->e:Ljava/util/TimeZone;

    invoke-virtual {v10, v11}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    aput-object v10, v9, v8

    goto :goto_6

    :catchall_1
    move-exception p1

    goto :goto_7

    :cond_9
    :goto_6
    invoke-virtual {v4, v1}, Ljava/text/ParsePosition;->setIndex(I)V

    invoke-virtual {v10, v3, v4}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object v9

    invoke-virtual {v4}, Ljava/text/ParsePosition;->getIndex()I

    move-result v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v10, :cond_a

    monitor-exit v5

    move-object v6, v9

    goto :goto_8

    :cond_a
    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    :cond_b
    monitor-exit v5

    goto :goto_8

    :goto_7
    monitor-exit v5

    throw p1

    :cond_c
    :goto_8
    iput-object v6, p0, LO1/c;->g:Ljava/util/Date;

    goto/16 :goto_e

    :cond_d
    const-string v4, "Last-Modified"

    invoke-static {v3, v4}, LN2/v;->m0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_14

    invoke-virtual {p2, v4}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_13

    sget-object v4, Lm3/c;->a:LI2/b;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_e

    goto :goto_c

    :cond_e
    new-instance v4, Ljava/text/ParsePosition;

    invoke-direct {v4, v1}, Ljava/text/ParsePosition;-><init>(I)V

    sget-object v5, Lm3/c;->a:LI2/b;

    invoke-virtual {v5}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/text/DateFormat;

    invoke-virtual {v5, v3, v4}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object v5

    invoke-virtual {v4}, Ljava/text/ParsePosition;->getIndex()I

    move-result v7

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v8

    if-ne v7, v8, :cond_f

    move-object v6, v5

    goto :goto_c

    :cond_f
    sget-object v5, Lm3/c;->b:[Ljava/lang/String;

    monitor-enter v5

    :try_start_2
    array-length v7, v5

    move v8, v1

    :goto_9
    if-ge v8, v7, :cond_12

    sget-object v9, Lm3/c;->c:[Ljava/text/DateFormat;

    aget-object v10, v9, v8

    if-nez v10, :cond_10

    new-instance v10, Ljava/text/SimpleDateFormat;

    sget-object v11, Lm3/c;->b:[Ljava/lang/String;

    aget-object v11, v11, v8

    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v10, v11, v12}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sget-object v11, Li3/b;->e:Ljava/util/TimeZone;

    invoke-virtual {v10, v11}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    aput-object v10, v9, v8

    goto :goto_a

    :catchall_2
    move-exception p1

    goto :goto_b

    :cond_10
    :goto_a
    invoke-virtual {v4, v1}, Ljava/text/ParsePosition;->setIndex(I)V

    invoke-virtual {v10, v3, v4}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object v9

    invoke-virtual {v4}, Ljava/text/ParsePosition;->getIndex()I

    move-result v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-eqz v10, :cond_11

    monitor-exit v5

    move-object v6, v9

    goto :goto_c

    :cond_11
    add-int/lit8 v8, v8, 0x1

    goto :goto_9

    :cond_12
    monitor-exit v5

    goto :goto_c

    :goto_b
    monitor-exit v5

    throw p1

    :cond_13
    :goto_c
    iput-object v6, p0, LO1/c;->e:Ljava/util/Date;

    invoke-virtual {p2, v2}, Lh3/m;->i(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LO1/c;->f:Ljava/lang/String;

    goto :goto_e

    :cond_14
    const-string v4, "ETag"

    invoke-static {v3, v4}, LN2/v;->m0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_15

    invoke-virtual {p2, v2}, Lh3/m;->i(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LO1/c;->j:Ljava/lang/String;

    goto :goto_e

    :cond_15
    const-string v4, "Age"

    invoke-static {v3, v4}, LN2/v;->m0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_19

    invoke-virtual {p2, v2}, Lh3/m;->i(I)Ljava/lang/String;

    move-result-object v3

    sget-object v4, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    invoke-static {v3}, LN2/v;->u0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v3

    if-eqz v3, :cond_18

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    const-wide/32 v5, 0x7fffffff

    cmp-long v5, v3, v5

    if-lez v5, :cond_16

    const v3, 0x7fffffff

    goto :goto_d

    :cond_16
    const-wide/16 v5, 0x0

    cmp-long v5, v3, v5

    if-gez v5, :cond_17

    move v3, v1

    goto :goto_d

    :cond_17
    long-to-int v3, v3

    goto :goto_d

    :cond_18
    move v3, p1

    :goto_d
    iput v3, p0, LO1/c;->k:I

    :cond_19
    :goto_e
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_0

    :cond_1a
    return-void
.end method


# virtual methods
.method public final a()LO1/d;
    .locals 23

    move-object/from16 v0, p0

    iget-object v1, v0, LO1/c;->a:Lh3/u;

    const/4 v2, 0x0

    iget-object v3, v0, LO1/c;->b:LO1/b;

    if-nez v3, :cond_0

    new-instance v3, LO1/d;

    invoke-direct {v3, v1, v2}, LO1/d;-><init>(Lh3/u;LO1/b;)V

    return-object v3

    :cond_0
    iget-object v4, v1, Lh3/u;->a:Lh3/o;

    iget-boolean v5, v4, Lh3/o;->i:Z

    if-eqz v5, :cond_1

    iget-boolean v5, v3, LO1/b;->e:Z

    if-nez v5, :cond_1

    new-instance v3, LO1/d;

    invoke-direct {v3, v1, v2}, LO1/d;-><init>(Lh3/u;LO1/b;)V

    return-object v3

    :cond_1
    iget-object v5, v3, LO1/b;->a:Ljava/lang/Object;

    invoke-interface {v5}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lh3/c;

    invoke-virtual {v1}, Lh3/u;->a()Lh3/c;

    move-result-object v7

    iget-boolean v7, v7, Lh3/c;->b:Z

    if-nez v7, :cond_15

    invoke-interface {v5}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lh3/c;

    iget-boolean v7, v7, Lh3/c;->b:Z

    if-nez v7, :cond_15

    const-string v7, "Vary"

    iget-object v8, v3, LO1/b;->f:Lh3/m;

    invoke-virtual {v8, v7}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "*"

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_15

    invoke-virtual {v1}, Lh3/u;->a()Lh3/c;

    move-result-object v7

    iget-boolean v8, v7, Lh3/c;->a:Z

    if-nez v8, :cond_14

    iget-object v8, v1, Lh3/u;->c:Lh3/m;

    const-string v9, "If-Modified-Since"

    invoke-virtual {v8, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_14

    const-string v10, "If-None-Match"

    invoke-virtual {v8, v10}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_2

    goto/16 :goto_9

    :cond_2
    iget-wide v11, v0, LO1/c;->i:J

    iget-object v8, v0, LO1/c;->c:Ljava/util/Date;

    const-wide/16 v13, 0x0

    if-eqz v8, :cond_3

    invoke-virtual {v8}, Ljava/util/Date;->getTime()J

    move-result-wide v15

    move-object/from16 v17, v3

    sub-long v2, v11, v15

    invoke-static {v13, v14, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    goto :goto_0

    :cond_3
    move-object/from16 v17, v3

    move-wide v2, v13

    :goto_0
    iget v15, v0, LO1/c;->k:I

    const/4 v13, -0x1

    if-eq v15, v13, :cond_4

    sget-object v14, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    move-object/from16 v16, v9

    move-object/from16 v20, v10

    int-to-long v9, v15

    invoke-virtual {v14, v9, v10}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v9

    invoke-static {v2, v3, v9, v10}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    goto :goto_1

    :cond_4
    move-object/from16 v16, v9

    move-object/from16 v20, v10

    :goto_1
    iget-wide v9, v0, LO1/c;->h:J

    sub-long v14, v11, v9

    sget-object v21, LS1/m;->a:LS1/l;

    invoke-virtual/range {v21 .. v21}, LS1/l;->a()Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Ljava/lang/Number;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Number;->longValue()J

    move-result-wide v21

    sub-long v21, v21, v11

    add-long/2addr v2, v14

    add-long v2, v2, v21

    invoke-interface {v5}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh3/c;

    iget v5, v5, Lh3/c;->c:I

    iget-object v14, v0, LO1/c;->e:Ljava/util/Date;

    if-eq v5, v13, :cond_5

    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    int-to-long v9, v5

    invoke-virtual {v4, v9, v10}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    :goto_2
    move-wide v9, v4

    const-wide/16 v4, 0x0

    goto :goto_4

    :cond_5
    iget-object v5, v0, LO1/c;->g:Ljava/util/Date;

    if-eqz v5, :cond_8

    if-eqz v8, :cond_6

    invoke-virtual {v8}, Ljava/util/Date;->getTime()J

    move-result-wide v11

    :cond_6
    invoke-virtual {v5}, Ljava/util/Date;->getTime()J

    move-result-wide v4

    sub-long/2addr v4, v11

    const-wide/16 v9, 0x0

    cmp-long v11, v4, v9

    if-lez v11, :cond_7

    goto :goto_2

    :cond_7
    const-wide/16 v4, 0x0

    goto :goto_2

    :cond_8
    if-eqz v14, :cond_b

    iget-object v4, v4, Lh3/o;->f:Ljava/util/ArrayList;

    if-nez v4, :cond_9

    const/4 v4, 0x0

    goto :goto_3

    :cond_9
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {v4, v5}, Lh3/b;->g(Ljava/util/ArrayList;Ljava/lang/StringBuilder;)V

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_3
    if-nez v4, :cond_b

    if-eqz v8, :cond_a

    invoke-virtual {v8}, Ljava/util/Date;->getTime()J

    move-result-wide v9

    :cond_a
    invoke-virtual {v14}, Ljava/util/Date;->getTime()J

    move-result-wide v4

    sub-long/2addr v9, v4

    const-wide/16 v4, 0x0

    cmp-long v11, v9, v4

    if-lez v11, :cond_c

    const/16 v11, 0xa

    int-to-long v11, v11

    div-long/2addr v9, v11

    goto :goto_4

    :cond_b
    const-wide/16 v4, 0x0

    :cond_c
    move-wide v9, v4

    :goto_4
    iget v11, v7, Lh3/c;->c:I

    if-eq v11, v13, :cond_d

    sget-object v12, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    int-to-long v4, v11

    invoke-virtual {v12, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    invoke-static {v9, v10, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v9

    :cond_d
    iget v4, v7, Lh3/c;->i:I

    if-eq v4, v13, :cond_e

    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    int-to-long v11, v4

    invoke-virtual {v5, v11, v12}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    goto :goto_5

    :cond_e
    const-wide/16 v4, 0x0

    :goto_5
    iget-boolean v11, v6, Lh3/c;->g:Z

    if-nez v11, :cond_f

    iget v7, v7, Lh3/c;->h:I

    if-eq v7, v13, :cond_f

    sget-object v11, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    int-to-long v12, v7

    invoke-virtual {v11, v12, v13}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v11

    move-wide/from16 v18, v11

    goto :goto_6

    :cond_f
    const-wide/16 v18, 0x0

    :goto_6
    iget-boolean v6, v6, Lh3/c;->a:Z

    if-nez v6, :cond_10

    add-long/2addr v2, v4

    add-long v9, v9, v18

    cmp-long v2, v2, v9

    if-gez v2, :cond_10

    new-instance v1, LO1/d;

    move-object/from16 v3, v17

    const/4 v2, 0x0

    invoke-direct {v1, v2, v3}, LO1/d;-><init>(Lh3/u;LO1/b;)V

    return-object v1

    :cond_10
    move-object/from16 v3, v17

    iget-object v2, v0, LO1/c;->j:Ljava/lang/String;

    if-eqz v2, :cond_11

    move-object/from16 v9, v20

    goto :goto_8

    :cond_11
    if-eqz v14, :cond_12

    iget-object v2, v0, LO1/c;->f:Ljava/lang/String;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    :goto_7
    move-object/from16 v9, v16

    goto :goto_8

    :cond_12
    if-eqz v8, :cond_13

    iget-object v2, v0, LO1/c;->d:Ljava/lang/String;

    invoke-static {v2}, LE2/l;->b(Ljava/lang/Object;)V

    goto :goto_7

    :goto_8
    invoke-virtual {v1}, Lh3/u;->b()LD0/p;

    move-result-object v1

    iget-object v4, v1, LD0/p;->g:Ljava/lang/Object;

    check-cast v4, LE2/z;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, Le1/f;->g(Ljava/lang/String;)V

    invoke-static {v2, v9}, Le1/f;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, v9, v2}, LE2/z;->a(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, LD0/p;->h()Lh3/u;

    move-result-object v1

    new-instance v2, LO1/d;

    invoke-direct {v2, v1, v3}, LO1/d;-><init>(Lh3/u;LO1/b;)V

    return-object v2

    :cond_13
    new-instance v2, LO1/d;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, LO1/d;-><init>(Lh3/u;LO1/b;)V

    return-object v2

    :cond_14
    :goto_9
    move-object v3, v2

    new-instance v2, LO1/d;

    invoke-direct {v2, v1, v3}, LO1/d;-><init>(Lh3/u;LO1/b;)V

    return-object v2

    :cond_15
    move-object v3, v2

    new-instance v2, LO1/d;

    invoke-direct {v2, v1, v3}, LO1/d;-><init>(Lh3/u;LO1/b;)V

    return-object v2
.end method
