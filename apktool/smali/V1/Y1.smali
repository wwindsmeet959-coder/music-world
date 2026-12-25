.class public final LV1/Y1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD2/c;Lcom/ar/music/app/data/LyricCue;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LV1/Y1;->d:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/Y1;->e:Ljava/lang/Object;

    iput-object p2, p0, LV1/Y1;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lo3/o;Lo3/s;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LV1/Y1;->d:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV1/Y1;->f:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, LV1/Y1;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget v0, p0, LV1/Y1;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/Y1;->f:Ljava/lang/Object;

    check-cast v0, Lo3/o;

    iget-object v1, p0, LV1/Y1;->e:Ljava/lang/Object;

    check-cast v1, Lo3/s;

    const/4 v2, 0x1

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {v1, v2, p0}, Lo3/s;->b(ZLV1/Y1;)Z

    move-result v4

    if-eqz v4, :cond_1

    :cond_0
    const/4 v4, 0x0

    invoke-virtual {v1, v4, p0}, Lo3/s;->b(ZLV1/Y1;)Z

    move-result v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v4, :cond_0

    const/16 v4, 0x9

    invoke-virtual {v0, v2, v4, v3}, Lo3/o;->b(IILjava/io/IOException;)V

    :goto_0
    invoke-static {v1}, Li3/b;->d(Ljava/io/Closeable;)V

    goto :goto_3

    :catchall_0
    move-exception v2

    goto :goto_1

    :catch_0
    move-exception v2

    goto :goto_2

    :cond_1
    :try_start_1
    new-instance v2, Ljava/io/IOException;

    const-string v4, "Required SETTINGS preface not received"

    invoke-direct {v2, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    const/4 v4, 0x3

    invoke-virtual {v0, v4, v4, v3}, Lo3/o;->b(IILjava/io/IOException;)V

    invoke-static {v1}, Li3/b;->d(Ljava/io/Closeable;)V

    throw v2

    :goto_2
    const/4 v3, 0x2

    invoke-virtual {v0, v3, v3, v2}, Lo3/o;->b(IILjava/io/IOException;)V

    goto :goto_0

    :goto_3
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LV1/Y1;->f:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/data/LyricCue;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LyricCue;->getStartMs()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x408f400000000000L    # 1000.0

    div-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    iget-object v1, p0, LV1/Y1;->e:Ljava/lang/Object;

    check-cast v1, LD2/c;

    invoke-interface {v1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
