.class final Lcom/ar/music/app/playback/ArStreamDataSource;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/datasource/DataSource;


# instance fields
.field private bytesRemaining:J

.field private final client:Lh3/s;

.field private currentUri:Landroid/net/Uri;

.field private delegate:Landroidx/media3/datasource/DataSource;

.field private input:Ljava/io/InputStream;

.field private final listeners:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/datasource/TransferListener;",
            ">;"
        }
    .end annotation
.end field

.field private final resolver:Lcom/ar/music/app/data/remote/StreamResolver;

.field private response:Lh3/w;

.field private transferSpec:Landroidx/media3/datasource/DataSpec;

.field private transferStarted:Z


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/StreamResolver;Lh3/s;)V
    .locals 1

    const-string v0, "resolver"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "client"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    iput-object p2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->client:Lh3/s;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->listeners:Ljava/util/List;

    sget-object p1, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    const-string p2, "EMPTY"

    invoke-static {p2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->currentUri:Landroid/net/Uri;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->bytesRemaining:J

    return-void
.end method

.method private final buildRequest(Lcom/ar/music/app/data/remote/ResolvedStream;Landroidx/media3/datasource/DataSpec;)Lq2/i;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/remote/ResolvedStream;",
            "Landroidx/media3/datasource/DataSpec;",
            ")",
            "Lq2/i;"
        }
    .end annotation

    iget-wide v0, p2, Landroidx/media3/datasource/DataSpec;->position:J

    iget-wide v2, p2, Landroidx/media3/datasource/DataSpec;->length:J

    new-instance p2, LD0/p;

    invoke-direct {p2}, LD0/p;-><init>()V

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/ResolvedStream;->getUrl()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2, v4}, LD0/p;->q(Ljava/lang/String;)V

    const-string v4, "User-Agent"

    invoke-virtual {p1}, Lcom/ar/music/app/data/remote/ResolvedStream;->getUserAgent()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v4, p1}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "Accept-Encoding"

    const-string v4, "identity"

    invoke-virtual {p2, p1, v4}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "Accept"

    const-string v4, "*/*"

    invoke-virtual {p2, p1, v4}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const-wide/16 v4, -0x1

    cmp-long p1, v2, v4

    const-string v4, "-"

    const-string v5, "bytes="

    const-string v6, "Range"

    const-wide/16 v7, 0x0

    if-eqz p1, :cond_0

    cmp-long p1, v2, v7

    if-ltz p1, :cond_0

    add-long/2addr v2, v0

    const-wide/16 v7, 0x1

    sub-long/2addr v2, v7

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v6, p1}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    cmp-long p1, v0, v7

    if-lez p1, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v6, p1}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_0
    const-string p1, "GET"

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    invoke-virtual {p2}, LD0/p;->h()Lh3/u;

    move-result-object p1

    iget-object p2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->client:Lh3/s;

    invoke-virtual {p2, p1}, Lh3/s;->a(Lh3/u;)Ll3/h;

    move-result-object p2

    new-instance v0, Lq2/i;

    invoke-direct {v0, p1, p2}, Lq2/i;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method


# virtual methods
.method public addTransferListener(Landroidx/media3/datasource/TransferListener;)V
    .locals 1

    const-string v0, "transferListener"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->listeners:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public close()V
    .locals 5

    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->delegate:Landroidx/media3/datasource/DataSource;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iput-object v1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->delegate:Landroidx/media3/datasource/DataSource;

    invoke-interface {v0}, Landroidx/media3/datasource/DataSource;->close()V

    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->input:Ljava/io/InputStream;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    iput-object v1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->input:Ljava/io/InputStream;

    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->response:Lh3/w;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lh3/w;->close()V

    :cond_2
    iput-object v1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->response:Lh3/w;

    iget-boolean v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->transferStarted:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->transferStarted:Z

    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->transferSpec:Landroidx/media3/datasource/DataSpec;

    if-eqz v0, :cond_3

    iget-object v2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->listeners:Ljava/util/List;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/datasource/TransferListener;

    const/4 v4, 0x1

    invoke-interface {v3, p0, v0, v4}, Landroidx/media3/datasource/TransferListener;->onTransferEnd(Landroidx/media3/datasource/DataSource;Landroidx/media3/datasource/DataSpec;Z)V

    goto :goto_0

    :cond_3
    iput-object v1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->transferSpec:Landroidx/media3/datasource/DataSpec;

    return-void
.end method

.method public getUri()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->currentUri:Landroid/net/Uri;

    return-object v0
.end method

