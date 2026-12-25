.class public final Ll3/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/p;


# static fields
.field public static final a:Ll3/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ll3/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Ll3/a;->a:Ll3/a;

    return-void
.end method


# virtual methods
.method public final a(Lm3/f;)Lh3/w;
    .locals 10

    iget-object v0, p1, Lm3/f;->a:Ll3/h;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter v0

    :try_start_0
    iget-boolean v1, v0, Ll3/h;->o:Z

    if-eqz v1, :cond_3

    iget-boolean v1, v0, Ll3/h;->n:Z

    if-nez v1, :cond_2

    iget-boolean v1, v0, Ll3/h;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-nez v1, :cond_1

    monitor-exit v0

    iget-object v1, v0, Ll3/h;->j:Ll3/d;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v8, v0, Ll3/h;->d:Lh3/s;

    const-string v2, "client"

    invoke-static {v2, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_1
    iget v3, p1, Lm3/f;->f:I

    iget v4, p1, Lm3/f;->g:I

    iget v5, p1, Lm3/f;->h:I

    iget-boolean v6, v8, Lh3/s;->i:Z

    iget-object v2, p1, Lm3/f;->e:Lh3/u;

    iget-object v2, v2, Lh3/u;->b:Ljava/lang/String;

    const-string v7, "GET"

    invoke-static {v2, v7}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v9, 0x1

    xor-int/lit8 v7, v2, 0x1

    move-object v2, v1

    invoke-virtual/range {v2 .. v7}, Ll3/d;->a(IIIZZ)Ll3/j;

    move-result-object v2

    invoke-virtual {v2, v8, p1}, Ll3/j;->j(Lh3/s;Lm3/f;)Lm3/d;

    move-result-object v2
    :try_end_1
    .catch Ll3/l; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    new-instance v3, LF/F;

    const-string v4, "call"

    invoke-static {v4, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "finder"

    invoke-static {v4, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v0, v3, LF/F;->b:Ljava/lang/Object;

    iput-object v1, v3, LF/F;->c:Ljava/lang/Object;

    iput-object v2, v3, LF/F;->d:Ljava/lang/Object;

    invoke-interface {v2}, Lm3/d;->h()Ll3/j;

    move-result-object v1

    iput-object v1, v3, LF/F;->e:Ljava/lang/Object;

    iput-object v3, v0, Ll3/h;->l:LF/F;

    iput-object v3, v0, Ll3/h;->q:LF/F;

    monitor-enter v0

    :try_start_2
    iput-boolean v9, v0, Ll3/h;->m:Z

    iput-boolean v9, v0, Ll3/h;->n:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v0

    iget-boolean v0, v0, Ll3/h;->p:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/16 v2, 0x3d

    invoke-static {p1, v0, v3, v1, v2}, Lm3/f;->a(Lm3/f;ILF/F;Lh3/u;I)Lm3/f;

    move-result-object v0

    iget-object p1, p1, Lm3/f;->e:Lh3/u;

    invoke-virtual {v0, p1}, Lm3/f;->b(Lh3/u;)Lh3/w;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string v0, "Canceled"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    :goto_0
    invoke-virtual {v1, p1}, Ll3/d;->c(Ljava/io/IOException;)V

    new-instance v0, Ll3/l;

    invoke-direct {v0, p1}, Ll3/l;-><init>(Ljava/io/IOException;)V

    throw v0

    :goto_1
    iget-object v0, p1, Ll3/l;->e:Ljava/io/IOException;

    invoke-virtual {v1, v0}, Ll3/d;->c(Ljava/io/IOException;)V

    throw p1

    :cond_1
    :try_start_3
    const-string p1, "Check failed."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_2
    const-string p1, "Check failed."

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_3
    const-string p1, "released"

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_2
    monitor-exit v0

    throw p1
.end method
