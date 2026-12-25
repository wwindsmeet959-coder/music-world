.class final Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/remote/ArApi;->downloadToFile(Lcom/ar/music/app/data/Track;Ljava/io/File;LD2/c;Lu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lw2/i;",
        "LD2/e;"
    }
.end annotation

.annotation runtime Lw2/e;
    c = "com.ar.music.app.data.remote.ArApi$downloadToFile$2"
    f = "ArApi.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field final synthetic $dest:Ljava/io/File;

.field final synthetic $onProgress:LD2/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD2/c;"
        }
    .end annotation
.end field

.field final synthetic $track:Lcom/ar/music/app/data/Track;

.field label:I

.field final synthetic this$0:Lcom/ar/music/app/data/remote/ArApi;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/Track;Ljava/io/File;Lcom/ar/music/app/data/remote/ArApi;LD2/c;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/Track;",
            "Ljava/io/File;",
            "Lcom/ar/music/app/data/remote/ArApi;",
            "LD2/c;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$track:Lcom/ar/music/app/data/Track;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iput-object p4, p0, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$onProgress:LD2/c;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lu2/d;)Lu2/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lu2/d;",
            ")",
            "Lu2/d;"
        }
    .end annotation

    new-instance p1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$track:Lcom/ar/music/app/data/Track;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    iget-object v4, p0, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$onProgress:LD2/c;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;-><init>(Lcom/ar/music/app/data/Track;Ljava/io/File;Lcom/ar/music/app/data/remote/ArApi;LD2/c;Lu2/d;)V

    return-object p1
.end method