.method public open(Landroidx/media3/datasource/DataSpec;)J
    .locals 11

    const-string v0, "dataSpec"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p1, Landroidx/media3/datasource/DataSpec;->uri:Landroid/net/Uri;

    iput-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->currentUri:Landroid/net/Uri;

    iput-object p1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->transferSpec:Landroidx/media3/datasource/DataSpec;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->transferStarted:Z

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const-string v2, "armusic"

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Landroidx/media3/datasource/DefaultHttpDataSource$Factory;

    invoke-direct {v0}, Landroidx/media3/datasource/DefaultHttpDataSource$Factory;-><init>()V

    invoke-virtual {v0}, Landroidx/media3/datasource/DefaultHttpDataSource$Factory;->createDataSource()Landroidx/media3/datasource/DefaultHttpDataSource;

    move-result-object v0

    const-string v1, "createDataSource(...)"

    invoke-static {v1, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->listeners:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/datasource/TransferListener;

    invoke-virtual {v0, v2}, Landroidx/media3/datasource/BaseDataSource;->addTransferListener(Landroidx/media3/datasource/TransferListener;)V

    goto :goto_0

    :cond_0
    iput-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->delegate:Landroidx/media3/datasource/DataSource;

    invoke-virtual {v0, p1}, Landroidx/media3/datasource/DefaultHttpDataSource;->open(Landroidx/media3/datasource/DataSpec;)J

    move-result-wide v0

    return-wide v0

    :cond_1
    iget-object v0, p1, Landroidx/media3/datasource/DataSpec;->uri:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {v0}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_3

    const-string v0, ""

    :cond_3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_14

    iget-object v2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->listeners:Ljava/util/List;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v8, 0x1

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/datasource/TransferListener;

    invoke-interface {v3, p0, p1, v8}, Landroidx/media3/datasource/TransferListener;->onTransferInitializing(Landroidx/media3/datasource/DataSource;Landroidx/media3/datasource/DataSpec;Z)V

    goto :goto_2

    :cond_4
    iget-object v2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v3, v0

    invoke-static/range {v2 .. v7}, Lcom/ar/music/app/data/remote/StreamResolver;->resolve$default(Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object v2

    instance-of v3, v2, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    const-string v9, ")."

    const-string v10, "Unable to resolve stream ("

    if-eqz v3, :cond_12

    check-cast v2, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;->getStream()Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object v2

    :goto_3
    invoke-direct {p0, v2, p1}, Lcom/ar/music/app/playback/ArStreamDataSource;->buildRequest(Lcom/ar/music/app/data/remote/ResolvedStream;Landroidx/media3/datasource/DataSpec;)Lq2/i;

    move-result-object v3

    iget-object v4, v3, Lq2/i;->d:Ljava/lang/Object;

    check-cast v4, Lh3/u;

    iget-object v3, v3, Lq2/i;->e:Ljava/lang/Object;

    check-cast v3, Ll3/h;

    :try_start_0
    invoke-virtual {v3}, Ll3/h;->e()Lh3/w;

    move-result-object v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    const/16 v4, 0x193

    iget v5, v3, Lh3/w;->g:I

    if-eq v5, v4, :cond_5

    const/16 v4, 0x19a

    if-eq v5, v4, :cond_5

    const/16 v4, 0x194

    if-ne v5, v4, :cond_8

    :cond_5
    if-nez v1, :cond_8

    invoke-virtual {v3}, Lh3/w;->close()V

    iget-object v1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    invoke-virtual {v1, v0}, Lcom/ar/music/app/data/remote/StreamResolver;->forgetStream(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v3, v0

    invoke-static/range {v2 .. v7}, Lcom/ar/music/app/data/remote/StreamResolver;->resolve$default(Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object v1

    instance-of v2, v1, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    if-eqz v2, :cond_6

    check-cast v1, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;->getStream()Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object v2

    :goto_4
    move v1, v8

    goto :goto_3

    :cond_6
    instance-of p1, v1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    if-eqz p1, :cond_7

    new-instance p1, Ljava/io/IOException;

    check-cast v1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->getError()Lcom/ar/music/app/data/remote/StreamFailure;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/StreamFailure;->getType()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0, v9}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_8
    invoke-virtual {v3}, Lh3/w;->c()Z

    move-result v0

    if-eqz v0, :cond_e

    iput-object v3, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->response:Lh3/w;

    iget-object v0, v3, Lh3/w;->j:LH1/n;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, LH1/n;->i()Lu3/j;

    move-result-object v0

    invoke-interface {v0}, Lu3/j;->Q()Ljava/io/InputStream;

    move-result-object v0

    iput-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->input:Ljava/io/InputStream;

    const-string v0, "Content-Length"

    invoke-static {v3, v0}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-wide/16 v3, -0x1

    if-eqz v0, :cond_9

    invoke-static {v0}, LN2/v;->u0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_9

    :goto_5
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    goto :goto_6

    :cond_9
    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/ResolvedStream;->getContentLength()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_a

    goto :goto_5

    :cond_a
    move-wide v0, v3

    :goto_6
    const-wide/16 v5, 0x0

    cmp-long v2, v0, v5

    if-ltz v2, :cond_b

    move-wide v3, v0

    :cond_b
    iput-wide v3, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->bytesRemaining:J

    iput-boolean v8, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->transferStarted:Z

    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->listeners:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/datasource/TransferListener;

    invoke-interface {v1, p0, p1, v8}, Landroidx/media3/datasource/TransferListener;->onTransferStart(Landroidx/media3/datasource/DataSource;Landroidx/media3/datasource/DataSpec;Z)V

    goto :goto_7

    :cond_c
    iget-wide v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->bytesRemaining:J

    return-wide v0

    :cond_d
    invoke-virtual {v3}, Lh3/w;->close()V

    new-instance p1, Ljava/io/IOException;

    const-string v0, "Stream source returned an empty body."

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_e
    invoke-virtual {v3}, Lh3/w;->close()V

    new-instance p1, Ljava/io/IOException;

    const-string v0, "Stream source answered HTTP "

    const-string v1, "."

    invoke-static {v0, v1, v5}, LB/j;->j(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catch_0
    move-exception v2

    if-nez v1, :cond_11

    iget-object v1, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    invoke-virtual {v1, v0}, Lcom/ar/music/app/data/remote/StreamResolver;->forgetStream(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x0

    move-object v3, v0

    invoke-static/range {v2 .. v7}, Lcom/ar/music/app/data/remote/StreamResolver;->resolve$default(Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;ZLjava/lang/String;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamOutcome;

    move-result-object v1

    instance-of v2, v1, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    if-eqz v2, :cond_f

    check-cast v1, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/StreamOutcome$Ok;->getStream()Lcom/ar/music/app/data/remote/ResolvedStream;

    move-result-object v2

    goto/16 :goto_4

    :cond_f
    instance-of p1, v1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    if-eqz p1, :cond_10

    new-instance p1, Ljava/io/IOException;

    check-cast v1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-virtual {v1}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->getError()Lcom/ar/music/app/data/remote/StreamFailure;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/StreamFailure;->getType()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0, v9}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_10
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_11
    throw v2

    :cond_12
    instance-of p1, v2, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    if-eqz p1, :cond_13

    new-instance p1, Ljava/io/IOException;

    check-cast v2, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-virtual {v2}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->getError()Lcom/ar/music/app/data/remote/StreamFailure;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/StreamFailure;->getType()Ljava/lang/String;

    move-result-object v0

    invoke-static {v10, v0, v9}, LB/j;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_13
    new-instance p1, LB1/c;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_14
    new-instance p1, Ljava/io/IOException;

    const-string v0, "Missing song id."

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public read([BII)I
    .locals 8

    const-string v0, "buffer"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    if-nez p3, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->delegate:Landroidx/media3/datasource/DataSource;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2, p3}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result p1

    return p1

    :cond_1
    iget-wide v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->bytesRemaining:J

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/4 v3, -0x1

    if-nez v2, :cond_2

    return v3

    :cond_2
    const-wide/16 v4, -0x1

    cmp-long v2, v0, v4

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    int-to-long v6, p3

    invoke-static {v6, v7, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    long-to-int p3, v0

    :goto_0
    iget-object v0, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->input:Ljava/io/InputStream;

    if-nez v0, :cond_4

    return v3

    :cond_4
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/InputStream;->read([BII)I

    move-result p1

    if-ne p1, v3, :cond_5

    return v3

    :cond_5
    iget-wide p2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->bytesRemaining:J

    cmp-long v0, p2, v4

    if-eqz v0, :cond_6

    int-to-long v0, p1

    sub-long/2addr p2, v0

    iput-wide p2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->bytesRemaining:J

    :cond_6
    iget-object p2, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->transferSpec:Landroidx/media3/datasource/DataSpec;

    if-eqz p2, :cond_7

    iget-object p3, p0, Lcom/ar/music/app/playback/ArStreamDataSource;->listeners:Ljava/util/List;

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/datasource/TransferListener;

    const/4 v1, 0x1

    invoke-interface {v0, p0, p2, v1, p1}, Landroidx/media3/datasource/TransferListener;->onBytesTransferred(Landroidx/media3/datasource/DataSource;Landroidx/media3/datasource/DataSpec;ZI)V

    goto :goto_1

    :cond_7
    return p1
.end method
