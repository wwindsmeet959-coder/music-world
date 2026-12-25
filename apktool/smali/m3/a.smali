.class public final Lm3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/p;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lh3/b;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lm3/a;->a:I

    const-string v0, "cookieJar"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm3/a;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lh3/s;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lm3/a;->a:I

    const-string v0, "client"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm3/a;->b:Ljava/lang/Object;

    return-void
.end method

.method public static d(Lh3/w;I)I
    .locals 1

    const-string v0, "Retry-After"

    invoke-static {p0, v0}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_0

    return p1

    :cond_0
    const-string p1, "\\d+"

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    const-string v0, "compile(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p0

    const-string p1, "valueOf(header)"

    invoke-static {p1, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    return p0

    :cond_1
    const p0, 0x7fffffff

    return p0
.end method


# virtual methods
.method public final a(Lm3/f;)Lh3/w;
    .locals 30

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    iget v0, v1, Lm3/a;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v2, Lm3/f;->e:Lh3/u;

    iget-object v3, v2, Lm3/f;->a:Ll3/h;

    sget-object v4, Lr2/t;->d:Lr2/t;

    move-object v8, v4

    const/4 v9, 0x0

    const/4 v10, 0x0

    move-object v4, v0

    :goto_0
    const/4 v0, 0x1

    :goto_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v11, "request"

    invoke-static {v11, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v11, v3, Ll3/h;->l:LF/F;

    if-nez v11, :cond_f

    monitor-enter v3

    :try_start_0
    iget-boolean v11, v3, Ll3/h;->n:Z

    if-nez v11, :cond_e

    iget-boolean v11, v3, Ll3/h;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v11, :cond_d

    monitor-exit v3

    if-eqz v0, :cond_2

    new-instance v0, Ll3/d;

    iget-object v11, v3, Ll3/h;->f:Ll3/k;

    iget-object v12, v4, Lh3/u;->a:Lh3/o;

    iget-boolean v13, v12, Lh3/o;->i:Z

    iget-object v14, v3, Ll3/h;->d:Lh3/s;

    if-eqz v13, :cond_1

    iget-object v13, v14, Lh3/s;->r:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v13, :cond_0

    iget-object v15, v14, Lh3/s;->v:Lt3/c;

    iget-object v5, v14, Lh3/s;->w:Lh3/f;

    move-object/from16 v23, v5

    move-object/from16 v21, v13

    move-object/from16 v22, v15

    goto :goto_2

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "CLEARTEXT-only client"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    :goto_2
    new-instance v5, Lh3/a;

    iget-object v13, v14, Lh3/s;->n:Lh3/b;

    iget-object v15, v14, Lh3/s;->q:Ljavax/net/SocketFactory;

    iget-object v7, v14, Lh3/s;->p:Lh3/b;

    iget-object v6, v14, Lh3/s;->u:Ljava/util/List;

    move-object/from16 v28, v8

    iget-object v8, v14, Lh3/s;->t:Ljava/util/List;

    iget-object v14, v14, Lh3/s;->o:Ljava/net/ProxySelector;

    move/from16 v29, v10

    iget-object v10, v12, Lh3/o;->d:Ljava/lang/String;

    iget v12, v12, Lh3/o;->e:I

    move-object/from16 v16, v5

    move-object/from16 v17, v10

    move/from16 v18, v12

    move-object/from16 v19, v13

    move-object/from16 v20, v15

    move-object/from16 v24, v7

    move-object/from16 v25, v6

    move-object/from16 v26, v8

    move-object/from16 v27, v14

    invoke-direct/range {v16 .. v27}, Lh3/a;-><init>(Ljava/lang/String;ILh3/b;Ljavax/net/SocketFactory;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;Lh3/f;Lh3/b;Ljava/util/List;Ljava/util/List;Ljava/net/ProxySelector;)V

    invoke-direct {v0, v11, v5, v3}, Ll3/d;-><init>(Ll3/k;Lh3/a;Ll3/h;)V

    iput-object v0, v3, Ll3/h;->j:Ll3/d;

    goto :goto_3

    :cond_2
    move-object/from16 v28, v8

    move/from16 v29, v10

    :goto_3
    :try_start_1
    iget-boolean v0, v3, Ll3/h;->p:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v0, :cond_c

    :try_start_2
    invoke-virtual {v2, v4}, Lm3/f;->b(Lh3/u;)Lh3/w;

    move-result-object v0
    :try_end_2
    .catch Ll3/l; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v9, :cond_4

    :try_start_3
    invoke-virtual {v0}, Lh3/w;->f()Lh3/v;

    move-result-object v0

    invoke-virtual {v9}, Lh3/w;->f()Lh3/v;

    move-result-object v4

    const/4 v5, 0x0

    iput-object v5, v4, Lh3/v;->g:LH1/n;

    invoke-virtual {v4}, Lh3/v;->a()Lh3/w;

    move-result-object v4

    iget-object v6, v4, Lh3/w;->j:LH1/n;

    if-nez v6, :cond_3

    iput-object v4, v0, Lh3/v;->j:Lh3/w;

    invoke-virtual {v0}, Lh3/v;->a()Lh3/w;

    move-result-object v0

    :goto_4
    move-object v9, v0

    goto :goto_5

    :catchall_0
    move-exception v0

    const/4 v2, 0x1

    goto/16 :goto_8

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "priorResponse.body != null"

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    const/4 v5, 0x0

    goto :goto_4

    :goto_5
    iget-object v0, v3, Ll3/h;->l:LF/F;

    invoke-virtual {v1, v9, v0}, Lm3/a;->b(Lh3/w;LF/F;)Lh3/u;

    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-nez v4, :cond_5

    const/4 v6, 0x0

    invoke-virtual {v3, v6}, Ll3/h;->f(Z)V

    return-object v9

    :cond_5
    :try_start_4
    iget-object v0, v9, Lh3/w;->j:LH1/n;

    if-eqz v0, :cond_6

    invoke-static {v0}, Li3/b;->d(Ljava/io/Closeable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_6
    add-int/lit8 v10, v29, 0x1

    const/16 v0, 0x14

    if-gt v10, v0, :cond_7

    const/4 v6, 0x1

    invoke-virtual {v3, v6}, Ll3/h;->f(Z)V

    move-object/from16 v8, v28

    goto/16 :goto_0

    :cond_7
    :try_start_5
    new-instance v0, Ljava/net/ProtocolException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Too many follow-up requests: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw v0

    :catch_0
    move-exception v0

    const/4 v5, 0x0

    move-object v6, v0

    nop

    instance-of v0, v6, Lo3/a;

    const/4 v7, 0x1

    xor-int/2addr v0, v7

    invoke-virtual {v1, v6, v3, v4, v0}, Lm3/a;->c(Ljava/io/IOException;Ll3/h;Lh3/u;Z)Z

    move-result v0

    if-eqz v0, :cond_8

    move-object/from16 v8, v28

    invoke-static {v8, v6}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    invoke-virtual {v3, v7}, Ll3/h;->f(Z)V

    move/from16 v10, v29

    const/4 v0, 0x0

    goto/16 :goto_1

    :cond_8
    move-object/from16 v8, v28

    :try_start_6
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Exception;

    invoke-static {v6, v2}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_6

    :cond_9
    throw v6

    :catch_1
    move-exception v0

    move-object/from16 v8, v28

    const/4 v5, 0x0

    move-object v6, v0

    iget-object v0, v6, Ll3/l;->e:Ljava/io/IOException;

    const/4 v7, 0x0

    invoke-virtual {v1, v0, v3, v4, v7}, Lm3/a;->c(Ljava/io/IOException;Ll3/h;Lh3/u;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-object v0, v6, Ll3/l;->d:Ljava/io/IOException;

    invoke-static {v8, v0}, Lr2/l;->R(Ljava/util/List;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    const/4 v6, 0x1

    invoke-virtual {v3, v6}, Ll3/h;->f(Z)V

    move v0, v7

    move/from16 v10, v29

    goto/16 :goto_1

    :cond_a
    :try_start_7
    iget-object v0, v6, Ll3/l;->d:Ljava/io/IOException;

    const-string v2, "<this>"

    invoke-static {v2, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Exception;

    invoke-static {v0, v4}, Lq2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_7

    :cond_b
    throw v0

    :cond_c
    new-instance v0, Ljava/io/IOException;

    const-string v2, "Canceled"

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :goto_8
    invoke-virtual {v3, v2}, Ll3/h;->f(Z)V

    throw v0

    :cond_d
    :try_start_8
    const-string v0, "Check failed."

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :catchall_1
    move-exception v0

    goto :goto_9

    :cond_e
    const-string v0, "cannot make a new request because the previous response is still open: please call response.close()"

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    :goto_9
    monitor-exit v3

    throw v0

    :cond_f
    const-string v0, "Check failed."

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :pswitch_0
    iget-object v0, v2, Lm3/f;->e:Lh3/u;

    invoke-virtual {v0}, Lh3/u;->b()LD0/p;

    move-result-object v3

    const-wide/16 v6, -0x1

    const-string v4, "Content-Type"

    const-string v5, "Content-Length"

    iget-object v8, v0, Lh3/u;->d:LF0/f;

    if-eqz v8, :cond_12

    iget-object v9, v8, LF0/f;->d:Ljava/lang/Object;

    check-cast v9, Lh3/q;

    if-eqz v9, :cond_10

    iget-object v9, v9, Lh3/q;->a:Ljava/lang/String;

    invoke-virtual {v3, v4, v9}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_10
    iget v8, v8, LF0/f;->b:I

    int-to-long v8, v8

    cmp-long v10, v8, v6

    const-string v11, "Transfer-Encoding"

    if-eqz v10, :cond_11

    invoke-static {v8, v9}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v3, v5, v8}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v8, v3, LD0/p;->g:Ljava/lang/Object;

    check-cast v8, LE2/z;

    invoke-virtual {v8, v11}, LE2/z;->p(Ljava/lang/String;)V

    goto :goto_a

    :cond_11
    const-string v8, "chunked"

    invoke-virtual {v3, v11, v8}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v8, v3, LD0/p;->g:Ljava/lang/Object;

    check-cast v8, LE2/z;

    invoke-virtual {v8, v5}, LE2/z;->p(Ljava/lang/String;)V

    :cond_12
    :goto_a
    iget-object v8, v0, Lh3/u;->c:Lh3/m;

    const-string v9, "Host"

    invoke-virtual {v8, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    iget-object v12, v0, Lh3/u;->a:Lh3/o;

    if-nez v10, :cond_13

    invoke-static {v12, v11}, Li3/b;->w(Lh3/o;Z)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v3, v9, v10}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_13
    const-string v9, "Connection"

    invoke-virtual {v8, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_14

    const-string v10, "Keep-Alive"

    invoke-virtual {v3, v9, v10}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_14
    const-string v9, "Accept-Encoding"

    invoke-virtual {v8, v9}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const-string v13, "gzip"

    if-nez v10, :cond_15

    const-string v10, "Range"

    invoke-virtual {v8, v10}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_15

    invoke-virtual {v3, v9, v13}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v11, 0x1

    :cond_15
    iget-object v9, v1, Lm3/a;->b:Ljava/lang/Object;

    check-cast v9, Lh3/b;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v10, "url"

    invoke-static {v10, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v10, "User-Agent"

    invoke-virtual {v8, v10}, Lh3/m;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_16

    const-string v8, "okhttp/4.12.0"

    invoke-virtual {v3, v10, v8}, LD0/p;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_16
    invoke-virtual {v3}, LD0/p;->h()Lh3/u;

    move-result-object v3

    invoke-virtual {v2, v3}, Lm3/f;->b(Lh3/u;)Lh3/w;

    move-result-object v2

    iget-object v3, v2, Lh3/w;->i:Lh3/m;

    invoke-static {v9, v12, v3}, Lm3/e;->b(Lh3/b;Lh3/o;Lh3/m;)V

    invoke-virtual {v2}, Lh3/w;->f()Lh3/v;

    move-result-object v10

    iput-object v0, v10, Lh3/v;->a:Lh3/u;

    if-eqz v11, :cond_17

    const-string v0, "Content-Encoding"

    invoke-static {v2, v0}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v13, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_17

    invoke-static {v2}, Lm3/e;->a(Lh3/w;)Z

    move-result v8

    if-eqz v8, :cond_17

    iget-object v8, v2, Lh3/w;->j:LH1/n;

    if-eqz v8, :cond_17

    new-instance v9, Lu3/s;

    invoke-virtual {v8}, LH1/n;->i()Lu3/j;

    move-result-object v8

    invoke-direct {v9, v8}, Lu3/s;-><init>(Lu3/J;)V

    invoke-virtual {v3}, Lh3/m;->h()LE2/z;

    move-result-object v3

    invoke-virtual {v3, v0}, LE2/z;->p(Ljava/lang/String;)V

    invoke-virtual {v3, v5}, LE2/z;->p(Ljava/lang/String;)V

    invoke-virtual {v3}, LE2/z;->e()Lh3/m;

    move-result-object v0

    invoke-virtual {v0}, Lh3/m;->h()LE2/z;

    move-result-object v0

    iput-object v0, v10, Lh3/v;->f:LE2/z;

    invoke-static {v2, v4}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    new-instance v0, Lh3/x;

    invoke-static {v9}, Ld1/r;->d(Lu3/J;)Lu3/D;

    move-result-object v8

    const/4 v9, 0x1

    move-object v4, v0

    invoke-direct/range {v4 .. v9}, Lh3/x;-><init>(Ljava/lang/Object;JLu3/j;I)V

    iput-object v0, v10, Lh3/v;->g:LH1/n;

    :cond_17
    invoke-virtual {v10}, Lh3/v;->a()Lh3/w;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b(Lh3/w;LF/F;)Lh3/u;
    .locals 10

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    iget-object v1, p2, LF/F;->e:Ljava/lang/Object;

    check-cast v1, Ll3/j;

    if-eqz v1, :cond_0

    iget-object v1, v1, Ll3/j;->b:Lh3/y;

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    iget v2, p1, Lh3/w;->g:I

    iget-object v3, p1, Lh3/w;->d:Lh3/u;

    iget-object v3, v3, Lh3/u;->b:Ljava/lang/String;

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/16 v6, 0x134

    const/16 v7, 0x133

    if-eq v2, v7, :cond_e

    if-eq v2, v6, :cond_e

    const/16 v8, 0x191

    if-eq v2, v8, :cond_d

    const/16 v8, 0x1a5

    if-eq v2, v8, :cond_a

    const/16 p2, 0x1f7

    if-eq v2, p2, :cond_7

    const/16 p2, 0x197

    if-eq v2, p2, :cond_5

    const/16 p2, 0x198

    if-eq v2, p2, :cond_1

    packed-switch v2, :pswitch_data_0

    return-object v0

    :cond_1
    iget-object v1, p0, Lm3/a;->b:Ljava/lang/Object;

    check-cast v1, Lh3/s;

    iget-boolean v1, v1, Lh3/s;->i:Z

    if-nez v1, :cond_2

    return-object v0

    :cond_2
    iget-object v1, p1, Lh3/w;->m:Lh3/w;

    if-eqz v1, :cond_3

    iget v1, v1, Lh3/w;->g:I

    if-ne v1, p2, :cond_3

    return-object v0

    :cond_3
    invoke-static {p1, v4}, Lm3/a;->d(Lh3/w;I)I

    move-result p2

    if-lez p2, :cond_4

    return-object v0

    :cond_4
    iget-object p1, p1, Lh3/w;->d:Lh3/u;

    return-object p1

    :cond_5
    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object p1, v1, Lh3/y;->b:Ljava/net/Proxy;

    invoke-virtual {p1}, Ljava/net/Proxy;->type()Ljava/net/Proxy$Type;

    move-result-object p1

    sget-object p2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    if-ne p1, p2, :cond_6

    iget-object p1, p0, Lm3/a;->b:Ljava/lang/Object;

    check-cast p1, Lh3/s;

    iget-object p1, p1, Lh3/s;->p:Lh3/b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0

    :cond_6
    new-instance p1, Ljava/net/ProtocolException;

    const-string p2, "Received HTTP_PROXY_AUTH (407) code while not using proxy"

    invoke-direct {p1, p2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    iget-object v1, p1, Lh3/w;->m:Lh3/w;

    if-eqz v1, :cond_8

    iget v1, v1, Lh3/w;->g:I

    if-ne v1, p2, :cond_8

    return-object v0

    :cond_8
    const p2, 0x7fffffff

    invoke-static {p1, p2}, Lm3/a;->d(Lh3/w;I)I

    move-result p2

    if-nez p2, :cond_9

    iget-object p1, p1, Lh3/w;->d:Lh3/u;

    return-object p1

    :cond_9
    return-object v0

    :cond_a
    if-eqz p2, :cond_c

    iget-object v1, p2, LF/F;->c:Ljava/lang/Object;

    check-cast v1, Ll3/d;

    iget-object v1, v1, Ll3/d;->b:Lh3/a;

    iget-object v1, v1, Lh3/a;->h:Lh3/o;

    iget-object v1, v1, Lh3/o;->d:Ljava/lang/String;

    iget-object v2, p2, LF/F;->e:Ljava/lang/Object;

    check-cast v2, Ll3/j;

    iget-object v2, v2, Ll3/j;->b:Lh3/y;

    iget-object v2, v2, Lh3/y;->a:Lh3/a;

    iget-object v2, v2, Lh3/a;->h:Lh3/o;

    iget-object v2, v2, Lh3/o;->d:Ljava/lang/String;

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    goto :goto_1

    :cond_b
    iget-object p2, p2, LF/F;->e:Ljava/lang/Object;

    check-cast p2, Ll3/j;

    monitor-enter p2

    :try_start_0
    iput-boolean v5, p2, Ll3/j;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    iget-object p1, p1, Lh3/w;->d:Lh3/u;

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_c
    :goto_1
    return-object v0

    :cond_d
    iget-object p1, p0, Lm3/a;->b:Ljava/lang/Object;

    check-cast p1, Lh3/s;

    iget-object p1, p1, Lh3/s;->j:Lh3/b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0

    :cond_e
    :pswitch_0
    iget-object p2, p0, Lm3/a;->b:Ljava/lang/Object;

    check-cast p2, Lh3/s;

    iget-boolean v1, p2, Lh3/s;->k:Z

    if-nez v1, :cond_f

    goto/16 :goto_5

    :cond_f
    const-string v1, "Location"

    invoke-static {p1, v1}, Lh3/w;->b(Lh3/w;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_10

    goto/16 :goto_5

    :cond_10
    iget-object v2, p1, Lh3/w;->d:Lh3/u;

    iget-object v8, v2, Lh3/u;->a:Lh3/o;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_2
    new-instance v9, Lh3/n;

    invoke-direct {v9}, Lh3/n;-><init>()V

    invoke-virtual {v9, v8, v1}, Lh3/n;->c(Lh3/o;Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    move-object v9, v0

    :goto_2
    if-eqz v9, :cond_11

    invoke-virtual {v9}, Lh3/n;->a()Lh3/o;

    move-result-object v1

    goto :goto_3

    :cond_11
    move-object v1, v0

    :goto_3
    if-nez v1, :cond_12

    goto/16 :goto_5

    :cond_12
    iget-object v8, v2, Lh3/u;->a:Lh3/o;

    iget-object v8, v8, Lh3/o;->a:Ljava/lang/String;

    iget-object v9, v1, Lh3/o;->a:Ljava/lang/String;

    invoke-static {v9, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_13

    iget-boolean p2, p2, Lh3/s;->l:Z

    if-nez p2, :cond_13

    goto :goto_5

    :cond_13
    invoke-virtual {v2}, Lh3/u;->b()LD0/p;

    move-result-object p2

    invoke-static {v3}, Lr2/x;->p(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_18

    const-string v8, "PROPFIND"

    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    iget p1, p1, Lh3/w;->g:I

    if-nez v9, :cond_14

    if-eq p1, v6, :cond_14

    if-ne p1, v7, :cond_15

    :cond_14
    move v4, v5

    :cond_15
    invoke-virtual {v3, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_16

    if-eq p1, v6, :cond_16

    if-eq p1, v7, :cond_16

    const-string p1, "GET"

    invoke-virtual {p2, p1, v0}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    goto :goto_4

    :cond_16
    if-eqz v4, :cond_17

    iget-object v0, v2, Lh3/u;->d:LF0/f;

    :cond_17
    invoke-virtual {p2, v3, v0}, LD0/p;->p(Ljava/lang/String;LF0/f;)V

    :goto_4
    if-nez v4, :cond_18

    const-string p1, "Transfer-Encoding"

    iget-object v0, p2, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, LE2/z;

    invoke-virtual {v0, p1}, LE2/z;->p(Ljava/lang/String;)V

    const-string p1, "Content-Length"

    iget-object v0, p2, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, LE2/z;

    invoke-virtual {v0, p1}, LE2/z;->p(Ljava/lang/String;)V

    const-string p1, "Content-Type"

    iget-object v0, p2, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, LE2/z;

    invoke-virtual {v0, p1}, LE2/z;->p(Ljava/lang/String;)V

    :cond_18
    iget-object p1, v2, Lh3/u;->a:Lh3/o;

    invoke-static {p1, v1}, Li3/b;->a(Lh3/o;Lh3/o;)Z

    move-result p1

    if-nez p1, :cond_19

    const-string p1, "Authorization"

    iget-object v0, p2, LD0/p;->g:Ljava/lang/Object;

    check-cast v0, LE2/z;

    invoke-virtual {v0, p1}, LE2/z;->p(Ljava/lang/String;)V

    :cond_19
    iput-object v1, p2, LD0/p;->e:Ljava/lang/Object;

    invoke-virtual {p2}, LD0/p;->h()Lh3/u;

    move-result-object v0

    :goto_5
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public c(Ljava/io/IOException;Ll3/h;Lh3/u;Z)Z
    .locals 3

    iget-object p3, p0, Lm3/a;->b:Ljava/lang/Object;

    check-cast p3, Lh3/s;

    iget-boolean p3, p3, Lh3/s;->i:Z

    const/4 v0, 0x0

    if-nez p3, :cond_0

    return v0

    :cond_0
    if-eqz p4, :cond_1

    instance-of p3, p1, Ljava/io/FileNotFoundException;

    if-eqz p3, :cond_1

    return v0

    :cond_1
    instance-of p3, p1, Ljava/net/ProtocolException;

    if-eqz p3, :cond_2

    goto :goto_0

    :cond_2
    instance-of p3, p1, Ljava/io/InterruptedIOException;

    if-eqz p3, :cond_3

    instance-of p1, p1, Ljava/net/SocketTimeoutException;

    if-eqz p1, :cond_5

    if-nez p4, :cond_5

    goto :goto_1

    :cond_3
    instance-of p3, p1, Ljavax/net/ssl/SSLHandshakeException;

    if-eqz p3, :cond_4

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p3

    instance-of p3, p3, Ljava/security/cert/CertificateException;

    if-eqz p3, :cond_4

    goto :goto_0

    :cond_4
    instance-of p1, p1, Ljavax/net/ssl/SSLPeerUnverifiedException;

    if-eqz p1, :cond_6

    :cond_5
    :goto_0
    return v0

    :cond_6
    :goto_1
    iget-object p1, p2, Ll3/h;->j:Ll3/d;

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    iget p2, p1, Ll3/d;->f:I

    const/4 p3, 0x1

    if-nez p2, :cond_7

    iget p4, p1, Ll3/d;->g:I

    if-nez p4, :cond_7

    iget p4, p1, Ll3/d;->h:I

    if-nez p4, :cond_7

    move p1, v0

    goto :goto_4

    :cond_7
    iget-object p4, p1, Ll3/d;->i:Lh3/y;

    if-eqz p4, :cond_8

    :goto_2
    move p1, p3

    goto :goto_4

    :cond_8
    const/4 p4, 0x0

    if-gt p2, p3, :cond_d

    iget p2, p1, Ll3/d;->g:I

    if-gt p2, p3, :cond_d

    iget p2, p1, Ll3/d;->h:I

    if-lez p2, :cond_9

    goto :goto_3

    :cond_9
    iget-object p2, p1, Ll3/d;->c:Ll3/h;

    iget-object p2, p2, Ll3/h;->k:Ll3/j;

    if-nez p2, :cond_a

    goto :goto_3

    :cond_a
    monitor-enter p2

    :try_start_0
    iget v1, p2, Ll3/j;->l:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_b

    monitor-exit p2

    goto :goto_3

    :cond_b
    :try_start_1
    iget-object v1, p2, Ll3/j;->b:Lh3/y;

    iget-object v1, v1, Lh3/y;->a:Lh3/a;

    iget-object v1, v1, Lh3/a;->h:Lh3/o;

    iget-object v2, p1, Ll3/d;->b:Lh3/a;

    iget-object v2, v2, Lh3/a;->h:Lh3/o;

    invoke-static {v1, v2}, Li3/b;->a(Lh3/o;Lh3/o;)Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_c

    monitor-exit p2

    goto :goto_3

    :cond_c
    :try_start_2
    iget-object p4, p2, Ll3/j;->b:Lh3/y;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p2

    goto :goto_3

    :catchall_0
    move-exception p1

    monitor-exit p2

    throw p1

    :cond_d
    :goto_3
    if-eqz p4, :cond_e

    iput-object p4, p1, Ll3/d;->i:Lh3/y;

    goto :goto_2

    :cond_e
    iget-object p2, p1, Ll3/d;->d:LN1/h;

    if-eqz p2, :cond_f

    invoke-virtual {p2}, LN1/h;->i()Z

    move-result p2

    if-ne p2, p3, :cond_f

    goto :goto_2

    :cond_f
    iget-object p1, p1, Ll3/d;->e:Ll3/m;

    if-nez p1, :cond_10

    goto :goto_2

    :cond_10
    invoke-virtual {p1}, Ll3/m;->i()Z

    move-result p1

    :goto_4
    if-nez p1, :cond_11

    return v0

    :cond_11
    return p3
.end method