.method public final invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQ2/w;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->create(Ljava/lang/Object;Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;

    sget-object p2, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, p2}, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LQ2/w;

    check-cast p2, Lu2/d;

    invoke-virtual {p0, p1, p2}, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->invoke(LQ2/w;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    move-object/from16 v1, p0

    const-string v2, "network"

    const-string v3, "Could not download this track. Check your connection and try again."

    iget v0, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->label:I

    if-nez v0, :cond_17

    invoke-static/range {p1 .. p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getVideoId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$track:Lcom/ar/music/app/data/Track;

    invoke-virtual {v0}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v0

    const-string v4, "ytm-"

    invoke-static {v0, v4}, LN2/o;->O0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v4, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-virtual {v4}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/io/File;->mkdirs()Z

    :cond_1
    new-instance v10, Ljava/io/File;

    iget-object v4, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-virtual {v4}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v4

    iget-object v5, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    const-string v6, ".part"

    invoke-static {v5, v6}, LB/j;->i(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v10, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iget-object v4, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {v4}, Lcom/ar/music/app/data/remote/ArApi;->access$getResolver$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/StreamResolver;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v9, 0x0

    move-object v5, v0

    invoke-static/range {v4 .. v9}, Lcom/ar/music/app/data/remote/StreamResolver;->resolve$default(Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object v4

    instance-of v5, v4, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    if-eqz v5, :cond_15

    check-cast v4, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;->getStream()Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object v4

    const/4 v11, 0x0

    move v5, v11

    :goto_0
    :try_start_0
    new-instance v6, LD0/p;

    invoke-direct {v6}, LD0/p;-><init>()V

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/ResolvedStream;->getUrl()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, LD0/p;->q(Ljava/lang/String;)V

    const-string v7, "User-Agent"

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/ResolvedStream;->getUserAgent()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v7, v8}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v7, "Accept-Encoding"

    const-string v8, "identity"

    invoke-virtual {v6, v7, v8}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v7, "Accept"

    const-string v8, "*/*"

    invoke-virtual {v6, v7, v8}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string v7, "GET"

    const/4 v13, 0x0

    invoke-virtual {v6, v7, v13}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    invoke-virtual {v6}, LD0/p;->h()Lh3/u;

    move-result-object v6

    iget-object v7, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {v7}, Lcom/ar/music/app/data/remote/ArApi;->access$getClient$p(Lcom/ar/music/app/data/remote/ArApi;)Lh3/s;

    move-result-object v7

    invoke-virtual {v7, v6}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object v6
    :try_end_0
    .catch Lcom/ar/music/app/data/remote/ArApiException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    :try_start_1
    invoke-virtual {v6}, Ll3/h;->e()Lh3/w;

    move-result-object v14
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2

    const/16 v6, 0x193

    iget v7, v14, Lh3/w;->g:I

    if-eq v7, v6, :cond_2

    const/16 v6, 0x19a

    if-eq v7, v6, :cond_2

    const/16 v6, 0x194

    if-ne v7, v6, :cond_5

    :cond_2
    if-nez v5, :cond_5

    add-int/lit8 v15, v5, 0x1

    :try_start_2
    iget-object v4, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {v4}, Lcom/ar/music/app/data/remote/ArApi;->access$getResolver$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/StreamResolver;

    move-result-object v4

    invoke-virtual {v4, v0}, Lcom/ar/music/app/data/remote/StreamResolver;->forgetStream(Ljava/lang/String;)V

    iget-object v4, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {v4}, Lcom/ar/music/app/data/remote/ArApi;->access$getResolver$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/StreamResolver;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v9, 0x0

    move-object v5, v0

    invoke-static/range {v4 .. v9}, Lcom/ar/music/app/data/remote/StreamResolver;->resolve$default(Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object v4

    instance-of v5, v4, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    if-eqz v5, :cond_3

    check-cast v4, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;->getStream()Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object v4

    const/4 v5, 0x1

    move-object/from16 v16, v2

    goto/16 :goto_8

    :catchall_0
    move-exception v0

    move-object/from16 v16, v2

    goto/16 :goto_d

    :cond_3
    instance-of v0, v4, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    if-eqz v0, :cond_4

    iget-object v0, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    check-cast v4, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->getError()Lcom/ar/music/app/data/remote/StreamFailure;

    move-result-object v4

    invoke-static {v0, v4}, Lcom/ar/music/app/data/remote/ArApi;->access$mapStreamError(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/StreamFailure;)Lcom/ar/music/app/data/remote/ArApiException;

    move-result-object v0

    throw v0

    :cond_4
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_5
    invoke-virtual {v14}, Lh3/w;->c()Z

    move-result v6

    if-eqz v6, :cond_11

    iget-object v6, v14, Lh3/w;->j:LH1/n;

    if-eqz v6, :cond_10

    invoke-virtual {v6}, LH1/n;->b()J

    move-result-wide v7

    new-instance v9, Ljava/lang/Long;

    invoke-direct {v9, v7, v8}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v9}, Ljava/lang/Number;->longValue()J

    move-result-wide v7

    const-wide/16 v15, 0x0

    cmp-long v7, v7, v15

    if-lez v7, :cond_6

    goto :goto_1

    :cond_6
    move-object v9, v13

    :goto_1
    if-eqz v9, :cond_7

    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    goto :goto_2

    :cond_7
    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/ResolvedStream;->getContentLength()Ljava/lang/Long;

    move-result-object v7

    if-eqz v7, :cond_8

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    goto :goto_2

    :cond_8
    const-wide/16 v7, -0x1

    :goto_2
    invoke-virtual {v6}, LH1/n;->i()Lu3/j;

    move-result-object v6

    invoke-interface {v6}, Lu3/j;->Q()Ljava/io/InputStream;

    move-result-object v6

    iget-object v9, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$onProgress:LD2/c;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    new-instance v12, Ljava/io/FileOutputStream;

    invoke-direct {v12, v10}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_7

    const/high16 v13, 0x10000

    :try_start_4
    new-array v13, v13, [B

    move-wide/from16 v18, v15

    move-wide/from16 v20, v18

    :goto_3
    invoke-virtual {v6, v13}, Ljava/io/InputStream;->read([B)I

    move-result v15
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    move-object/from16 v16, v2

    if-ltz v15, :cond_b

    :try_start_5
    invoke-virtual {v12, v13, v11, v15}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    move-object/from16 v24, v12

    int-to-long v11, v15

    add-long v11, v18, v11

    :try_start_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v18

    sub-long v25, v18, v20

    const-wide/16 v27, 0xb4

    cmp-long v15, v25, v27

    if-lez v15, :cond_a

    const-wide/16 v22, 0x0

    cmp-long v15, v7, v22

    if-lez v15, :cond_9

    long-to-float v15, v11

    long-to-float v2, v7

    div-float/2addr v15, v2

    const/4 v2, 0x0

    move-wide/from16 v26, v7

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-static {v15, v2, v7}, LE1/b;->B(FFF)F

    move-result v2

    goto :goto_5

    :catchall_1
    move-exception v0

    :goto_4
    move-object v2, v0

    move-object/from16 v7, v24

    goto/16 :goto_b

    :cond_9
    move-wide/from16 v26, v7

    const/high16 v2, -0x40800000    # -1.0f

    :goto_5
    new-instance v7, Ljava/lang/Float;

    invoke-direct {v7, v2}, Ljava/lang/Float;-><init>(F)V

    invoke-interface {v9, v7}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    move-object/from16 v2, v16

    move-wide/from16 v20, v18

    move-wide/from16 v7, v26

    move-wide/from16 v18, v11

    :goto_6
    move-object/from16 v12, v24

    const/4 v11, 0x0

    goto :goto_3

    :cond_a
    move-wide/from16 v18, v11

    move-object/from16 v2, v16

    goto :goto_6

    :catchall_2
    move-exception v0

    move-object/from16 v24, v12

    goto :goto_4

    :cond_b
    move-object v7, v12

    const/4 v2, 0x0

    :try_start_7
    invoke-static {v7, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :try_start_8
    invoke-static {v6, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    const-wide/16 v6, 0x0

    cmp-long v2, v18, v6

    if-lez v2, :cond_f

    iget-object v2, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result v2

    if-eqz v2, :cond_c

    iget-object v2, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    goto :goto_7

    :catchall_3
    move-exception v0

    goto/16 :goto_d

    :cond_c
    :goto_7
    iget-object v2, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-virtual {v10, v2}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v2

    if-nez v2, :cond_d

    iget-object v2, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-static {v10, v2}, LB2/c;->f0(Ljava/io/File;Ljava/io/File;)V

    invoke-virtual {v10}, Ljava/io/File;->delete()Z

    :cond_d
    iget-object v2, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$onProgress:LD2/c;

    new-instance v6, Ljava/lang/Float;

    const/high16 v7, 0x3f800000    # 1.0f

    invoke-direct {v6, v7}, Ljava/lang/Float;-><init>(F)V

    invoke-interface {v2, v6}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v13, Lcom/ar/music/app/data/remote/DownloadedAudio;

    iget-object v2, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/ResolvedStream;->getMimeType()Ljava/lang/String;

    move-result-object v19

    iget-object v6, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {v6, v4}, Lcom/ar/music/app/data/remote/ArApi;->access$qualityLabel(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/ResolvedStream;)Ljava/lang/String;

    move-result-object v20

    iget-object v6, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->$dest:Ljava/io/File;

    invoke-virtual {v6}, Ljava/io/File;->length()J

    move-result-wide v21

    move-object/from16 v17, v13

    move-object/from16 v18, v2

    invoke-direct/range {v17 .. v22}, Lcom/ar/music/app/data/remote/DownloadedAudio;-><init>(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;J)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    move v15, v5

    const/4 v5, 0x0

    :goto_8
    :try_start_9
    invoke-virtual {v14}, Lh3/w;->close()V
    :try_end_9
    .catch Lcom/ar/music/app/data/remote/ArApiException; {:try_start_9 .. :try_end_9} :catch_1
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0

    if-nez v5, :cond_e

    if-eqz v13, :cond_e

    return-object v13

    :cond_e
    move v5, v15

    :goto_9
    move-object/from16 v2, v16

    const/4 v11, 0x0

    goto/16 :goto_0

    :catch_0
    move-object/from16 v4, v16

    goto/16 :goto_e

    :catch_1
    move-exception v0

    goto/16 :goto_f

    :cond_f
    :try_start_a
    new-instance v0, Lcom/ar/music/app/data/remote/ArApiException;

    const-string v5, "The download returned an empty file."

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v9, 0x0

    move-object v4, v0

    invoke-direct/range {v4 .. v9}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILE2/g;)V

    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    :catchall_4
    move-exception v0

    :goto_a
    move-object v2, v0

    goto :goto_c

    :catchall_5
    move-exception v0

    move-object/from16 v16, v2

    move-object v7, v12

    move-object v2, v0

    :goto_b
    :try_start_b
    throw v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    :catchall_6
    move-exception v0

    move-object v4, v0

    :try_start_c
    invoke-static {v7, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v4
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    :catchall_7
    move-exception v0

    move-object/from16 v16, v2

    goto :goto_a

    :goto_c
    :try_start_d
    throw v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    :catchall_8
    move-exception v0

    move-object v4, v0

    :try_start_e
    invoke-static {v6, v2}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v4

    :cond_10
    move-object/from16 v16, v2

    new-instance v0, Lcom/ar/music/app/data/remote/ArApiException;

    const-string v5, "The download returned an empty file."

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v9, 0x0

    move-object v4, v0

    invoke-direct/range {v4 .. v9}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILE2/g;)V

    throw v0

    :cond_11
    move-object/from16 v16, v2

    new-instance v0, Lcom/ar/music/app/data/remote/ArApiException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "The download source answered "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ". Try again shortly."

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/Integer;

    const/16 v5, 0x1f6

    invoke-direct {v4, v5}, Ljava/lang/Integer;-><init>(I)V

    const-string v5, "upstream"

    invoke-direct {v0, v2, v4, v5}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    throw v0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    :goto_d
    :try_start_f
    invoke-virtual {v14}, Lh3/w;->close()V

    throw v0

    :catch_2
    move-object/from16 v16, v2

    if-nez v5, :cond_14

    add-int/lit8 v2, v5, 0x1

    iget-object v4, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {v4}, Lcom/ar/music/app/data/remote/ArApi;->access$getResolver$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/StreamResolver;

    move-result-object v4

    invoke-virtual {v4, v0}, Lcom/ar/music/app/data/remote/StreamResolver;->forgetStream(Ljava/lang/String;)V

    iget-object v4, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    invoke-static {v4}, Lcom/ar/music/app/data/remote/ArApi;->access$getResolver$p(Lcom/ar/music/app/data/remote/ArApi;)Lcom/ar/music/app/data/remote/StreamResolver;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x6

    const/4 v9, 0x0

    move-object v5, v0

    invoke-static/range {v4 .. v9}, Lcom/ar/music/app/data/remote/StreamResolver;->resolve$default(Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object v4

    instance-of v5, v4, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    if-eqz v5, :cond_12

    check-cast v4, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;->getStream()Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object v4

    move v5, v2

    goto/16 :goto_9

    :cond_12
    instance-of v0, v4, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    if-eqz v0, :cond_13

    iget-object v0, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    check-cast v4, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->getError()Lcom/ar/music/app/data/remote/StreamFailure;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/ar/music/app/data/remote/ArApi;->access$mapStreamError(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/StreamFailure;)Lcom/ar/music/app/data/remote/ArApiException;

    move-result-object v0

    throw v0

    :cond_13
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_14
    new-instance v0, Lcom/ar/music/app/data/remote/ArApiException;

    new-instance v2, Ljava/lang/Integer;

    const/16 v4, 0x1f7

    invoke-direct {v2, v4}, Ljava/lang/Integer;-><init>(I)V
    :try_end_f
    .catch Lcom/ar/music/app/data/remote/ArApiException; {:try_start_f .. :try_end_f} :catch_1
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_0

    move-object/from16 v4, v16

    :try_start_10
    invoke-direct {v0, v3, v2, v4}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    throw v0
    :try_end_10
    .catch Lcom/ar/music/app/data/remote/ArApiException; {:try_start_10 .. :try_end_10} :catch_1
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_4

    :catch_3
    move-object v4, v2

    :catch_4
    :goto_e
    invoke-virtual {v10}, Ljava/io/File;->delete()Z

    new-instance v0, Lcom/ar/music/app/data/remote/ArApiException;

    new-instance v2, Ljava/lang/Integer;

    const/16 v5, 0x1f7

    invoke-direct {v2, v5}, Ljava/lang/Integer;-><init>(I)V

    invoke-direct {v0, v3, v2, v4}, Lcom/ar/music/app/data/remote/ArApiException;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    throw v0

    :goto_f
    invoke-virtual {v10}, Ljava/io/File;->delete()Z

    throw v0

    :cond_15
    instance-of v0, v4, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    if-eqz v0, :cond_16

    iget-object v0, v1, Lcom/ar/music/app/data/remote/ArApi$downloadToFile$2;->this$0:Lcom/ar/music/app/data/remote/ArApi;

    check-cast v4, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-virtual {v4}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->getError()Lcom/ar/music/app/data/remote/StreamFailure;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/ar/music/app/data/remote/ArApi;->access$mapStreamError(Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/remote/StreamFailure;)Lcom/ar/music/app/data/remote/ArApiException;

    move-result-object v0

    throw v0

    :cond_16
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_17
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
